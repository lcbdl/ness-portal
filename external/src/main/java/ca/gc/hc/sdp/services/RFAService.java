package ca.gc.hc.sdp.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.FileClient;
import ca.gc.hc.sdp.client.RfaClient;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.dtos.ScanResultDTO;

@Service
public class RFAService {

	@Autowired
	FileService fileService;

	private static final Logger logger = LoggerFactory.getLogger(RFAService.class);

	@Value("${operation.dashboard.ppeRequestForAssistance}")
	protected String requestURL;

	@Autowired
	RfaClient rfaClient;
	@Autowired
	FileClient fileClient;

	public RFAResponseDTO submitRFARequest(RFASubmissionDTO rfaSubmissionDTO, String[] attachmentUUIDs, String ftp,
			String language) throws IllegalStateException {
		logger.debug("::submitRFARequest:");

		ResponseEntity<RFAResponseDTO> rfaResponse = rfaClient.saveRFAByRequestor(ftp, rfaSubmissionDTO, language);

		logger.debug("Response from RFA Service: " + rfaResponse);

		// If successfully created request, attach files
		if (rfaResponse != null && rfaResponse.getStatusCode() == HttpStatus.OK
				&& rfaResponse.getBody().getRequestHeaderId() != null && attachmentUUIDs.length > 0) {
			saveAttachments(rfaResponse.getBody().getRequestHeaderId(), attachmentUUIDs);

			fileService.deleteFilesFromDisk(attachmentUUIDs);
		}

		return rfaResponse.getBody();
	}

	private List<ScanResultDTO> saveAttachments(Long requestHeaderId, String[] fileIds) {
		if (requestHeaderId == null || fileIds == null || fileIds.length == 0) {
			return new ArrayList<>();
		}

		try {

			MultipartFile[] multipartFiles = fileService.readFilesFromDisk("multipleFiles", fileIds);
			if (multipartFiles == null || multipartFiles.length == 0) {
				logger.warn("No files found to upload for request header ID={}", requestHeaderId);
				return new ArrayList<>();
			}

			// Call the Feign client to upload attachments
			ResponseEntity<ScanResponseDTO> response = fileClient.uploadAttachmentsByRequestHeaderId(requestHeaderId,
					multipartFiles);

			if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
				logger.info("Successfully uploaded {} attachments for Request Header ID={}",
						response.getBody().getScanResults(), requestHeaderId);
				return response.getBody().getScanResults();
			} else {
				logger.error("Failed to upload attachments for Request Header ID={}. Status: {}", requestHeaderId,
						response.getStatusCode());
				return new ArrayList<>();
			}

		} catch (Exception ex) {
			logger.error("Error uploading attachments for Request Header ID={}: {}", requestHeaderId, ex.getMessage(),
					ex);
			return new ArrayList<>();
		}
	}
}
