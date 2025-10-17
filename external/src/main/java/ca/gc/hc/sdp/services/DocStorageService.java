package ca.gc.hc.sdp.services;

import ca.gc.hc.sdp.client.FileClient;
import ca.gc.hc.sdp.client.RequestorClient;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class DocStorageService {
	private static final Logger log = LoggerFactory.getLogger(DocStorageService.class);
	/*
	 * @Value("${operation.requestAssistance.post}") protected String
	 * requestAssistancePOSTURL;
	 * 
	 * @Value("${operation.nationalDocumentRepository.post}") protected String
	 * nationalDocumentRepositoryPOSTURL;
	 * 
	 * @Value("${operation.nationalDocumentRepository.get}") protected String
	 * nationalDocumentRepositoryGETURL;
	 * 
	 * @Value("${operation.requestAssistance.get}") protected String
	 * requestAssistanceGETURL;
	 * 
	 */
	@Autowired
	RequestorClient requestorClient;
	@Autowired
	FileClient fileClient;
	// @Autowired
	// private ApiBusinessService apiBusinessService;

	/*
	 * @Autowired private JSonBusinessService jsonBusinessService;
	 */
	// final Tika tika = new Tika();

	/*
	 * private RequestAttachmentsDTO createRequestAttachmentDTO(MultipartFile file)
	 * throws IOException { RequestAttachmentsDTO requestAttachmentsDTO = new
	 * RequestAttachmentsDTO(); if (file.getOriginalFilename() != null) { String
	 * fileName = StringUtils.cleanPath(file.getOriginalFilename());
	 * requestAttachmentsDTO.setFileName(fileName);
	 * requestAttachmentsDTO.setMimeType(file.getContentType());
	 * requestAttachmentsDTO.setFileSize(file.getSize());
	 * requestAttachmentsDTO.setRequestAttachment(new String(file.getBytes())); }
	 * return requestAttachmentsDTO; }
	 * 
	 */
	/*
	 * public void saveFile(List<MultipartFile> files, String responseEventId,
	 * Locale locale, String ftp) throws IOException { String eventID =
	 * nationalDocumentRepositoryPOSTURL.replace("{eventId}", responseEventId);
	 * String apiURL = eventID.replace("{requestorId}", ftp);
	 * log.debug("::saveFile: {}", apiURL); HttpHeaders headers = new HttpHeaders();
	 * headers.setContentType(MediaType.APPLICATION_JSON);
	 * 
	 * List<RequestAttachmentsDTO> body = new ArrayList<>(); for (MultipartFile file
	 * : files) { RequestAttachmentsDTO requestAttachmentsDTO =
	 * createRequestAttachmentDTO(file); body.add(requestAttachmentsDTO); }
	 * 
	 * HttpEntity<Object> entity = new HttpEntity<>(body, headers);
	 * 
	 * RestTemplate restTemplate = new RestTemplate();
	 * 
	 * ResponseEntity<List<RequestAttachmentsDTO>> response =
	 * restTemplate.exchange(apiURL, HttpMethod.POST, entity, new
	 * ParameterizedTypeReference<List<RequestAttachmentsDTO>>() { });
	 * 
	 * // Integer responseCode =
	 * apiBusinessService.doPostRequestForFileUpload(apiURL, // files,
	 * locale.toLanguageTag()); }
	 * 
	 */

	public boolean saveFile(List<MultipartFile> files, Locale locale, String ftp) {
		log.debug("FC::saveFile: {}", ftp);
		try {
			fileClient.uploadFile(ftp, files, locale.getLanguage());
			return true;
		} catch (Exception e) {
			log.error(e.getMessage());
		}
		return false;
		// String apiURL = requestAssistancePOSTURL.replace("{id}", ftp);
		// Integer responseCode = apiBusinessService.doPostRequestForFileUpload(apiURL,
		// files, locale.toLanguageTag());
	}

	/*
	 * //Not calling API yet public Optional<Doc> getFile(Integer fileId) {
	 * Optional<Doc> emptyFile = Optional.empty(); try { for (Doc file : fileList) {
	 * if (file.getId() == fileId) { return Optional.of(file); } } } catch
	 * (Exception e) { System.out.println(e); } return emptyFile; }
	 */

	public List<RequestAttachmentsDTO> getFiles(Locale locale) {
		log.debug("FC::getFiles");
		return requestorClient.getAttachments();
		/*
		 * String successResponse = ""; String apiURL =
		 * nationalDocumentRepositoryGETURL; HttpURLConnection connection =
		 * apiBusinessService.getApiConnection(apiURL); // Get response code Integer
		 * responseCode = apiBusinessService.doGetRequest((HttpURLConnection)
		 * connection, locale.getLanguage()); if (responseCode != null && responseCode
		 * == HttpURLConnection.HTTP_OK) { // Get result successResponse =
		 * apiBusinessService.getResponse(connection, true); } else { if (responseCode
		 * != null && responseCode.intValue() >= 400) { String errorResponse =
		 * apiBusinessService.getResponse(connection, false); if
		 * (responseCode.intValue() == 404) { return null; } else { throw new
		 * CustomException("getMasterListAttachments: url=" + connection.getURL() +
		 * " HTTP status code=" + responseCode + " Response=" + errorResponse); } } }
		 * 
		 * return jsonBusinessService.deserializeJsonStringToObjectList(successResponse,
		 * RequestAttachmentsDTO[].class);
		 * 
		 */
	}

	public List<RequestAttachmentsDTO> getFilesForRequestor(Locale locale, String ftp) {
		log.debug("FC::getFilesForRequestor: {}", ftp);
		return requestorClient.getAttachmentsForRequestor(ftp);
		/*
		 * String successResponse = ""; String apiURL =
		 * requestAssistanceGETURL.replace("{id}", ftp); HttpURLConnection connection =
		 * apiBusinessService.getApiConnection(apiURL); // Get response code Integer
		 * responseCode = apiBusinessService.doGetRequest((HttpURLConnection)
		 * connection, locale.getLanguage()); if (responseCode != null && responseCode
		 * == HttpURLConnection.HTTP_OK) { // Get result successResponse =
		 * apiBusinessService.getResponse(connection, true); } else { if (responseCode
		 * != null && responseCode.intValue() >= 400) { String errorResponse =
		 * apiBusinessService.getResponse(connection, false); if
		 * (responseCode.intValue() == 404) { return null; } else { throw new
		 * CustomException("getMasterListAttachments: url=" + connection.getURL() +
		 * " HTTP status code=" + responseCode + " Response=" + errorResponse); } } }
		 * 
		 * return jsonBusinessService.deserializeJsonStringToObjectList(successResponse,
		 * RequestAttachmentsDTO[].class);
		 * 
		 */
	}
}
