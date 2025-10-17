package ca.gc.hc.sdp.common.dtos;

import java.time.LocalDateTime;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class AuditLogDTO {
	private Long logId;
	private String traceId;
	private Long userId;
	private LocalDateTime logTime;
	private String log;
	private AuditLogType type;
}
