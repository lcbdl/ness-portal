package ca.gc.hc.sdp.services;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.CalendarEventClient;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;

@Service
public class CalendarEventService {
	private static final Logger logger = LoggerFactory.getLogger(CalendarEventService.class);
	/*
	 * @Value("${operation.dashboard.ppeCalendarEvents}") protected String
	 * requestURL;
	 * 
	 * @Value("${operation.requestProfile.post}") protected String
	 * requestProfilePostURL;
	 */
	@Autowired
	CalendarEventClient calendarEventClient;

	public CalendarEventsDTO saveCalendarEvent(CalendarEventsDTO calendarEventsDTO, String ftp, String pid)
			throws IllegalStateException {
		logger.debug("FC::saveCalendarEvent:");
		CalendarEventsDTO newCalendarEventsDTO = calendarEventClient.saveCalendarEvent(calendarEventsDTO, ftp, pid);
		/*
		 * CalendarEventsDTO newCalendarEventsDTO = null; HttpHeaders headers = new
		 * HttpHeaders(); headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * requestProfilePostURL = requestProfilePostURL.replace("{id}", ftp);
		 * requestProfilePostURL = requestProfilePostURL.replace("{pid}", pid);
		 * HttpEntity<CalendarEventsDTO> entity = new HttpEntity<>(calendarEventsDTO,
		 * headers); RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<CalendarEventsDTO> response = restTemplate.exchange(
		 * requestProfilePostURL + "/calendarEvents/save", HttpMethod.POST, entity,
		 * CalendarEventsDTO.class); logger.debug("Response from Event Service: " +
		 * response); if (response != null && response.getStatusCode() == HttpStatus.OK)
		 * newCalendarEventsDTO = response.getBody();
		 * 
		 */
		return newCalendarEventsDTO;
	}

	public List<CalendarEventsDTO> getCalendarEventsByStatus(String status) {
		logger.debug("FC::getCalendarEventsByStatus:");
		List<CalendarEventsDTO> calendarEventsDTOs = calendarEventClient.getCalendarEventsByStatus(status);
		/*
		 * List<CalendarEventsDTO> calendarEventsDTOs = new
		 * ArrayList<CalendarEventsDTO>();
		 * 
		 * HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * HttpEntity entity = new HttpEntity<>(headers);
		 * 
		 * RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<List<CalendarEventsDTO>> response =
		 * restTemplate.exchange(requestURL + "/status/" + status, HttpMethod.GET,
		 * entity, new ParameterizedTypeReference<List<CalendarEventsDTO>>() { });
		 * logger.debug("Response from calendar event service: " + response); if
		 * (response != null && response.getStatusCode() == HttpStatus.OK)
		 * calendarEventsDTOs = response.getBody();
		 * 
		 */
		return calendarEventsDTOs;
	}

	public void deleteCalendarEvent(String eventId, Locale locale) {
		logger.debug("FC::deleteCalendarEvent: {}", eventId);
		calendarEventClient.deleteCalendarEvent(eventId);
		/*
		 * HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.APPLICATION_JSON);
		 * 
		 * HttpEntity<Object> entity = new HttpEntity<>(headers);
		 * 
		 * RestTemplate restTemplate = new RestTemplate(); ResponseEntity<String>
		 * response = restTemplate.exchange(requestURL + "/" + eventId,
		 * HttpMethod.DELETE, entity, String.class); if (response.getStatusCode() ==
		 * HttpStatus.OK) return response; return new ResponseEntity<>(null,
		 * HttpStatus.INTERNAL_SERVER_ERROR);
		 */

	}
}
