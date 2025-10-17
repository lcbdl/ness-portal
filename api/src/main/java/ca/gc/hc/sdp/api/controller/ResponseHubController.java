package ca.gc.hc.sdp.api.controller;

import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.api.service.ICvDocFolderService;
import ca.gc.hc.sdp.api.service.ICvResponseHubAttachmentsService;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.FileUploadResponseDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class ResponseHubController extends BaseController {

	@Autowired
	private ICvResponseHubAttachmentsService cvResponseHubAttachmentsService;
	@Autowired
	private ICvDocFolderService cvDocFolderService;

	@GetMapping(value = "/responseHub/attachments")
	public ResponseEntity<?> getResponseHubAttachments(@RequestParam Optional<String> pageNo,
			@RequestParam Optional<String> pageSize, @RequestParam Optional<String[]> sortBy,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling summary attachments API.");
			if (pageNo.isPresent() && pageSize.isPresent() && isInteger(pageNo.get()) && isInteger(pageSize.get())) {

				Page<CvResponseHubAttachments> pageData = cvResponseHubAttachmentsService.findAllAttachmentsByFolderId(
						Integer.parseInt(pageNo.get()), Integer.parseInt(pageSize.get()), sortBy, requestParams,
						language);
				ArrayList<CvResponseHubAttachments> cvResponseHubAttachments = new ArrayList<CvResponseHubAttachments>(
						pageData.getContent());
				List<ResponseHubAttachmentsDTO> requestAttachmentsDTOS = cvResponseHubAttachmentsService
						.convertEntityToRequestAttachmentDTOs(cvResponseHubAttachments, language);
				long count = cvResponseHubAttachmentsService.countAll();
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, requestAttachmentsDTOS, count), HttpStatus.OK);

			} else {

				BaseController.log.error(getClass().getName() + "::getAttachments: data errors ");
				throw new RestException("400", "Data errors, can't retrieve in DB");

			}
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	@PostMapping(value = "/responseHub/uploadFiles/{requestorId}/{requestorProfileId}/{eventId}")
	public ResponseEntity<?> uploadFile(@PathVariable(required = true) String requestorId,
			@PathVariable(required = true) String requestorProfileId, @PathVariable(required = true) String eventId,
			// @RequestBody List<ResponseHubAttachmentsDTO> files
			@RequestParam("files") MultipartFile[] files) {

		try {
			List<CvResponseHubAttachments> list = cvResponseHubAttachmentsService
					.saveAllAttachmentsByRequestorIdAndEventId(Long.parseLong(requestorId),
							Long.parseLong(requestorProfileId), Long.parseLong(eventId), files);
			List<String> ids = new ArrayList<>();
			list.forEach(i -> ids.add(i.getAttachmentId().toString()));
			FileUploadResponseDTO resp = new FileUploadResponseDTO();
			resp.setMessage("success");
			resp.setFileIds(ids);

			return new ResponseEntity<>(resp, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@DeleteMapping("/responseHub/attachment/{attachmentId}")
	public ResponseEntity<?> deleteResponseHubAttachment(@PathVariable(required = true) String attachmentId) {

		try {
			cvResponseHubAttachmentsService.deleteAttachmentById(Long.parseLong(attachmentId));
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping("/responseHub/attachment/{attachmentId}")
	public HttpEntity<ResponseHubAttachmentsDTO> getResponseHubAttachment(
			@RequestHeader(value = "accept-language", required = false) String language,
			@PathVariable("attachmentId") final String attachmentId) {

		Optional<CvResponseHubAttachments> cvRequestAttachments = cvResponseHubAttachmentsService
				.findAttachmentById(Long.valueOf(attachmentId));
		if (cvRequestAttachments.isPresent()) {
			CvResponseHubAttachments cvRequestAttachment = cvRequestAttachments.get();
			ResponseHubAttachmentsDTO requestAttachmentsDTO = new ResponseHubAttachmentsDTO();
			requestAttachmentsDTO.setRequestorId(cvRequestAttachment.getCvRequestors().getRequestorId());
			requestAttachmentsDTO
					.setFileContent(Base64.getEncoder().encodeToString(cvRequestAttachment.getFileContent())
					// BinaryArrayGsonUtil.gson.toJson(cvRequestAttachment.getFileContent())
					// new String(cvRequestAttachment.getFileContent(), StandardCharsets.UTF_8)
					);
			requestAttachmentsDTO.setFileName(cvRequestAttachment.getFileName());
			requestAttachmentsDTO.setMimeType(cvRequestAttachment.getMimeType());
			return new ResponseEntity<>(requestAttachmentsDTO, HttpStatus.OK);
		} else {
			BaseController.log.error("ResponseHub Attachment not found: " + attachmentId);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

	}

	@GetMapping("/responseHub/events/files")
	public ResponseEntity<?> getAttachments() {

		try {
			return new ResponseEntity<>(cvResponseHubAttachmentsService.findAllResponseHubAttachments(), HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@DeleteMapping("/responseHub/eventFolder/{folderId}")
	public ResponseEntity<?> deleteEventFolder(@PathVariable(required = true) String folderId) {

		try {
			cvDocFolderService.delete(Long.valueOf(folderId));
			return new ResponseEntity<>(true, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/responseHub/eventFolderInfo")
	public ResponseEntity<?> getEventFolder(@RequestParam(name = "folderId") String folderId) {

		try {
			List<DocMgrFilesDTO> results = cvResponseHubAttachmentsService.getEventFolderById(Long.valueOf(folderId));
			if (results.size() > 0) {
				return new ResponseEntity<>(results.get(0), HttpStatus.OK);
			} else {
				return new ResponseEntity<>(new DocMgrFilesDTO(Long.valueOf(folderId), 0L), HttpStatus.OK);
			}
		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
