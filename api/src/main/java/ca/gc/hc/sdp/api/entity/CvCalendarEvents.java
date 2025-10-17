package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.time.ZonedDateTime;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_CALENDAR_EVENTS")
@Audited
@AuditTable(value = "CV_CALENDAR_EVENTS_AUD")
public class CvCalendarEvents implements Serializable {

	private static final long serialVersionUID = 4636533473831026466L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_CALENDAR_EVENTS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_CALENDAR_EVENTS_S", sequenceName = "CV_CALENDAR_EVENTS_SEQ")
	@Column(name = "CALENDAR_EVENT_ID", nullable = false, precision = 0)
	private Long calendarEventId;

	@Basic
	@Column(name = "CALENDAR_EVENT_TITLE_ENG", nullable = false, length = 200)
	private String calendarEventTitleEng;

	@Basic
	@Column(name = "CALENDAR_EVENT_TITLE_FRC", nullable = true, length = 500)
	private String calendarEventTitleFrc;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestors cvRequestors;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_PROFILE_ID", referencedColumnName = "REQUESTOR_PROFILE_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestorProfiles cvRequestorProfiles;

	@Basic
	@Column(name = "CALENDAR_EVENT_LOCATION", nullable = true, length = 400)
	private String calendarEventLocation;

	@Basic
	@Column(name = "CALENDAR_EVENT_ORGANIZER", nullable = true, length = 200)
	private String calendarEventOrganizer;

	@Basic
	@Column(name = "CALENDAR_EVENT_START_DATETIME", columnDefinition = "TIMESTAMP", nullable = true, length = 50)
	private ZonedDateTime calendarEventStartDateTime;

	@Basic
	@Column(name = "CALENDAR_EVENT_END_DATETIME", columnDefinition = "TIMESTAMP", nullable = true, length = 50)
	private ZonedDateTime calendarEventEndDateTime;

	@Basic
	@Column(name = "CALENDAR_EVENT_DESCRIPTION", nullable = true, length = 2000)
	private String calendarEventDescription;

	@Basic
	@Column(name = "CALENDAR_EVENT_STATUS", nullable = false)
	private Integer calendarEventStatus;

	@Basic
	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	@NotAudited
	private Date lastUpdateDate;

	@Basic
	@Column(name = "LOCALE", nullable = true)
	private String locale;

}
