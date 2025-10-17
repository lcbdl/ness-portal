package ca.gc.hc.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ca.gc.hc.sdp.common.dtos.CalendarEventsDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "calendarEventClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface CalendarEventClient {
	// TODO: the url is not restful url standard
	@PostMapping(value = "requestors/{id}/profile/{pid}/calendarEvents/save", consumes = MediaType.APPLICATION_JSON_VALUE)
	CalendarEventsDTO saveCalendarEvent(@RequestBody CalendarEventsDTO calendarEventsDTO, @PathVariable("id") String id,
			@PathVariable("pid") String pid);

	@GetMapping(value = "/calendarEvents/status/{status}", consumes = MediaType.APPLICATION_JSON_VALUE)
	List<CalendarEventsDTO> getCalendarEventsByStatus(@PathVariable("status") String status);

	@DeleteMapping(value = "/calendarEvents/{eventId}")
	void deleteCalendarEvent(@PathVariable("eventId") String eventId);
}
