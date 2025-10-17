package ca.gc.hc.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;
import ca.gc.hc.sdp.config.FeignEncoderConfig;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "deliverySiteClient", url = "${operation.baseUrl}", configuration = {FeignEncoderConfig.class,
		FeignErrorDecoderConfig.class, FeignRetryConfig.class})
public interface DeliverySiteClient {

	@GetMapping(value = "/delivery-sites", produces = "application/json")
	List<DeliverySiteDTO> getAllDeliverySites(@RequestParam("requestorId") String requestorId);

	@GetMapping(value = "/delivery-sites/{id}", produces = "application/json")
	DeliverySiteDTO getDeliverySiteById(@PathVariable("id") Long id);

	@PostMapping(value = "/delivery-sites", consumes = "application/json", produces = "application/json")
	DeliverySiteDTO saveDeliverySite(@RequestBody DeliverySiteRequestDTO site);

	@PutMapping(value = "/delivery-sites/{id}", consumes = "application/json", produces = "application/json")
	DeliverySiteDTO updateDeliverySite(@PathVariable("id") Long id, @RequestBody DeliverySiteRequestDTO site);

	@PostMapping(value = "/delivery-sites/duplicate", consumes = "application/json", produces = "application/json")
	List<DeliverySiteDTO> findDuplicateDeliverySites(@RequestBody DeliverySiteRequestDTO site);

	@DeleteMapping(value = "/delivery-sites/{id}")
	void deleteDeliverySite(@PathVariable("id") Long id);

	@GetMapping(value = "/delivery-sites/city-names", produces = "application/json")
	List<String> findCityNames(@RequestParam("requestorId") String requestorId, @RequestParam("query") String query,
			@RequestParam("top") Integer top);

	@GetMapping(value = "/delivery-sites/status", produces = "application/json")
	List<String> findAllStatusByRequestorId(@RequestParam("requestorId") String requestorId);

	@GetMapping(value = "/delivery-sites/names", produces = "application/json")
	List<String> findDeliverySiteNames(@RequestParam("requestorId") String requestorId,
			@RequestParam("query") String query, @RequestParam("top") Integer top);

	@PostMapping(value = "/delivery-sites/{id}/attachments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<List<DeliverySiteAttachmentDTO>> uploadAttachments(@PathVariable("id") Long deliverySiteId,
			@RequestPart("multipleFiles") MultipartFile[] files);

	@GetMapping(value = "/delivery-sites/{deliverySiteId}/attachments/{attachmentId}")
	DeliverySiteAttachmentDTO findDeliverySiteAttachment(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") Long attachmentId);

	@DeleteMapping(value = "/delivery-sites/{deliverySiteId}/attachments/{attachmentId}", produces = "application/json")
	void deleteDeliverySiteAttachment(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") Long attachmentId);
}
