package ca.gc.hc.sdp.api.controller;

import java.util.Arrays;
import java.util.List;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;
import ca.gc.hc.sdp.api.service.CvCalendarEventsService;
import ca.gc.hc.sdp.api.service.ICvCalendarEventsService;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;

@RestController
public class CalendarEventController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(CalendarEventController.class);

	@Autowired
	private ICvCalendarEventsService iCvCalendarEventsService;

	@Autowired
	private CvCalendarEventsService cvCalendarEventsService;

	@Autowired
	private Tracer tracer;

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/requestors/{id}/calendarEvents/save", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> saveCalendarEventByRequestor(@PathVariable(required = true) String id,
			@RequestBody CalendarEventsDTO calendarEventsDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling saveCalendarEventByRequestor API with requestorId [" + id + "]");
		try {
			CvCalendarEvents cvCalendarEvents = iCvCalendarEventsService.save(Long.parseLong(id), calendarEventsDTO);
			calendarEventsDTO.setEventId(cvCalendarEvents.getCalendarEventId());
			return new ResponseEntity<>(calendarEventsDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/requestors/{id}/profile/{pid}/calendarEvents/save", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> saveCalendarEventByRequestorAndRequestorProfile(@PathVariable(required = true) String id,
			@PathVariable(required = true) String pid, @RequestBody CalendarEventsDTO calendarEventsDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log
				.debug("Calling saveCalendarEventByRequestorAndRequestorProfile API with requestorId [" + id + "]");
		BaseController.log.debug(
				"Calling saveCalendarEventByRequestorAndRequestorProfile API with requestorProfileId [" + pid + "]");
		try {
			CvCalendarEvents cvCalendarEvents = iCvCalendarEventsService.save(Long.parseLong(id), Long.parseLong(pid),
					calendarEventsDTO);
			calendarEventsDTO.setEventId(cvCalendarEvents.getCalendarEventId());
			return new ResponseEntity<>(calendarEventsDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/calendarEvents/status/{id}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> getCalendarEventsByStatus(@PathVariable(required = true) String id,
			@RequestHeader(value = "accept-language", required = false) final String language) {

		logger.debug("traceId:" + tracer.currentSpan().context().traceId());
		logger.debug("Calling getCalendarEventsByStatus API with status [" + id + "]");
		try {
			int[] ids = Arrays.stream(id.split(",")).mapToInt(Integer::parseInt).toArray();
			List<CalendarEventsDTO> calendarEventsDTOs = iCvCalendarEventsService.getAllByStatus(ids);
			return new ResponseEntity<>(calendarEventsDTOs, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@DeleteMapping("/calendarEvents/{calendarEventId}")
	public ResponseEntity<?> deleteUpcomingCalendarEvent(@PathVariable(required = true) String calendarEventId) {
		try {
			cvCalendarEventsService.deleteCalendarEvent(Long.parseLong(calendarEventId));
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
