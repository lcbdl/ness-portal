package ca.gc.hc.sdp.client;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ca.gc.hc.sdp.common.dtos.AuditLogDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

@FeignClient(name = "auditLogClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface AuditLogClient {
	@PostMapping(value = "/auditLog", consumes = MediaType.APPLICATION_JSON_VALUE)
	AuditLogDTO saveAuditLog(@RequestBody AuditLogDTO auditLogDTO);
}
