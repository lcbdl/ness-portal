package ca.gc.hc.sdp.services;

import java.io.IOException;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.EventFolderClient;
import ca.gc.hc.sdp.client.FileClient;
import ca.gc.hc.sdp.client.ResponseHubAttachmentClient;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class ResponseHubService extends BaseBusinessService {
	private static final Logger log = LoggerFactory.getLogger(ResponseHubService.class);

	@Autowired
	ResponseHubAttachmentClient responseHubAttachmentClient;
	@Autowired
	FileClient fileClient;
	@Autowired
	EventFolderClient eventFolderClient;

	public ResponseHubAttachmentsDTO getResponseHubAttachmentsDTOById(String attachmentId, Locale locale) {
		log.debug("FC::getResponseHubAttachmentsDTOById: {}", attachmentId);
		return responseHubAttachmentClient.getResponseHubAttachment(locale.getLanguage(), attachmentId);
	}

	public boolean deleteAttachmentById(String attachmentId, Locale locale) {
		log.debug("FC::deleteAttachmentById: {}", attachmentId);
		try {
			responseHubAttachmentClient.deleteResponseHubAttachment(attachmentId);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
			return false;
		}
	}

	public boolean deleteEventFolderById(String folderId, Locale locale) {
		log.debug("FC::deleteEventFolderById: {}", folderId);
		try {
			responseHubAttachmentClient.deleteEventFolder(folderId);
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
			return false;
		}
	}

	public DocMgrFilesDTO getEventFolderById(String folderId, Locale locale) {
		log.debug("FC::getEventFolderById: {}", folderId);
		return responseHubAttachmentClient.getEventFolder(folderId);
	}

	public List<ResponseHubAttachmentsDTO> getFiles(Locale locale) {
		log.debug("FC::getFiles");
		return responseHubAttachmentClient.getAttachments();
	}

	public boolean saveFile(List<MultipartFile> files, String responseEventId, Locale locale, CustomUserDetails user)
			throws IOException {
		log.debug("FC::saveFile: ");
		// MultipartFile[] mFiles=new MultipartFile[files.size()];
		// files.toArray(mFiles);
		try {
			fileClient.uploadFiles(user.getFptId(), user.getUserProfileId(), responseEventId, files,
					locale.getLanguage());
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
			return false;
		}
	}

	public FileFolderRootDTO getFileFolders(Locale locale) {
		return eventFolderClient.getFileFolders(locale.getLanguage());
	}

	public FileFolderDetails getFileFolder(String folderId, Locale locale) {
		return eventFolderClient.getFileFolder(folderId, locale.getLanguage());
	}
}
