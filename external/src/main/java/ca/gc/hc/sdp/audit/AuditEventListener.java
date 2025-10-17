package ca.gc.hc.sdp.audit;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.ApplicationListener;
import org.springframework.context.annotation.Lazy;
import org.springframework.stereotype.Component;

import ca.gc.hc.sdp.common.dtos.AuditLogDTO;
import ca.gc.hc.sdp.services.AuditService;

@Component
public class AuditEventListener implements ApplicationListener<AuditLog> {
	private Logger logger = LoggerFactory.getLogger(AuditEventListener.class);
	private AuditService auditService;

	public AuditEventListener(@Lazy AuditService auditService) {
		this.auditService = auditService;
	}

	@Override
	public void onApplicationEvent(AuditLog event) {
		logger.debug("Audit Event:" + event);
		try {
			AuditLogDTO auditLogDTO = AuditLogDTO.builder().traceId(event.getTraceId())
					.userId(Long.parseLong(event.getUserId())).logTime(event.getWhenOccurred()).log(event.getLog())
					.type(event.getType()).build();

			auditService.saveAuditLog(auditLogDTO);
		} catch (Exception e) {
			logger.warn("Audit Event: Got an exception", e);
		}
	}

}
