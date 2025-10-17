package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvCalendarEvents;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvCalendarEventsRepository extends JpaRepository<CvCalendarEvents, Long> {

	@Query("SELECT ces FROM CvCalendarEvents ces WHERE ces.calendarEventStatus in (?1) order by ces.calendarEventStartDateTime, ces.calendarEventEndDateTime")
	public List<CvCalendarEvents> findAllByStatus(int[] status);

}
