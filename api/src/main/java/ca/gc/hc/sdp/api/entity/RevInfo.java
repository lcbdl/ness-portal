package ca.gc.hc.sdp.api.entity;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.envers.RevisionEntity;
import org.hibernate.envers.RevisionNumber;
import org.hibernate.envers.RevisionTimestamp;

import ca.gc.hc.sdp.api.audit.UserRevisionListener;
import lombok.Data;

@Data
@Entity
@RevisionEntity(UserRevisionListener.class)
@Table(name = "CV_AUD_REVINFO")
public class RevInfo {
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hibernate_seq")
	@RevisionNumber
	@SequenceGenerator(allocationSize = 1, name = "hibernate_seq", sequenceName = "hibernate_seq")
	@Column(name = "REV", nullable = false, precision = 0)
	private Long revisionId;

	@RevisionTimestamp
	@Column(name = "REVTSTMP")
	private Date timestamp;

	@Column(name = "TRACE_ID")
	private String traceId;

}
