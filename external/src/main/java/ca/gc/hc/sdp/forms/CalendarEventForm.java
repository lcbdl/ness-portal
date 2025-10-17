package ca.gc.hc.sdp.forms;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import ca.gc.hc.sdp.validator.XssConstraint;
import lombok.Getter;
import lombok.Setter;

@Getter
@Setter
public class CalendarEventForm {

	private Long eventId;

	@NotNull(message = "error.msg.eventTitle.NotNull")
	@NotBlank(message = "error.msg.eventTitle.NotBlank")
	@Size(min = 1, max = 200, message = "error.msg.eventTitle.Size")
	@XssConstraint(message = "error.msg.xss")
	private String eventTitleEng;

	@NotNull(message = "error.msg.eventTitle.NotNull")
	@NotBlank(message = "error.msg.eventTitle.NotBlank")
	@Size(min = 1, max = 200, message = "error.msg.eventTitle.Size")
	@XssConstraint(message = "error.msg.xss")
	private String eventTitleFrc;

	@NotBlank(message = "error.msg.eventLocation.NotBlank")
	@XssConstraint(message = "error.msg.xss")
	private String eventLocation;

	@NotBlank(message = "error.msg.eventOrganizer.NotBlank")
	@XssConstraint(message = "error.msg.xss")
	private String eventOrganizer;

	@NotBlank(message = "error.msg.eventTopic.NotBlank")
	@XssConstraint(message = "error.msg.xss")
	private String eventTopic;

	@NotBlank(message = "error.msg.eventStartDate.NotBlank")
	private String eventStartDate;

	@NotBlank(message = "error.msg.eventStartTime.NotBlank")
	private String eventStartTime;

	@NotBlank(message = "error.msg.eventEndDate.NotBlank")
	private String eventEndDate;

	@NotBlank(message = "error.msg.eventEndTime.NotBlank")
	private String eventEndTime;

	@NotNull(message = "error.msg.eventStatus.NotNull")
	private Integer eventStatus = 1;

}
