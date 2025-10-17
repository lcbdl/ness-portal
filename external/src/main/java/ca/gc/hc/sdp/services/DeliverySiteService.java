package ca.gc.hc.sdp.services;

import java.util.ArrayList;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.DeliverySiteClient;
import ca.gc.hc.sdp.client.FileClient;
import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;

@Service
public class DeliverySiteService {

	private static final Logger logger = LoggerFactory.getLogger(DeliverySiteService.class);

	@Autowired
	private DeliverySiteClient deliverySiteClient;

	@Autowired
	private FileService fileService;

	@Autowired
	private FileClient fileClient;

	public List<DeliverySiteDTO> getAllDeliverySites(String crid) {
		return deliverySiteClient.getAllDeliverySites(crid);
	}

	public DeliverySiteDTO getDeliverySiteById(Long id) {
		return deliverySiteClient.getDeliverySiteById(id);
	}

	public DeliverySiteDTO saveDeliverySite(DeliverySiteRequestDTO site) {

		DeliverySiteDTO savedSite = deliverySiteClient.saveDeliverySite(site);

		if (site.getFileIds() != null && !site.getFileIds().isEmpty()) {
			String[] fileIds = site.getFileIds().toArray(new String[0]);
			List<DeliverySiteAttachmentDTO> attachments = saveDeliverySiteAttachments(savedSite.getDeliverySiteId(),
					fileIds);
			savedSite.setAttachments(attachments);

			fileService.deleteFilesFromDisk(fileIds);
		}
		return savedSite;
	}

	private List<DeliverySiteAttachmentDTO> saveDeliverySiteAttachments(Long deliverySiteId, String[] fileIds) {
		if (deliverySiteId == null || fileIds == null || fileIds.length == 0) {
			return new ArrayList<>();
		}

		try {
			MultipartFile[] multipartFiles = fileService.readFilesFromDisk("multipleFiles", fileIds);
			if (multipartFiles == null || multipartFiles.length == 0) {
				logger.warn("No files found to upload for delivery site ID={}", deliverySiteId);
				return new ArrayList<>();
			}

			// Call the Feign client to upload attachments
			ResponseEntity<List<DeliverySiteAttachmentDTO>> response = deliverySiteClient
					.uploadAttachments(deliverySiteId, multipartFiles);

			if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null) {
				logger.info("Successfully uploaded {} attachments for delivery site ID={}", response.getBody().size(),
						deliverySiteId);
				return response.getBody();
			} else {
				logger.error("Failed to upload attachments for delivery site ID={}. Status: {}", deliverySiteId,
						response.getStatusCode());
				return new ArrayList<>();
			}

		} catch (Exception ex) {
			logger.error("Error uploading attachments for delivery site ID={}: {}", deliverySiteId, ex.getMessage(),
					ex);
			return new ArrayList<>();
		}
	}

	public DeliverySiteDTO updateDeliverySite(Long id, DeliverySiteRequestDTO site) {
		DeliverySiteDTO savedSite = deliverySiteClient.updateDeliverySite(id, site);
		if (site.getFileIds() != null && !site.getFileIds().isEmpty()) {
			String[] fileIds = site.getFileIds().toArray(new String[0]);
			List<DeliverySiteAttachmentDTO> attachments = saveDeliverySiteAttachments(savedSite.getDeliverySiteId(),
					fileIds);
			savedSite.setAttachments(attachments);

			fileService.deleteFilesFromDisk(fileIds);
		}
		return savedSite;
	}

	public List<DeliverySiteDTO> findDuplicateDeliverySites(DeliverySiteRequestDTO site) {
		return deliverySiteClient.findDuplicateDeliverySites(site);
	}

	public void deleteDeliverySite(Long id) {
		deliverySiteClient.deleteDeliverySite(id);
	}

	public List<String> findCityNames(String crid, String query, Integer top) {
		return deliverySiteClient.findCityNames(crid, query, top);
	}

	public List<String> findAllStatusByRequestorId(String crid) {
		return deliverySiteClient.findAllStatusByRequestorId(crid);
	}

	public List<String> findDeliverySiteNames(String crid, String query, Integer top) {
		return deliverySiteClient.findDeliverySiteNames(crid, query, top);
	}

	public DeliverySiteAttachmentDTO findDeliverySiteAttachment(Long deliverySiteId, Long attachmentId) {
		return deliverySiteClient.findDeliverySiteAttachment(deliverySiteId, attachmentId);

	}

	public void deleteAttachment(Long deliverySiteId, Long attachmentId) {
		deliverySiteClient.deleteDeliverySiteAttachment(deliverySiteId, attachmentId);
	}
}
