package ca.gc.hc.sdp.client;

import java.util.List;
import java.util.Map;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.common.dtos.MasterListDTO;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "rfaClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface RfaClient {
	@GetMapping(value = "/rfa/masterlists")
	List<MasterListDTO> getMasterLists(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@PostMapping(value = "/rfa/requestor/{id}/save", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	ResponseEntity<RFAResponseDTO> saveRFAByRequestor(@PathVariable("id") String id,
			@RequestBody RFASubmissionDTO rFASubmissionDTO,
			@RequestHeader(value = "accept-language", required = false) final String language);

	@GetMapping(value = "/rfa/producttypes", produces = MediaType.APPLICATION_JSON_VALUE)
	String getProductTypes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/productcategories")
	List<Map<Long, String>> getProductCategories(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/productsizes")
	List<Map<Long, String>> getProductSizes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/productqualities")
	List<Map<Long, String>> getProductQualities(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/manufacturers")
	List<Map<Long, String>> getManufacturers(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/productattributes")
	List<Map<Long, String>> getProductAttributes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/rfa/productmodels")
	List<Map<Long, String>> getProductmodels(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@PostMapping(value = "/rfa/save", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.APPLICATION_JSON_VALUE)
	RFAResponseDTO saveRFA(@RequestBody RFASubmissionDTO rFASubmissionDTO,
			@RequestHeader(value = "accept-language", required = false) final String language);

}
