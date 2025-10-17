package ca.gc.hc.sdp.api.service;

import java.text.ParseException;

import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.AuditLog;
import ca.gc.hc.sdp.common.dtos.AuditLogDTO;

@Service
public interface IAuditLogService {
	AuditLog save(AuditLogDTO auditLogDTO) throws ParseException;
}
