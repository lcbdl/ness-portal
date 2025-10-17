package ca.gc.hc.sdp.controllers;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.UUID;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.validation.BindingResult;
import org.springframework.validation.ObjectError;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.util.CheckSumUtil;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.FileUploadModel;
import ca.gc.hc.sdp.forms.RFAConfirmationModel;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.DocStorageService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class RequestForAssistanceController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(RequestForAssistanceController.class);
	@Autowired
	private DocStorageService docStorageService;

	@GetMapping("/seeFilePage")
	public String get(Model model, Locale locale) {
		logger.debug("==FileRetrieval==");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		List<RequestAttachmentsDTO> docs = docStorageService.getFilesForRequestor(locale, userDetails.getFptId());

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		model.addAttribute("label.fileupload.text", "File Upload Test");
		model.addAttribute("label.nav.fileupload", "File Upload Test");
		model.addAttribute("docs", docs);

		return "assistanceRequest/assistanceTemplate";
	}

	@PostMapping("/uploadFiles")
	public String uploadMultipleFiles(@RequestParam("files") List<MultipartFile> files, Locale locale) {
		logger.debug("==FileUpload==");
		boolean clamAVOnline = assessClamAVHealth();
		boolean areFilesClean = true;

		for (MultipartFile file : files) {
			if (!clamAVOnline)
				break;
			try {
				areFilesClean = isScanResultClean(getScanResult(CheckSumUtil.getSHA256FromBytes(file.getBytes())));
			} catch (IOException ex) {
				logger.error("Failed to retrieve file contents!");
				areFilesClean = false;
			}
			if (!areFilesClean)
				break;
		}

		if (!areFilesClean || !clamAVOnline) {
			logger.debug("== contactInformationPost == Unclean files found, showing error page!");
			return "redirect:/request-for-assistance";
		}
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		docStorageService.saveFile(files, locale, userDetails.getFptId());
		return "redirect:/seeFilePage";
	}

	@GetMapping("/fileUpload")
	public String fileUpload(Model model, Locale locale, FileUploadModel fileUploadModel, BindingResult bindingResult) {
		logger.debug("== FileUpload 2 ==");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute("fileUploadModel", new FileUploadModel());

		model.addAttribute(Constants.JS_INCLUDES,
				new String[]{Constants.JS_COMMON, "js/requestForAssistance.js", Constants.JS_SSDATATABLE});

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		model.addAttribute("label.fileupload.text", "File Upload Test");
		model.addAttribute("label.nav.fileupload", "File Upload Test");

		return "assistanceRequest/file_upload";
	}

	@PostMapping("/fileUpload")
	public String postFileUpload(Model model, Locale locale, @RequestParam("file") MultipartFile[] files,
			@Valid @ModelAttribute("fileUploadModel") FileUploadModel fileUploadModel, BindingResult bindingResult) {
		logger.debug("== FileUpload 2 ==");

		if (bindingResult.hasErrors()) {
			return "assistanceRequest/file_upload";
		}

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("confirmationId", UUID.randomUUID());

		model.addAttribute("label.fileupload.text", "File Upload Test");
		model.addAttribute("label.nav.fileupload", "File Upload Test");

		logger.debug("First Name: " + fileUploadModel.getFirstName());
		logger.debug("Last Name: " + fileUploadModel.getLastName());
		logger.debug("Email Address: " + fileUploadModel.getEmailAddress());
		logger.debug("Jurisdiction: " + fileUploadModel.getJurisdiction());
		logger.debug("Notes: " + fileUploadModel.getNotes());
		logger.debug("File Count: " + files.length);
		for (MultipartFile file : files)
			logger.debug("File Name: " + file.getOriginalFilename());

		// Prepare ClamAV API Request Object
		LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
		for (MultipartFile file : files) {
			if (!file.isEmpty()) {
				try {
					map.add("multipleFiles", new ByteArrayResource(file.getBytes()) {
						@Override
						public String getFilename() {
							return file.getOriginalFilename();
						}
					});
				} catch (Exception ex) {
					logger.error("Unable to relay uploaded file! ", ex);
				}
			}
		}

		// Create Header
		HttpHeaders headers = new HttpHeaders();
		headers.setContentType(MediaType.MULTIPART_FORM_DATA);

		// Create Entity Body
		HttpEntity<LinkedMultiValueMap<String, Object>> entity = new HttpEntity<>(map, headers);
		RestTemplate restTemplate = new RestTemplate();
		ResponseEntity<ScanResponseDTO> response = restTemplate.exchange("http://localhost:8081/scan", HttpMethod.POST,
				entity, ScanResponseDTO.class);
		logger.debug("Response from CLamAV: " + response);

		logger.debug("Created Map of size: " + map.size());
		logger.debug("ScanResponse size: " + response.getBody().getScanResults().size());
		logger.debug("ScanResponse Result[0]: " + response.getBody().getScanResults().get(0).getClean());
		logger.debug("ScanResponse Result[1]: " + response.getBody().getScanResults().get(1).getClean());
		// logger.debug("Created fileList of size: " + fileList.size());

		if (files.length > 2) {
			bindingResult.addError(new ObjectError("files", "Too many files uploaded!"));
			return "assistanceRequest/file_upload";
		}

		return "assistanceRequest/confirmation";
	}

	@PostMapping("/rfaConfirmation")
	public String rfaConfirmation(Model model, Locale locale,
			@ModelAttribute("RFAConfirmationModel") RFAConfirmationModel rfaConfirmationModel) {

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("confirmationId", rfaConfirmationModel.getConfirmationId());

		return "assistanceRequest/confirmation";
	}
}
