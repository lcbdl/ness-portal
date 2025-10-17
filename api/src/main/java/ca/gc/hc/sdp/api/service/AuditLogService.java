package ca.gc.hc.sdp.api.service;

import java.text.ParseException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ca.gc.hc.sdp.api.entity.AuditLog;
import ca.gc.hc.sdp.api.repository.IAuditLogRepository;
import ca.gc.hc.sdp.common.dtos.AuditLogDTO;

@Service
public class AuditLogService extends BaseService implements IAuditLogService {

	@Autowired
	IAuditLogRepository auditLogRepository;

	@Override
	@Transactional
	public AuditLog save(AuditLogDTO auditLogDTO) throws ParseException {
		AuditLog auditLog = new AuditLog();
		auditLog.setTraceId(auditLogDTO.getTraceId());
		auditLog.setUserId(auditLogDTO.getUserId());
		auditLog.setLogTime(auditLogDTO.getLogTime());
		auditLog.setLog(auditLogDTO.getLog());
		auditLog.setType(auditLogDTO.getType());
		auditLog = auditLogRepository.save(auditLog);
		return auditLog;
	}

}
