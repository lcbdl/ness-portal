package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_STOPSHIP_REQUEST_STATUSES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Audited
@AuditTable(value = "CV_STOPSHIP_REQUEST_STATUSES_AUD")
public class CvStopshipRequestStatuses implements Serializable {

	private static final long serialVersionUID = 5068695294422391110L;
	@Id
	// cv_stopship_request_statuses_s invisible sequence
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "REQUEST_STATUS_ID", nullable = false, precision = 0)
	private long requestStatusId;

	@Column(name = "REQUEST_STATUS_ENG", nullable = false, length = 250)
	private String requestStatusEng;

	@Column(name = "REQUEST_STATUS_FRC", nullable = true, length = 250)
	private String requestStatusFrc;

	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 2000)
	private String descriptionEng;

	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 2000)
	private String descriptionFrc;

	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	@NotAudited
	private Date lastUpdateDate;

}
