package ca.gc.hc.sdp.controllers;

import java.time.LocalDateTime;
import java.time.ZoneId;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeParseException;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.validation.Valid;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Controller;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.CalendarEventForm;
import ca.gc.hc.sdp.services.CalendarEventService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class CalendarEventManagementController extends BaseController {
	private static final Logger logger = LoggerFactory.getLogger(CalendarEventManagementController.class);

	@Autowired
	private CalendarEventService calendarEventService;

	private ZoneId zoneId = ZoneId.systemDefault();

	@Autowired
	Tracer tracer;

	// TODO: delete this when we don't need it after migrage to Solid.js UI.
	@PostMapping("/{page}/calendarEventCreate")
	@ResponseBody
	public ResponseEntity<CalendarEventForm> calendarEventCreateSubmit(@PathVariable("page") final String page,
			@Valid @ModelAttribute("CalendarEventForm") CalendarEventForm calendarEventForm,
			BindingResult bindingResult, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		String crid = retrieveRequestorId(currentRequestorId);
		// if(!adminRole) return new ResponseEntity(null,
		// HttpStatus.METHOD_NOT_ALLOWED);

		if (bindingResult.hasErrors()) {
			Map errorsByField = validateSubmittedForm(bindingResult, locale);
			return new ResponseEntity(errorsByField, HttpStatus.NOT_ACCEPTABLE);
		}

		DateTimeFormatter df = DateTimeFormatter.ofPattern(Constants.CALENDAR_EVENT_DATE_TIME_FORMAT);
		// MM/dd/yyyy H:mm
		LocalDateTime startTime = LocalDateTime
				.parse(calendarEventForm.getEventStartDate() + " " + calendarEventForm.getEventStartTime(), df);
		LocalDateTime endTime = LocalDateTime
				.parse(calendarEventForm.getEventEndDate() + " " + calendarEventForm.getEventEndTime(), df);

		if (!validateDate(startTime, endTime)) {
			return new ResponseEntity(null, HttpStatus.NOT_ACCEPTABLE);
		}

		Long newCalendarEventId = null;
		logger.debug("current requestor id: [" + crid + "]");
		logger.debug("current requestor profile id: [" + userId + "]");
		logger.debug("default zone id: [" + zoneId + "]");

		CalendarEventsDTO calendarEventsDTO = CalendarEventsDTO.builder()
				.eventTitleEng(calendarEventForm.getEventTitleEng()).eventTitleFrc(calendarEventForm.getEventTitleFrc())
				.eventLocation(calendarEventForm.getEventLocation())
				.eventOrganizer(calendarEventForm.getEventOrganizer())
				.eventDescription(calendarEventForm.getEventTopic()).locale(locale.getLanguage())
				.startTime(startTime.atZone(zoneId)).endTime(endTime.atZone(zoneId)).build();

		calendarEventsDTO.setStatus(calendarEventForm.getEventStatus());

		calendarEventsDTO = calendarEventService.saveCalendarEvent(calendarEventsDTO, crid, userId);

		if (calendarEventsDTO != null)
			newCalendarEventId = calendarEventsDTO.getEventId();
		calendarEventForm.setEventId(newCalendarEventId);
		return new ResponseEntity(calendarEventForm, HttpStatus.CREATED);
	}

	// For the new Solid.js application/json post request
	@PostMapping("/{page}/calendarEvents")
	@ResponseBody
	public ResponseEntity<CalendarEventForm> createCalendarEvent(@PathVariable("page") final String page,
			@Valid @RequestBody CalendarEventForm calendarEventForm, BindingResult bindingResult, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		String crid = retrieveRequestorId(currentRequestorId);
		// if(!adminRole) return new ResponseEntity(null,
		// HttpStatus.METHOD_NOT_ALLOWED);

		if (bindingResult.hasErrors()) {
			Map errorsByField = validateSubmittedForm(bindingResult, locale);
			return new ResponseEntity(errorsByField, HttpStatus.NOT_ACCEPTABLE);
		}

		try {
			DateTimeFormatter df = DateTimeFormatter.ofPattern(Constants.CALENDAR_EVENT_DATE_TIME_FORMAT);
			// MM/dd/yyyy H:mm
			// DateTimeFormatter df = DateTimeFormatter.ofPattern("yyyy-MM-dd H:mm");
			// yyyy-MM-dd H:mm
			LocalDateTime startTime = LocalDateTime
					.parse(calendarEventForm.getEventStartDate() + " " + calendarEventForm.getEventStartTime(), df);
			LocalDateTime endTime = LocalDateTime
					.parse(calendarEventForm.getEventEndDate() + " " + calendarEventForm.getEventEndTime(), df);

			if (!validateDate(startTime, endTime)) {
				return new ResponseEntity(null, HttpStatus.NOT_ACCEPTABLE);
			}

			Long newCalendarEventId = null;
			logger.debug("current requestor id: [" + crid + "]");
			logger.debug("current requestor profile id: [" + userId + "]");
			logger.debug("default zone id: [" + zoneId + "]");

			CalendarEventsDTO calendarEventsDTO = CalendarEventsDTO.builder()
					.eventTitleEng(calendarEventForm.getEventTitleEng())
					.eventTitleFrc(calendarEventForm.getEventTitleFrc())
					.eventLocation(calendarEventForm.getEventLocation())
					.eventOrganizer(calendarEventForm.getEventOrganizer())
					.eventDescription(calendarEventForm.getEventTopic()).locale(locale.getLanguage())
					.startTime(startTime.atZone(zoneId)).endTime(endTime.atZone(zoneId)).build();

			calendarEventsDTO.setStatus(calendarEventForm.getEventStatus());

			calendarEventsDTO = calendarEventService.saveCalendarEvent(calendarEventsDTO, crid, userId);

			if (calendarEventsDTO != null)
				newCalendarEventId = calendarEventsDTO.getEventId();
			calendarEventForm.setEventId(newCalendarEventId);
			return new ResponseEntity(calendarEventForm, HttpStatus.CREATED);
		} catch (DateTimeParseException e) {
			return new ResponseEntity(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/{page}/calendarEvents/status/{id}")
	@ResponseBody
	public ResponseEntity<List<CalendarEventsDTO>> calendarEvents(@PathVariable("page") final String page,
			@PathVariable(required = true) String id, Locale locale) {
		logger.debug("current status id: [" + id + "]");
		// List<CalendarEventsDTO> calendarEventsDTOs =
		// calendarEventService.getCalendarEventsByStatus(id);
		logger.debug("traceId:" + tracer.currentSpan().context().traceId());

		List<CalendarEventsDTO> calendarEventsDTOs = calendarEventService.getCalendarEventsByStatus(id);
		return new ResponseEntity<List<CalendarEventsDTO>>(calendarEventsDTOs, HttpStatus.OK);
	}

	@DeleteMapping(value = "/{page}/calendarEvents/{eventId}")
	@ResponseBody
	public ResponseEntity<?> deleteCalendarEvent(@PathVariable("page") final String page, Locale locale,
			@PathVariable("eventId") final String eventId) {
		calendarEventService.deleteCalendarEvent(eventId, locale);
		return new ResponseEntity<>(HttpStatus.OK);
	}

	private Boolean validateDate(LocalDateTime startTime, LocalDateTime endTime) {
		return endTime.isAfter(startTime);
	}
}