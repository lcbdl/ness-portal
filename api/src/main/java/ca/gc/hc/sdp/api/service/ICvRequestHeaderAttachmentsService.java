package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.common.dtos.AttachmentsDTO;

import java.io.IOException;
import java.util.List;
import org.springframework.web.multipart.MultipartFile;

public interface ICvRequestHeaderAttachmentsService {

	void saveAllAttachmentsByRequestorId(Long requestorId, MultipartFile[] files) throws IOException;

	void saveAllAttachmentsByRequestHeaderId(Long requestHeaderId, MultipartFile[] files) throws IOException;

	List<AttachmentsDTO> findAllByRequestorId(Long requestorId);

}
