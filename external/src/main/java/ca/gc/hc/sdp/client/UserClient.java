package ca.gc.hc.sdp.client;

import ca.gc.hc.sdp.common.dtos.PortalUserDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

@FeignClient(name = "userClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface UserClient {
	@GetMapping(value = "/users")
	PortalUserDTO getRequestor(@RequestParam("sgAccountId") final String sgAccountId,
			@RequestHeader(value = "accept-language", required = false) final String language);

}
