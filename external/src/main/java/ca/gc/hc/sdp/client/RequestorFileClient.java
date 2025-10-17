package ca.gc.hc.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;

import ca.gc.hc.sdp.common.dtos.RequestorFileDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "requestorFileClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface RequestorFileClient {

	@GetMapping("/newresponsehub/downloadFile/{requestorFileId}")
	RequestorFileDTO downloadRequestorFile(@RequestHeader(value = "accept-language", required = false) String language,
			@PathVariable("requestorFileId") final String requestorFileId);

}
