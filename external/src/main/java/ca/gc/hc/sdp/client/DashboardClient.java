package ca.gc.hc.sdp.client;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "dashboardClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface DashboardClient {
	@GetMapping(value = "/dashboardKpis")
	DashboardKpisDTO getDashboardKpis(@RequestParam("requestorId") String requestorId,
			@RequestHeader(value = "accept-language", required = false) String language);

	@PostMapping(value = "/portalactivities", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	Boolean savePortalActivity(@RequestBody final PortalActivitiesDTO portalActivitiesDTO,
			@RequestHeader(value = "accept-language", required = false) final String language);
}
