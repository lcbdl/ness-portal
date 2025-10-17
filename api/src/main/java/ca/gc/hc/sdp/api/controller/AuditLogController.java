package ca.gc.hc.sdp.api.controller;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.AuditLog;
import ca.gc.hc.sdp.api.service.IAuditLogService;
import ca.gc.hc.sdp.common.dtos.AuditLogDTO;

@RestController
public class AuditLogController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(AuditLogController.class);

	@Autowired
	private IAuditLogService auditLogService;

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/auditLog", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> saveAuditLog(@RequestBody AuditLogDTO auditLogDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		logger.debug("Calling saveAuditLog API");
		try {
			AuditLog auditLog = auditLogService.save(auditLogDTO);
			auditLogDTO.setLogId(auditLog.getLogId());
			return new ResponseEntity<>(auditLogDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
