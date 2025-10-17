package ca.gc.hc.sdp.common.dtos;

import java.time.ZonedDateTime;

import com.fasterxml.jackson.annotation.JsonFormat;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.fasterxml.jackson.datatype.jsr310.ser.ZonedDateTimeSerializer;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class CalendarEventsDTO {

	private Long eventId;
	private String eventTitleEng;
	private String eventTitleFrc;
	private String eventLocation;
	private String eventOrganizer;
	private String requestorId;

	private String firstName;
	private String lastName;

	@JsonSerialize(using = ZonedDateTimeSerializer.class)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssZ")
	private ZonedDateTime startTime;

	@JsonSerialize(using = ZonedDateTimeSerializer.class)
	@JsonFormat(pattern = "yyyy-MM-dd'T'HH:mm:ssZ")
	private ZonedDateTime endTime;

	private String eventDescription;
	private Integer status;
	private String locale;

}
