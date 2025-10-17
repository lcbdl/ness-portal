package ca.gc.hc.sdp.controllers;

import java.io.IOException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;
import ca.gc.hc.sdp.common.util.CheckSumUtil;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.DocMgrFolderForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.DocStorageService;
import ca.gc.hc.sdp.services.EventFolderService;
import ca.gc.hc.sdp.services.ResponseHubService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class FileUploadManagementController extends BaseController {
	private static final Logger logger = LoggerFactory.getLogger(FileUploadManagementController.class);

	@Autowired
	private DocStorageService docStorageService;

	@Autowired
	private EventFolderService eventFolderService;
	@Autowired
	private ResponseHubService responseHubService;

	@GetMapping("/uploadManagement")
	public String uploadManagement(Model model, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		logger.debug("==uploadManagement==");

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/uploadManagement.js", Constants.JS_SSDATATABLE);

		String crid = retrieveRequestorId(currentRequestorId);
		logger.debug("current requestor id: [" + crid + "]");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		List<RequestAttachmentsDTO> docs = docStorageService.getFiles(locale);
		Long totalAttachments = (docs == null) ? 0L : docs.size();

		model.addAttribute("crid", crid);
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		model.addAttribute("label.fileupload.text",
				screenDetailBusinessService.getResourceMessage("application.fileUploadManagement.title", locale));
		model.addAttribute("label.nav.fileupload",
				screenDetailBusinessService.getResourceMessage("application.fileUploadManagement.title", locale));

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.fileUploadManagement", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.fileUploadManagement.title", locale));

		model.addAttribute("docs", docs);
		model.addAttribute("totalAttachments", totalAttachments);
		return "assistanceRequest/uploadManagementTemplate";
	}

	@PostMapping("/fileUploadSubmit")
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
		return "redirect:/uploadManagement";
	}

	@PostMapping("/responseHubFileUploadSubmit")
	public ResponseEntity<?> responseHubFileUploadSubmit(@RequestParam("files") List<MultipartFile> files,
			@RequestParam("responseEvent") Long responseEventId, Locale locale) {
		if (responseEventId == null)
			return new ResponseEntity<>("No response event ID added.", HttpStatus.BAD_REQUEST);
		logger.debug("==responseHubFileUploadSubmit==");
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
			logger.debug("== responseHubFileUploadSubmit == Unclean files found, showing error page!");
			return new ResponseEntity<>("Unclean files detected.", HttpStatus.BAD_REQUEST);
		}
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		try {
			responseHubService.saveFile(files, Long.toString(responseEventId), locale, userDetails);
			return new ResponseEntity<>("Successfully saved the file", HttpStatus.CREATED);
		} catch (IOException ex) {
			logger.error(ex.getMessage());
			return new ResponseEntity<>("Failed to make file in event folder", HttpStatus.BAD_REQUEST);
		}
	}

	@PostMapping("/{page}/eventFolderCreate")
	@ResponseBody
	public ResponseEntity<DocMgrFolderForm> eventFolderCreateSubmit(@PathVariable("page") final String page,
			@Valid @ModelAttribute("DocMgrFolderForm") DocMgrFolderForm docMgrFolderForm, BindingResult bindingResult,
			Locale locale, @RequestParam(value = "crid", required = false) String currentRequestorId) {
		String crid = retrieveRequestorId(currentRequestorId);
		if (!adminRole)
			return new ResponseEntity(null, HttpStatus.METHOD_NOT_ALLOWED);

		if (bindingResult.hasErrors()) {
			Map errorsByField = validateSubmittedForm(bindingResult, locale);
			return new ResponseEntity(errorsByField, HttpStatus.NOT_ACCEPTABLE);
		}

		Long newFolderId = null;
		logger.debug("current requestor id: [" + crid + "]");
		logger.debug("current requestor profile id: [" + userId + "]");

		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderNameEng(docMgrFolderForm.getFolderNameEng());
		docMgrFoldersDTO.setFolderNameFrc(docMgrFolderForm.getFolderNameFrc());
		docMgrFoldersDTO.setStatus(docMgrFolderForm.getStatus());
		docMgrFoldersDTO.setEventType(docMgrFolderForm.getEventType());
		docMgrFoldersDTO.setLocale(locale.getLanguage());
		docMgrFoldersDTO = eventFolderService.saveEvent(docMgrFoldersDTO, crid, userId, locale);

		if (docMgrFoldersDTO != null)
			newFolderId = docMgrFoldersDTO.getFolderId();
		docMgrFolderForm.setFolderId(newFolderId);
		return new ResponseEntity(docMgrFolderForm, HttpStatus.CREATED);
	}

	@PutMapping("/{page}/eventFolders/{id}/status/{sid}")
	@ResponseBody
	public ResponseEntity updateEventFoldersStatus(@PathVariable("page") final String page,
			@PathVariable(required = true) String id, @PathVariable(required = true) String sid, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		logger.debug("current event folder id: [" + id + "]");
		logger.debug("current status id: [" + sid + "]");
		String crid = retrieveRequestorId(currentRequestorId);
		if (!adminRole)
			return new ResponseEntity(HttpStatus.METHOD_NOT_ALLOWED);
		eventFolderService.updateEventsStatus(id, sid, locale);
		return new ResponseEntity(HttpStatus.NO_CONTENT);
	}

	@GetMapping("/{page}/eventFolders/status/{id}")
	@ResponseBody
	public ResponseEntity<List<DocMgrFoldersDTO>> eventFolders(@PathVariable("page") final String page,
			@PathVariable(required = true) String id, Locale locale) {
		logger.debug("current status id: [" + id + "]");
		List<DocMgrFoldersDTO> docMgrFoldersDTOs = eventFolderService.getEventsByStatus(id, locale);
		return new ResponseEntity(docMgrFoldersDTOs, HttpStatus.CREATED);
	}

	@GetMapping("/{page}/eventFolders/summaryFields")
	@ResponseBody
	public ResponseEntity<List<DocMgrFilesDTO>> eventFolders(Locale locale) {
		List<DocMgrFilesDTO> docMgrFilesDTOs = eventFolderService.getSummaryFields(locale);
		return new ResponseEntity(docMgrFilesDTOs, HttpStatus.CREATED);
	}

	@GetMapping("/{page}/eventFolders/summaryField/{id}")
	@ResponseBody
	public ResponseEntity<List<DocMgrFilesDTO>> eventFolderInfo(Locale locale,
			@PathVariable(required = true) String id) {
		List<DocMgrFilesDTO> docMgrFilesDTOs = eventFolderService.getSummaryField(id, locale);
		return new ResponseEntity(docMgrFilesDTOs, HttpStatus.CREATED);
	}
}
