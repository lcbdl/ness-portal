package ca.gc.hc.sdp.api.repository;

import static org.junit.Assert.assertEquals;

import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.util.List;

import org.junit.jupiter.api.MethodOrderer.OrderAnnotation;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.TestMethodOrder;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;

@DataJpaTest
@TestMethodOrder(OrderAnnotation.class)
public class ICvCalendarEventsRepositoryTest {

	@Autowired
	ICvCalendarEventsRepository repository;

	private CvCalendarEvents createNewCalendarEvent() {
		CvCalendarEvents event = new CvCalendarEvents();
		event.setCalendarEventDescription("Description");
		event.setCalendarEventLocation("Location");
		event.setCalendarEventOrganizer("Organizer");
		event.setCalendarEventStatus(1);
		event.setCalendarEventTitleEng("Title EN");
		event.setCalendarEventTitleFrc("Title FR");
		event.setCalendarEventStartDateTime(ZonedDateTime.of(2024, 9, 10, 12, 30, 0, 0, ZoneId.systemDefault()));
		event.setCalendarEventEndDateTime(ZonedDateTime.of(2024, 9, 12, 12, 30, 0, 0, ZoneId.systemDefault()));
		CvCalendarEvents saved = repository.save(event);
		return saved;
	}

	@Test
	@Order(0)
	void testSaveCalendarEvent() {
		CvCalendarEvents saved = this.createNewCalendarEvent();
		assertEquals(Long.valueOf(1l), saved.getCalendarEventId());
	}

	@Test
	@Order(1)
	void testFindAllByStatus() {
		CvCalendarEvents saved = this.createNewCalendarEvent();
		assertEquals(Long.valueOf(2l), saved.getCalendarEventId());
		List<CvCalendarEvents> result = repository.findAllByStatus(new int[]{1});
		assertEquals(1, result.size());
	}

	@Test
	@Order(3)
	void testDeleteById() {
		CvCalendarEvents saved = this.createNewCalendarEvent();
		repository.deleteById(saved.getCalendarEventId());
		List<CvCalendarEvents> result = repository.findAll();
		assertEquals(0, result.size());
	}
}
