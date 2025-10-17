package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;

@Data
@Entity
@Table(name = "CV_PORTAL_ANNOUNCEMENTS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CVPortalAnnouncements implements Serializable {

	private static final long serialVersionUID = 3543731645682855336L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ANNOUNCEMENT_ID", nullable = false, precision = 0)
	private Long announcementId;

	@Basic
	@Column(name = "ARCHIVED_FLAG", nullable = true, length = 1)
	private String archivedFlag;

	@Column(name = "ANNOUNCEMENT_DATE")
	private Date announcementDate;

	@Basic
	@Column(name = "TITLE_ENG", nullable = true, length = 1000)
	private String titleEng;

	@Basic
	@Column(name = "TITLE_FRC", nullable = true, length = 1000)
	private String titleFrc;

	@Basic
	@Column(name = "ANNOUNCEMENT_TEXT_ENG", nullable = true, length = 4000)
	private String announcementTextEng;

	@Basic
	@Column(name = "ANNOUNCEMENT_TEXT_FRC", nullable = true, length = 4000)
	private String announcementTextFrc;

	@Basic
	@Column(name = "REQUESTOR_NAME_ENG", nullable = true, length = 250)
	private String requestorEng;

	@Basic
	@Column(name = "REQUESTOR_NAME_FRC", nullable = true, length = 250)
	private String requestorFrc;

	@Basic
	@Column(name = "REQUESTOR_ID", nullable = true, precision = 0)
	private Long requestorId;

}
