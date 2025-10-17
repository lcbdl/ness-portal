package ca.gc.hc.sdp.api.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvCalendarEventsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;

@Service
public class CvCalendarEventsService extends BaseService implements ICvCalendarEventsService {

	@Autowired
	ICvCalendarEventsRepository iCvCalendarEventsRepository;

	@Autowired
	ICvRequestorsRepository iCvRequestorsRepository;

	@Autowired
	ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	@Override
	@Transactional
	public CvCalendarEvents save(Long requestorId, CalendarEventsDTO calendarEventsDTO) throws ParseException {
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		CvCalendarEvents cvCalendarEvents = new CvCalendarEvents();
		cvCalendarEvents.setCalendarEventTitleEng(calendarEventsDTO.getEventTitleEng());
		cvCalendarEvents.setCalendarEventTitleFrc(calendarEventsDTO.getEventTitleFrc());
		cvCalendarEvents.setCalendarEventLocation(calendarEventsDTO.getEventLocation());
		cvCalendarEvents.setCalendarEventOrganizer(calendarEventsDTO.getEventOrganizer());
		cvCalendarEvents.setCalendarEventStartDateTime(calendarEventsDTO.getStartTime());
		cvCalendarEvents.setCalendarEventEndDateTime(calendarEventsDTO.getEndTime());
		cvCalendarEvents.setCalendarEventDescription(calendarEventsDTO.getEventDescription());
		cvCalendarEvents.setCalendarEventStatus(calendarEventsDTO.getStatus());
		cvCalendarEvents.setCvRequestors(cvRequestors);
		cvCalendarEvents.setLocale(calendarEventsDTO.getLocale());
		cvCalendarEvents = iCvCalendarEventsRepository.save(cvCalendarEvents);
		return cvCalendarEvents;
	}

	@Override
	@Transactional
	public CvCalendarEvents save(Long requestorId, Long requestorProfileId, CalendarEventsDTO calendarEventsDTO)
			throws ParseException {
		CvCalendarEvents cvCalendarEvents = new CvCalendarEvents();
		cvCalendarEvents.setCalendarEventTitleEng(calendarEventsDTO.getEventTitleEng());
		cvCalendarEvents.setCalendarEventTitleFrc(calendarEventsDTO.getEventTitleFrc());
		cvCalendarEvents.setCalendarEventLocation(calendarEventsDTO.getEventLocation());
		cvCalendarEvents.setCalendarEventOrganizer(calendarEventsDTO.getEventOrganizer());
		cvCalendarEvents.setCalendarEventStartDateTime(calendarEventsDTO.getStartTime());
		cvCalendarEvents.setCalendarEventEndDateTime(calendarEventsDTO.getEndTime());
		cvCalendarEvents.setCalendarEventDescription(calendarEventsDTO.getEventDescription());
		cvCalendarEvents.setCalendarEventStatus(calendarEventsDTO.getStatus());
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		cvCalendarEvents.setCvRequestors(cvRequestors);
		cvCalendarEvents.setLocale(calendarEventsDTO.getLocale());
		CvRequestorProfiles cvRequestorProfiles = iCvRequestorProfilesRepository.findById(requestorProfileId).get();
		cvCalendarEvents.setCvRequestorProfiles(cvRequestorProfiles);
		cvCalendarEvents = iCvCalendarEventsRepository.save(cvCalendarEvents);
		return cvCalendarEvents;
	}

	@Override
	@Transactional
	public List<CalendarEventsDTO> getAllByStatus(int[] status) {
		List<CalendarEventsDTO> calendarEventsDTOs = new ArrayList<CalendarEventsDTO>();
		List<CvCalendarEvents> cvCalendarEvents = iCvCalendarEventsRepository.findAllByStatus(status);
		cvCalendarEvents.stream().forEach(elem -> calendarEventsDTOs.add(convert(elem)));
		return calendarEventsDTOs;
	}

	private CalendarEventsDTO convert(CvCalendarEvents cvCalendarEvents) {
		return CalendarEventsDTO.builder().eventId(cvCalendarEvents.getCalendarEventId())
				.eventTitleEng(cvCalendarEvents.getCalendarEventTitleEng())
				.eventTitleFrc(cvCalendarEvents.getCalendarEventTitleFrc())
				.eventLocation(cvCalendarEvents.getCalendarEventLocation())
				.eventOrganizer(cvCalendarEvents.getCalendarEventOrganizer())
				.requestorId(String.valueOf(cvCalendarEvents.getCvRequestors().getRequestorId()))
				.firstName(cvCalendarEvents.getCvRequestorProfiles().getFirstName())
				.lastName(cvCalendarEvents.getCvRequestorProfiles().getLastName())
				.startTime(cvCalendarEvents.getCalendarEventStartDateTime())
				.endTime(cvCalendarEvents.getCalendarEventEndDateTime())
				.eventDescription(cvCalendarEvents.getCalendarEventDescription())
				.status(cvCalendarEvents.getCalendarEventStatus()).locale(cvCalendarEvents.getLocale()).build();
	}

	@Override
	public void deleteCalendarEvent(Long calendarEventId) {
		iCvCalendarEventsRepository.deleteById(calendarEventId);
	}
}
