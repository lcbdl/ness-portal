package ca.gc.hc.sdp.api.service;

import java.text.ParseException;
import java.util.List;

import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;

@Service
public interface ICvCalendarEventsService {

	CvCalendarEvents save(Long requestorId, CalendarEventsDTO calendarEventsDTO) throws ParseException;

	CvCalendarEvents save(Long requestorId, Long requestorProfileId, CalendarEventsDTO calendarEventsDTO)
			throws ParseException;

	List<CalendarEventsDTO> getAllByStatus(int[] status) throws ParseException;

	void deleteCalendarEvent(Long calendarEventId);

}
