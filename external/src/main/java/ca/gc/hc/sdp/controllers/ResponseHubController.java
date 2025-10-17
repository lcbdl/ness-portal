package ca.gc.hc.sdp.controllers;

import java.util.Base64;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;
import ca.gc.hc.sdp.config.MimeConfig;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.ResponseHubService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class ResponseHubController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(ResponseHubController.class);
	@Autowired
	private ResponseHubService responseHubService;
	@Autowired
	MimeConfig mimeConfig;

	@RequestMapping(method = RequestMethod.GET, value = "/{page}/download/attachment/{attachmentId}")
	public HttpEntity<byte[]> downloadAttachment(@PathVariable("page") final String page, Locale locale,
			@PathVariable("attachmentId") final String attachmentId) {
		logger.debug("======== downloadAttachment [GET]========");
		ResponseHubAttachmentsDTO requestAttachmentsDTO = responseHubService
				.getResponseHubAttachmentsDTOById(attachmentId, locale);
		byte[] documentBody = Base64.getDecoder().decode(requestAttachmentsDTO.getFileContent());
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + requestAttachmentsDTO.getFileName());
		httpHeaders.setContentType(MediaType.parseMediaType(requestAttachmentsDTO.getMimeType()));
		httpHeaders.setContentLength(documentBody.length);
		return new HttpEntity<byte[]>(documentBody, httpHeaders);
	}

	@DeleteMapping(value = "/{page}/requestor/{crid}/attachment/{attachmentId}")
	@ResponseBody
	public ResponseEntity<?> deleteAttachment(Locale locale, @PathVariable("attachmentId") final String attachmentId,
			@PathVariable("crid") String currentRequestorId, @PathVariable("page") final String page) {
		logger.debug("======== deleteAttachment [DELETE]========");
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		ResponseHubAttachmentsDTO requestAttachmentsDTO = responseHubService
				.getResponseHubAttachmentsDTOById(attachmentId, locale);
		if ((userDetails.getFptId().equals(currentRequestorId) || userDetails.isAdmin())
				&& requestAttachmentsDTO.getRequestorId().toString().equals(currentRequestorId)) {
			responseHubService.deleteAttachmentById(attachmentId, locale);
			return new ResponseEntity<>("File successfully deleted", HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<>("File was not deleted", HttpStatus.NOT_FOUND);
		}
	}

	@RequestMapping(method = RequestMethod.GET, value = "/{page}/requestor/attachments")
	public String getAttachments(Locale locale, Model model, @PathVariable("page") final String page) {
		logger.debug("======== getAttachments ========");
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		List<ResponseHubAttachmentsDTO> requestAttachmentsDTOList = responseHubService.getFiles(locale);
		// transformRequestAttachmentDTO(requestAttachmentsDTOList);
		model.addAttribute("requestAttachments", requestAttachmentsDTOList);
		model.addAttribute("mimeConfig", mimeConfig);
		model.addAttribute("crid", userDetails.getFptId());
		return "/responseHub/nationalDocumentRepository :: attachmentList";
	}

	@DeleteMapping(value = "/{page}/eventFolder/{folderId}")
	@ResponseBody
	public ResponseEntity<?> deleteEventFolder(@PathVariable("page") final String page, Locale locale,
			@PathVariable("folderId") final String folderId) {
		logger.debug("======== deleteEventFolder [DELETE]========");
		DocMgrFilesDTO eventFolder = responseHubService.getEventFolderById(folderId, locale);
		if (eventFolder == null) {
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		} else {
			if (eventFolder.getTotalCount() > 0) {
				return new ResponseEntity<>(HttpStatus.FORBIDDEN);
			} else {
				responseHubService.deleteEventFolderById(folderId, locale);
				return new ResponseEntity<>(HttpStatus.OK);
			}
		}
	}

}
