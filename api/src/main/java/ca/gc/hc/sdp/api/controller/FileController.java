package ca.gc.hc.sdp.api.controller;

import java.util.Base64;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.api.service.ICvResponseHubAttachmentsService;
import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.RequestorFileDTO;

@RestController
public class FileController extends BaseController {
	@Autowired
	private ICvResponseHubAttachmentsService iCvResponseHubAttachmentsService;

	@PostMapping(value = "/newresponsehub/uploadFile/{folderId}/{requestorId}/{requestorProfileId}")
	public ResponseEntity<?> uploadFile(@PathVariable(required = true) String folderId,
			@PathVariable(required = true) String requestorId, @PathVariable(required = true) String requestorProfileId,
			@RequestParam("file") MultipartFile file) {

		try {

			FileUploadResponse response = iCvResponseHubAttachmentsService.saveFile(Long.valueOf(folderId),
					Long.valueOf(requestorId), Long.valueOf(requestorProfileId), file);
			return new ResponseEntity<>(response, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping("/newresponsehub/downloadFile/{requestorFileId}")
	public HttpEntity<RequestorFileDTO> downloadFile(
			@RequestHeader(value = "accept-language", required = false) String language,
			@PathVariable("requestorFileId") final String requestorFileId) {

		Optional<CvResponseHubAttachments> cvOptional = iCvResponseHubAttachmentsService
				.findRequestorFileById(Long.valueOf(requestorFileId));
		if (cvOptional.isPresent()) {
			CvResponseHubAttachments requestorFile = cvOptional.get();
			RequestorFileDTO requestorFileDTO = RequestorFileDTO.builder()
					.requestorId(requestorFile.getCvRequestors().getRequestorId())
					.fileContent(Base64.getEncoder().encodeToString(requestorFile.getFileContent()))
					.fileName(requestorFile.getFileName()).mimeType(requestorFile.getMimeType()).build();
			return new ResponseEntity<>(requestorFileDTO, HttpStatus.OK);
		} else {
			BaseController.log.error("Requestor File not found: " + requestorFileId);
			return new ResponseEntity<>(HttpStatus.NOT_FOUND);
		}
	}
}
