package ca.gc.hc.sdp.services;

import java.io.IOException;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.FileClient;
import ca.gc.hc.sdp.client.RequestorFileClient;
import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.RequestorFileDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class RequestorFileService extends BaseBusinessService {
	private static final Logger log = LoggerFactory.getLogger(RequestorFileService.class);

	@Autowired
	FileClient fileClient;

	@Autowired
	RequestorFileClient requestorFileClient;

	public FileUploadResponse saveFile(MultipartFile file, String fileFolderId, Locale locale, CustomUserDetails user)
			throws IOException {
		log.debug("VC::saveFile: ");
		try {
			FileUploadResponse response = fileClient.uploadRequestorFile(fileFolderId, user.getFptId(),
					user.getUserProfileId(), file, locale.getLanguage());
			return response;
		} catch (Exception e) {
			log.error(e.getMessage());
			return FileUploadResponse.builder().build();
		}
	}

	public RequestorFileDTO findFile(Locale locale, String requestorFileId) {
		return requestorFileClient.downloadRequestorFile(locale.getLanguage(), requestorFileId);
	}
}
