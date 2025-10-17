package ca.gc.hc.sdp.api.controller;

import java.util.Base64;
import java.util.List;
import java.util.Locale;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;
import ca.gc.hc.sdp.api.service.CvRequestAttachmentsService;
import ca.gc.hc.sdp.api.service.CvRequestHeaderAttachmentsService;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;

public class RequestorController extends BaseController {

	@Autowired
	private CvRequestAttachmentsService cvRequestAttachmentsService;

	@Autowired
	private CvRequestHeaderAttachmentsService cvRequestHeaderAttachmentsService;

	/**
	 * Uploads files for a requestor.
	 *
	 * @param id
	 *            requestor ID
	 * @param files
	 *            array of files to upload
	 * @return status of upload
	 */
	@PostMapping("/requestor/{id}/upload")
	public ResponseEntity<?> uploadFile(@PathVariable(required = true) String id,
			@RequestParam("files") MultipartFile[] files) {

		try {
			cvRequestAttachmentsService.saveAllAttachmentsByRequestorId(Long.parseLong(id), files);

			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Uploads files for a specific event under a requestor.
	 *
	 * @param requestorId
	 *            requestor ID
	 * @param eventId
	 *            event ID
	 * @param files
	 *            list of attachments DTOs
	 * @return status of upload
	 */
	@PostMapping("/requestor/{requestorId}/events/{eventId}/uploadFiles")
	public ResponseEntity<?> uploadFile(@PathVariable(required = true) String requestorId,
			@PathVariable(required = true) String eventId, @RequestBody List<RequestAttachmentsDTO> files) {

		try {
			cvRequestAttachmentsService.saveAllAttachmentsByRequestorIdAndEventId(Long.parseLong(requestorId),
					Long.parseLong(eventId), files);

			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Uploads header attachments for a requestor.
	 *
	 * @param id
	 *            requestor ID
	 * @param files
	 *            files to upload
	 * @return status of upload
	 */
	@PostMapping("/requestors/{id}/requestHeaderAttachments/upload")
	public ResponseEntity<?> uploadFilesByRequestor(@PathVariable(required = true) String id,
			@RequestParam("files") MultipartFile[] files) {
		try {
			cvRequestHeaderAttachmentsService.saveAllAttachmentsByRequestorId(Long.parseLong(id), files);

			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Retrieves header attachments for a requestor.
	 *
	 * @param id
	 *            requestor ID
	 * @return list of attachments
	 */
	@GetMapping("/requestors/{id}/requestHeaderAttachments/attachments")
	public ResponseEntity<?> getAttachmentsByRequestor(@PathVariable(required = true) String id) {

		try {
			return new ResponseEntity<>(cvRequestHeaderAttachmentsService.findAllByRequestorId(Long.parseLong(id)),
					HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Uploads header attachments for a request header ID.
	 *
	 * @param id
	 *            request header ID
	 * @param files
	 *            files to upload
	 * @return status of upload
	 */
	@PostMapping("/requestHeader/{id}/upload")
	public ResponseEntity<?> uploadFiles(@PathVariable(required = true) String id,
			@RequestParam("files") MultipartFile[] files) {
		try {
			BaseController.log.debug("Calling uploadFiles API with requestHeaderId: " + id);
			// cvRequestAttachmentsService.saveAllAttachmentsByRequestHeaderId(Long.parseLong(id),
			// files);
			cvRequestHeaderAttachmentsService.saveAllAttachmentsByRequestHeaderId(Long.parseLong(id), files);
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Retrieves all requestor event attachments.
	 *
	 * @return list of attachments
	 */
	@GetMapping("/requestor/events/files")
	public ResponseEntity<?> getAttachments() {

		try {
			return new ResponseEntity<>(cvRequestAttachmentsService.findAllRequestAttachments(), HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Retrieves attachments for a given requestor.
	 *
	 * @param id
	 *            requestor ID
	 * @return list of attachments
	 */
	@GetMapping("/requestor/{id}/attachments")
	public ResponseEntity<?> getAttachmentsForRequestor(@PathVariable(required = true) String id) {

		try {

			return new ResponseEntity<>(cvRequestAttachmentsService.findAllByRequestorId(Long.parseLong(id)),
					HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Deletes an attachment by ID.
	 *
	 * @param attachmentId
	 *            the ID of the attachment
	 * @return status of deletion
	 */
	@DeleteMapping("/requestors/attachments/{attachmentId}")
	public ResponseEntity<?> deleteAttachment(@PathVariable(required = true) String attachmentId) {

		try {
			cvRequestAttachmentsService.deleteAttachmentById(null, Long.parseLong(attachmentId));
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Retrieves an attachment by ID as a DTO with encoded content.
	 *
	 * @param locale
	 *            client locale
	 * @param attachmentId
	 *            the attachment ID
	 * @return attachment DTO or NOT_FOUND
	 */
	@GetMapping("/requestors/attachments/{attachmentId}")
	public HttpEntity<RequestAttachmentsDTO> getAttachment(Locale locale,
			@PathVariable("attachmentId") final String attachmentId) {

		Optional<CvRequestAttachments> cvRequestAttachments = cvRequestAttachmentsService.findAttachmentById(null,
				Long.valueOf(attachmentId));
		if (cvRequestAttachments.isPresent()) {
			CvRequestAttachments cvRequestAttachment = cvRequestAttachments.get();
			RequestAttachmentsDTO requestAttachmentsDTO = new RequestAttachmentsDTO();
			requestAttachmentsDTO.setRequestAttachment(
					Base64.getEncoder().encodeToString(cvRequestAttachment.getRequestAttachment()));
			requestAttachmentsDTO.setFileName(cvRequestAttachment.getFileName());
			requestAttachmentsDTO.setMimeType(cvRequestAttachment.getMimeType());
			return new ResponseEntity<>(requestAttachmentsDTO, HttpStatus.OK);
		} else {
			// TODO: LOG ERROR:
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}

	}
}
