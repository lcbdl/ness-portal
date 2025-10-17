package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteAttachment;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteAttachmentRepository;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteRepository;
import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;

@Service
@Transactional
public class WmsDeliverySiteAttachmentService implements IWmsDeliverySiteAttachmentService {

	@Autowired
	private IWmsDeliverySiteAttachmentRepository repository;
	@Autowired
	private IWmsDeliverySiteRepository deliverySiteRepository;

	/**
	 * Find an attachment by its ID and associated delivery site ID. It is used for
	 * downloading attachment.
	 */
	@Override
	@Transactional(readOnly = true)
	public Optional<DeliverySiteAttachmentDTO> findByIdAndDeliverySiteId(Long attachmentId, Long deliverySiteId) {
		return repository.findById(attachmentId).map(data -> convertToDTO(data, true));
	}

	@Override
	@Transactional
	public void deleteAttachment(Long deliverySiteId, Long attachmentId) {
		repository.findByDeliverySiteIdAndId(deliverySiteId, attachmentId).ifPresent(attachment -> {
			repository.delete(attachment);
		});
	}

	@Override
	@Transactional
	public List<DeliverySiteAttachmentDTO> saveDeliverySiteAttachments(Long deliverySiteId, MultipartFile[] files)
			throws IOException {
		WmsDeliverySite deliverySite = deliverySiteRepository.findById(deliverySiteId).orElseThrow(
				() -> new EntityNotFoundException("Can not found delivery site with ID=" + deliverySiteId));

		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			WmsDeliverySiteAttachment attachment = new WmsDeliverySiteAttachment();
			attachment.setDeliverySite(deliverySite);
			attachment.setFileName(fileName);
			attachment.setFileSize(Long.valueOf(file.getBytes().length));
			attachment.setMimeType(file.getContentType());
			attachment.setFileContent(file.getBytes());
			attachment.setCreatedBy(deliverySite.getCreatedBy());
			attachment.setLastUpdatedBy(deliverySite.getLastUpdatedBy());
			repository.save(attachment);
		}

		// Return this delivery site's attachments without file content
		return repository.findByDeliverySiteIdWithoutContent(deliverySiteId).stream()
				.map(data -> convertToDTO(data, false)).collect(Collectors.toList());
	}

	private DeliverySiteAttachmentDTO convertToDTO(WmsDeliverySiteAttachment entity, boolean withContent) {
		return DeliverySiteAttachmentDTO.builder().attachmentId(entity.getAttachmentId())
				// if withContent is true, it return the base64 encoded file content.
				.fileContent(withContent ? Base64.getEncoder().encodeToString(entity.getFileContent()) : null)
				.mimeType(entity.getMimeType()).characterSet(entity.getCharacterSet()).fileName(entity.getFileName())
				.notes(entity.getNotes()).creationDate(entity.getCreationDate()).createdBy(entity.getCreatedBy())
				.lastUpdateDate(entity.getLastUpdateDate()).lastUpdatedBy(entity.getLastUpdatedBy())
				.fileSize(entity.getFileSize()).build();
	}
}
