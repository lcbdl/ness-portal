package ca.gc.hc.sdp.services;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.EventFolderClient;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;

@Service
public class EventFolderService {
	private static final Logger logger = LoggerFactory.getLogger(EventFolderService.class);

	// @Value("${operation.dashboard.ppeEventFolder}")
	// protected String requestURL;
	@Autowired
	EventFolderClient eventFolderClient;
	/*
	 * public DocMgrFoldersDTO saveEvent(DocMgrFoldersDTO docMgrFoldersDTO, String
	 * ftp) throws IllegalStateException { logger.debug("::saveEvent:");
	 * 
	 * HttpHeaders headers = new HttpHeaders();
	 * headers.setContentType(MediaType.APPLICATION_JSON);
	 * 
	 * HttpEntity<DocMgrFoldersDTO> entity = new HttpEntity<>(docMgrFoldersDTO,
	 * headers); RestTemplate restTemplate = new RestTemplate();
	 * ResponseEntity<DocMgrFoldersDTO> response = restTemplate.exchange(requestURL
	 * + "/requestors/" + ftp, HttpMethod.POST, entity, DocMgrFoldersDTO.class);
	 * logger.debug("Response from Event Service: " + response); return null; }
	 */
	public DocMgrFoldersDTO saveEvent(DocMgrFoldersDTO docMgrFoldersDTO, String ftp, String pid, Locale locale)
			throws IllegalStateException {
		logger.debug("FC::saveEvent:");
		DocMgrFoldersDTO newDocMgrFoldersDTO = eventFolderClient.addEventByRequestor(ftp, pid, docMgrFoldersDTO,
				locale.getLanguage());
		/*
		 * DocMgrFoldersDTO newDocMgrFoldersDTO = null; HttpHeaders headers = new
		 * HttpHeaders(); headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * HttpEntity<DocMgrFoldersDTO> entity = new HttpEntity<>(docMgrFoldersDTO,
		 * headers); RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<DocMgrFoldersDTO> response = restTemplate.exchange( requestURL
		 * + "/requestors/" + ftp + "/profile/" + pid, HttpMethod.POST, entity,
		 * DocMgrFoldersDTO.class); logger.debug("Response from Event Service: " +
		 * response); if (response != null && response.getStatusCode() == HttpStatus.OK)
		 * newDocMgrFoldersDTO = response.getBody();
		 * 
		 */
		return newDocMgrFoldersDTO;
	}

	public List<DocMgrFoldersDTO> getEventsByStatus(String status, Locale locale) {
		logger.debug("FC::getDocMgrFoldersByStatus:");
		List<DocMgrFoldersDTO> docMgrFoldersDTOs = eventFolderClient.getEventsByStatus(status, locale.getLanguage());
		/*
		 * List<DocMgrFoldersDTO> docMgrFoldersDTOs = new ArrayList<DocMgrFoldersDTO>();
		 * 
		 * HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * HttpEntity entity = new HttpEntity<>(headers);
		 * 
		 * RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<List<DocMgrFoldersDTO>> response =
		 * restTemplate.exchange(requestURL + "/status/" + status, HttpMethod.GET,
		 * entity, new ParameterizedTypeReference<List<DocMgrFoldersDTO>>() { });
		 * logger.debug("Response from Event Service: " + response); if (response !=
		 * null && response.getStatusCode() == HttpStatus.OK) docMgrFoldersDTOs =
		 * response.getBody();
		 * 
		 */
		return docMgrFoldersDTOs;
	}

	public List<DocMgrFilesDTO> getSummaryFields(Locale locale) {
		logger.debug("FC::getSummaryFields:");
		List<DocMgrFilesDTO> docMgrFilesDTOs = eventFolderClient.getSummaryFields(locale.getLanguage());
		/*
		 * List<DocMgrFilesDTO> docMgrFilesDTOs = new ArrayList<DocMgrFilesDTO>();
		 * 
		 * HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * HttpEntity entity = new HttpEntity<>(headers);
		 * 
		 * RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<List<DocMgrFilesDTO>> response =
		 * restTemplate.exchange(requestURL + "/summaryFields", HttpMethod.GET, entity,
		 * new ParameterizedTypeReference<List<DocMgrFilesDTO>>() { });
		 * logger.debug("Response from Event Service: " + response); if (response !=
		 * null && response.getStatusCode() == HttpStatus.OK) docMgrFilesDTOs =
		 * response.getBody();
		 * 
		 */
		return docMgrFilesDTOs;
	}

	public List<DocMgrFilesDTO> getSummaryField(String id, Locale locale) {
		logger.debug("FC::getSummaryField: {}", id);
		List<DocMgrFilesDTO> docMgrFilesDTOs = eventFolderClient.getSummaryField(locale.getLanguage(), id);
		return docMgrFilesDTOs;
	}

	public Boolean updateEventsStatus(String id, String sid, Locale locale) {
		logger.debug("FC::updateEventsStatus:");
		try {
			eventFolderClient.updateEventsStatus(id, sid, locale.getLanguage());
			return true;
		} catch (Exception e) {
			return false;
		}
	}
}
