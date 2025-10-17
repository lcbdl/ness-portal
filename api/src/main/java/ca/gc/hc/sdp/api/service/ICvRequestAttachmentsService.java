package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;

public interface ICvRequestAttachmentsService {

	void saveAllAttachmentsByRequestorId(Long requestorId, MultipartFile[] files) throws IOException;

	void saveAllAttachmentsByRequestorIdAndEventId(Long requestorId, Long eventId, List<RequestAttachmentsDTO> files)
			throws IOException;

	void saveAllAttachmentsByRequestHeaderId(Long requestHeaderId, MultipartFile[] files) throws IOException;

	List<RequestAttachmentsDTO> findAllRequestAttachments();

	List<RequestAttachmentsDTO> findAllByRequestorId(Long requestorId);

	void deleteAttachmentById(Long requestorId, Long attachmentId);

	Optional<CvRequestAttachments> findAttachmentById(Long requestorId, Long attachmentId);

	Page<CvRequestAttachments> findAllAttachmentsByFolderId(int pageNo, int pageSize, Optional<String[]> sortBy,
			Map<String, String> requestParams, String language);

	List<RequestAttachmentsDTO> convertEntityToRequestAttachmentDTOs(
			List<CvRequestAttachments> cvRequestAttachmentsList);

	long countAll();
}
