package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.time.LocalDateTime;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.EnumType;
import javax.persistence.Enumerated;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import ca.gc.hc.sdp.common.dtos.AuditLogType;
import lombok.Data;

@Data
@Entity
@Table(name = "CV_AUD_LOG")
public class AuditLog implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "hibernate_seq")
	@SequenceGenerator(allocationSize = 1, name = "hibernate_seq", sequenceName = "hibernate_seq")
	@Column(name = "LOG_ID", nullable = false, precision = 0)
	private Long logId;

	@Column(name = "TRACE_ID")
	private String traceId;

	@Column(name = "USER_ID")
	private Long userId;

	@Column(name = "LOG_TIME")
	private LocalDateTime logTime;

	@Column(name = "LOG", columnDefinition = "clob")
	@Lob
	private String log;

	@Column(name = "type")
	@Enumerated(EnumType.STRING)
	private AuditLogType type;
}
