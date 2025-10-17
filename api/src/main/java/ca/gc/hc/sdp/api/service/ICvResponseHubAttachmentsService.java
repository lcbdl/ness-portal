package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.data.domain.Page;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;
import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;

public interface ICvResponseHubAttachmentsService {

	void saveAllAttachmentsByRequestorIdAndEventId(Long requestorId, Long requestorProfileId, Long eventId,
			List<ResponseHubAttachmentsDTO> files) throws IOException;

	List<CvResponseHubAttachments> saveAllAttachmentsByRequestorIdAndEventId(Long requestorId, Long requestorProfileId,
			Long eventId, MultipartFile[] files) throws IOException;

	void deleteAttachmentById(Long attachmentId);

	Optional<CvResponseHubAttachments> findAttachmentById(Long attachmentId);

	List<DocMgrFilesDTO> getSummaryFieldsForEventFolder();

	List<DocMgrFilesDTO> getSummaryFieldForEventFolder(Long folderId);

	Page<CvResponseHubAttachments> findAllAttachmentsByFolderId(int pageNo, int pageSize, Optional<String[]> sortBy,
			Map<String, String> requestParams, String language);

	List<ResponseHubAttachmentsDTO> convertEntityToRequestAttachmentDTOs(
			List<CvResponseHubAttachments> cvRequestAttachmentsList, String lang);

	List<ResponseHubAttachmentsDTO> findAllResponseHubAttachments();

	long countAll();

	List<DocMgrFilesDTO> getEventFolderById(Long folderId);

	FileFolderRootDTO getFileFolders();

	FileFolderDetails getFileFolder(Long folderId, String lang);

	FileUploadResponse saveFile(Long folderId, Long requestorId, Long requestorProfileId, MultipartFile file)
			throws IOException;

	Optional<CvResponseHubAttachments> findRequestorFileById(Long requestorFileId);
}
