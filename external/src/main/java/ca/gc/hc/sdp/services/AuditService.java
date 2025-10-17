package ca.gc.hc.sdp.services;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.AuditLogClient;
import ca.gc.hc.sdp.common.dtos.AuditLogDTO;

@Service
public class AuditService {
	private final Logger logger = LoggerFactory.getLogger(AuditService.class);

	@Autowired
	private AuditLogClient auditLogClient;

	public AuditLogDTO saveAuditLog(AuditLogDTO auditLogDTO) throws IllegalStateException {
		logger.debug("::saveAuditLog:");
		AuditLogDTO savedAuditLogDTO = auditLogClient.saveAuditLog(auditLogDTO);
		return savedAuditLogDTO;
	}
}
