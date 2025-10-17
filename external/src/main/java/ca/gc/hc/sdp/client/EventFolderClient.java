package ca.gc.hc.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "eventFolderClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface EventFolderClient {

	@GetMapping(value = "/eventFolder/status/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	List<DocMgrFoldersDTO> getEventsByStatus(@PathVariable("id") String id,
			@RequestHeader(value = "accept-language", required = false) final String language);

	@GetMapping(value = "/eventFolder/summaryFields", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	List<DocMgrFilesDTO> getSummaryFields(@RequestParam("language") final String language);

	@GetMapping(value = "/eventFolder/summaryField/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	List<DocMgrFilesDTO> getSummaryField(
			@RequestHeader(value = "accept-language", required = false) final String language,
			@PathVariable("id") final String id);

	@PutMapping(value = "/eventFolder/{id}/status/{sid}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	void updateEventsStatus(@PathVariable("id") String id, @PathVariable("sid") String sid,
			@RequestHeader(value = "accept-language", required = false) final String language);

	@PostMapping(value = "/eventFolder/requestors/{id}/profile/{pid}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	DocMgrFoldersDTO addEventByRequestor(@PathVariable("id") String id, @PathVariable("pid") String pid,
			@RequestBody DocMgrFoldersDTO docMgrFoldersDTO,
			@RequestHeader(value = "accept-language", required = false) final String language);

	@GetMapping(value = "/eventTypes")
	List<EventTypesDTO> getEventTypes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/fileFolders", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	FileFolderRootDTO getFileFolders(@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/fileFolder/{id}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	FileFolderDetails getFileFolder(@PathVariable(name = "id") String folderId,
			@RequestHeader(value = "accept-language", required = false) String language);
}
