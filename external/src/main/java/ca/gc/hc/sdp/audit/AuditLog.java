package ca.gc.hc.sdp.audit;

import java.time.LocalDateTime;

import org.springframework.context.ApplicationEvent;

import ca.gc.hc.sdp.common.dtos.AuditLogType;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.ToString;

@Data
@EqualsAndHashCode(callSuper = false)
@ToString(callSuper = false)
public class AuditLog extends ApplicationEvent {
	private String traceId;
	private String userId;
	private String username;
	private LocalDateTime whenOccurred;
	private String log;
	private AuditLogType type;

	public AuditLog(Object source, String traceId, String userId, String username, LocalDateTime whenOccurred,
			String log, AuditLogType type) {
		super(source);
		this.traceId = traceId;
		this.userId = userId;
		this.username = username;
		this.whenOccurred = whenOccurred;
		this.log = log;
		this.type = type;
	}

	public static class AuditLogBuilder {
		private Object source;
		private String traceId;
		private String userId;
		private String username;
		private LocalDateTime whenOccurred;
		private String log;
		private AuditLogType type;

		public AuditLogBuilder(Object source) {
			this.whenOccurred = LocalDateTime.now();
			this.source = source;
		}

		public AuditLogBuilder traceId(String traceId) {
			this.traceId = traceId;
			return this;
		}

		public AuditLogBuilder userIdAndUsername(String userId, String username) {
			this.userId = userId;
			this.username = username;
			return this;
		}

		public AuditLogBuilder log(String log) {
			this.log = log;
			return this;
		}

		public AuditLogBuilder type(AuditLogType type) {
			this.type = type;
			return this;
		}

		public AuditLog build() {
			return new AuditLog(log, traceId, userId, username, whenOccurred, log, type);
		}
	}
}
