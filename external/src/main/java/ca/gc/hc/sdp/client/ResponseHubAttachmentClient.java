package ca.gc.hc.sdp.client;

import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.Optional;

@FeignClient(name = "responseHubClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface ResponseHubAttachmentClient {

	@GetMapping(value = "/responseHub/attachments")
	PageResultDTO getResponseHubAttachments(@RequestParam("pageNo") Optional<String> pageNo,
			@RequestParam("pageSize") Optional<String> pageSize, @RequestParam("sortBy") Optional<String> sortBy,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);
	/*
	 * @GetMapping(value = Constants.DASHBOARD_RESPONSE_HUB_URL_MAPPING +
	 * "/requestor/attachments") String getAttachments(Locale locale, Model model);
	 */
	/*
	 * @PostMapping(value=
	 * "/responseHub/uploadFiles/{requestorId}/{requestorProfileId}/{eventId}",
	 * consumes = MediaType.MULTIPART_FORM_DATA_VALUE) Integer
	 * uploadFile(@PathVariable(required = true) String
	 * requestorId, @PathVariable(required = true) String requestorProfileId,
	 * 
	 * @PathVariable(required = true) String eventId,
	 * 
	 * @RequestPart("files") MultipartFile[] files);
	 */
	@DeleteMapping("/responseHub/attachment/{attachmentId}")
	void deleteResponseHubAttachment(@PathVariable("attachmentId") String attachmentId);

	@GetMapping("/responseHub/attachment/{attachmentId}")
	ResponseHubAttachmentsDTO getResponseHubAttachment(
			@RequestHeader(value = "accept-language", required = false) String language,
			@PathVariable("attachmentId") final String attachmentId);

	@GetMapping("/responseHub/events/files")
	List<ResponseHubAttachmentsDTO> getAttachments();

	@DeleteMapping("/responseHub/eventFolder/{folderId}")
	Boolean deleteEventFolder(@PathVariable("folderId") String folderId);

	@GetMapping(value = "/responseHub/eventFolderInfo")
	DocMgrFilesDTO getEventFolder(@RequestParam("folderId") String folderId);
}
