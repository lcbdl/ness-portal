package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;

public interface IWmsDeliverySiteAttachmentService {

	Optional<DeliverySiteAttachmentDTO> findByIdAndDeliverySiteId(Long attachmentId, Long deliverySiteId);

	List<DeliverySiteAttachmentDTO> saveDeliverySiteAttachments(Long deliverySiteId, MultipartFile[] files)
			throws IOException;

	void deleteAttachment(Long deliverySiteId, Long attachmentId);

}