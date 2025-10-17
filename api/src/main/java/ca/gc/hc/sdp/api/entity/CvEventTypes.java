package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_EVENT_TYPES")
public class CvEventTypes implements Serializable {

	// private static final long serialVersionUID;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_EVENT_TYPES_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_EVENT_TYPES_S", sequenceName = "cv_event_types_seq")
	@Column(name = "EVENT_TYPE_ID", nullable = false, precision = 0)
	private Long eventTypeId;

	@Basic
	@Column(name = "EVENT_TYPE_NAME_ENG", nullable = true, length = 100)
	private String eventTypeNameEng;

	@Basic
	@Column(name = "EVENT_TYPE_NAME_FRC", nullable = true, length = 100)
	private String eventTypeNameFrc;

	@Lob
	@Column(name = "EVENT_ICON", nullable = true)
	private byte[] eventIcon;

	@Basic
	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	private Date lastUpdateDate;

	@Basic
	@Column(name = "CREATION_DATE", nullable = true)
	private Date creationDate;

	public CvEventTypes(Long eventTypeId) {
		super();
		this.eventTypeId = eventTypeId;
	}

	public CvEventTypes(Long eventTypeId, String eventTypeNameEng, String eventTypeNameFrc, Date lastUpdateDate,
			Date creationDate) {
		super();
		this.eventTypeId = eventTypeId;
		this.eventTypeNameEng = eventTypeNameEng;
		this.eventTypeNameFrc = eventTypeNameFrc;
		this.lastUpdateDate = lastUpdateDate;
		this.creationDate = creationDate;
	}

	public CvEventTypes() {
		super();
	}

}
