package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.time.ZonedDateTime;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvCalendarEventsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;

public class CvCalendarEventsServiceTest {

	@Mock
	private ICvCalendarEventsRepository iCvCalendarEventsRepository;
	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;
	@Mock
	private ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	@InjectMocks
	private CvCalendarEventsService cvCalendarEventsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
		cvCalendarEventsService = new CvCalendarEventsService();
		cvCalendarEventsService.iCvCalendarEventsRepository = iCvCalendarEventsRepository;
		cvCalendarEventsService.iCvRequestorsRepository = iCvRequestorsRepository;
		cvCalendarEventsService.iCvRequestorProfilesRepository = iCvRequestorProfilesRepository;
	}

	@Test
	void testDeleteCalendarEvent() {

		// Create mock event
		CvCalendarEvents cvEvent1 = new CvCalendarEvents();
		cvEvent1.setCalendarEventId(1L);
		cvEvent1.setCalendarEventTitleEng("Event 1");
		cvEvent1.setCalendarEventStatus(1);

		// Call the delete method on the service
		cvCalendarEventsService.deleteCalendarEvent(cvEvent1.getCalendarEventId());

		// Verify the repository method was called
		verify(iCvCalendarEventsRepository, times(1)).deleteById(cvEvent1.getCalendarEventId());
	}

	@Test
	void testGetAllByStatus() {
		// Create mock Requestors and RequestorProfiles
		CvRequestors mockRequestor = new CvRequestors();
		mockRequestor.setRequestorId(123L);

		CvRequestorProfiles mockProfile = new CvRequestorProfiles();
		mockProfile.setFirstName("John");
		mockProfile.setLastName("Doe");

		// Create mock events for testing
		CvCalendarEvents cvEvent1 = new CvCalendarEvents();
		cvEvent1.setCalendarEventId(1l);
		cvEvent1.setCalendarEventTitleEng("Event 1");
		cvEvent1.setCalendarEventStatus(1);
		cvEvent1.setCvRequestors(mockRequestor);
		cvEvent1.setCvRequestorProfiles(mockProfile);

		CvCalendarEvents cvEvent2 = new CvCalendarEvents();
		cvEvent2.setCalendarEventId(2l);
		cvEvent2.setCalendarEventTitleEng("Event 2");
		cvEvent2.setCalendarEventStatus(2);
		cvEvent2.setCvRequestors(mockRequestor);
		cvEvent2.setCvRequestorProfiles(mockProfile);

		// Set them as List
		List<CvCalendarEvents> mockEventList = List.of(cvEvent1, cvEvent2);

		// Set test status
		int[] status = {1, 2};

		// Mock repository call
		when(iCvCalendarEventsRepository.findAllByStatus(status)).thenReturn(mockEventList);

		// Call the service method
		List<CalendarEventsDTO> actualEvents = cvCalendarEventsService.getAllByStatus(status);

		System.out.println("actualEvents: " + actualEvents);

		// Validate the result
		assertNotNull(actualEvents);
		assertEquals(2, actualEvents.size());
		assertEquals("Event 1", actualEvents.get(0).getEventTitleEng());
		assertEquals("Event 2", actualEvents.get(1).getEventTitleEng());

		// Verify the repository method was called
		verify(iCvCalendarEventsRepository, times(1)).findAllByStatus(status);
	}

	@Test
	void testSave() throws ParseException {

		// Create mock requestor
		Long requestorId = 1L;
		CvRequestors mockRequestor = new CvRequestors();
		mockRequestor.setRequestorId(requestorId);

		// Set test times
		ZonedDateTime startTime = ZonedDateTime.parse("2025-02-12T09:00:00+00:00");
		ZonedDateTime endTime = ZonedDateTime.parse("2025-02-12T10:00:00+00:00");

		// Create mock CalendarEventsDTO
		CalendarEventsDTO calendarEventsDTO = CalendarEventsDTO.builder().eventTitleEng("Test Event")
				.eventTitleFrc("Test Event").eventLocation("Test Location").eventOrganizer("Test Organizer")
				.startTime(startTime).endTime(endTime).eventDescription("Test Description").status(1).build();

		// Mock the repository to return the requestor
		when(iCvRequestorsRepository.findById(requestorId)).thenReturn(Optional.of(mockRequestor));

		// Define save behaviour ( Mockito defaults null )
		when(iCvCalendarEventsRepository.save(any(CvCalendarEvents.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		// Call the service method
		CvCalendarEvents savedEvent = cvCalendarEventsService.save(requestorId, calendarEventsDTO);

		// Validate the results
		assertNotNull(savedEvent);
		assertEquals("Test Event", savedEvent.getCalendarEventTitleEng());
		assertEquals("Test Location", savedEvent.getCalendarEventLocation());
		assertEquals(startTime, savedEvent.getCalendarEventStartDateTime());
		assertEquals(endTime, savedEvent.getCalendarEventEndDateTime());

		// Verify the method was called
		verify(iCvCalendarEventsRepository, times(1)).save(any(CvCalendarEvents.class));
	}

	@Test
	void testSave2() throws ParseException {
		// Create mock requestor and requestorProfile
		Long requestorId = 1L;
		CvRequestors mockRequestor = new CvRequestors();
		mockRequestor.setRequestorId(requestorId);

		Long requestorProfileId = 1L;
		CvRequestorProfiles mockProfile = new CvRequestorProfiles();
		mockProfile.setRequestorProfileId(requestorProfileId);
		mockProfile.setFirstName("John");
		mockProfile.setLastName("Doe");

		// Set test times
		ZonedDateTime startTime = ZonedDateTime.parse("2025-02-12T09:00:00+00:00");
		ZonedDateTime endTime = ZonedDateTime.parse("2025-02-12T10:00:00+00:00");

		// Create mock CalendarEventsDTO
		CalendarEventsDTO calendarEventsDTO = CalendarEventsDTO.builder().eventTitleEng("Test Event")
				.eventTitleFrc("Test Event").eventLocation("Test Location").eventOrganizer("Test Organizer")
				.startTime(startTime).endTime(endTime).eventDescription("Test Description").status(1).build();

		// Mock the repository to return the requestor and requestor profile
		when(iCvRequestorsRepository.findById(requestorId)).thenReturn(Optional.of(mockRequestor));
		when(iCvRequestorProfilesRepository.findById(requestorProfileId)).thenReturn(Optional.of(mockProfile));
		when(iCvCalendarEventsRepository.save(any(CvCalendarEvents.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		// Call the service method
		CvCalendarEvents savedEvent = cvCalendarEventsService.save(requestorId, requestorProfileId, calendarEventsDTO);

		// Validate the results
		assertNotNull(savedEvent);
		assertEquals("Test Event", savedEvent.getCalendarEventTitleEng());
		assertEquals("Test Location", savedEvent.getCalendarEventLocation());
		assertEquals(startTime, savedEvent.getCalendarEventStartDateTime());
		assertEquals(endTime, savedEvent.getCalendarEventEndDateTime());

		// Verify the method was called
		verify(iCvCalendarEventsRepository, times(1)).save(any(CvCalendarEvents.class));
	}
}
