package ca.gc.hc.sdp.client;

import java.util.List;
import java.util.Locale;
import java.util.Map;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

@FeignClient(name = "requestorClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface RequestorClient {
	@GetMapping(value = "/requestors")
	List<RequestorsDTO> getRequestors(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/requestorProfiles")
	List<RequestorProfilesDTO> getRequestorProfiles(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping("/requestors/attachments/{attachmentId}")
	RequestAttachmentsDTO getAttachment(Locale locale, @PathVariable("attachmentId") final String attachmentId);

	@DeleteMapping("/requestors/attachments/{attachmentId}")
	void deleteAttachment(@PathVariable("attachmentId") String attachmentId);

	@GetMapping("/requestor/{id}/attachments")
	List<RequestAttachmentsDTO> getAttachmentsForRequestor(@PathVariable("id") String id);

	@GetMapping("/requestor/events/files")
	List<RequestAttachmentsDTO> getAttachments();

	@GetMapping(value = "/stopShipmentRequests", params = {"userProfileId", "statusId"})
	List<StopShipmentRequestDTO> getAllDraftStopShipmentRequests(@RequestParam("statusId") final String statusId,
			@RequestParam("userProfileId") final String userProfileId,
			@RequestHeader(value = "accept-language", required = false) final String language);

	@PostMapping(value = "/stopShipmentRequests", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	List<StopShipmentRequestDTO> createStopShipmentRequests(@RequestBody RequestHeaderDTO requestHeaderDTO,
			@RequestHeader(value = "accept-language", required = false) final String language);
}
