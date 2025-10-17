package ca.gc.hc.sdp.client;

import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.Map;
import java.util.Optional;

@FeignClient(name = "currentAllocationClient", url = "${operation.baseUrl}", configuration = {
		FeignErrorDecoderConfig.class, FeignRetryConfig.class})
public interface CurrentAllocationClient {
	@GetMapping(value = "/currentAllocations/distinctFields")
	CurrentAllocationsFieldsDTO getDistinctProductFieldsForCurrentAllocations(
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/currentAllocations")
	PageResultDTO getCurrentAllocations(@RequestParam("pageNo") Optional<String> pageNo,
			@RequestParam("pageSize") Optional<String> pageSize, @RequestParam("sortBy") Optional<String> sortBy,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/attachments/{id}")
	MasterListAttachmentsDTO getAttachment(@PathVariable("id") String id,
			@RequestHeader(value = "accept-language", required = false) String language);
}
