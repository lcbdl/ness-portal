package ca.gc.hc.sdp.client;

import java.util.Map;
import java.util.Optional;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

@FeignClient(name = "productShipmentClient", url = "${operation.baseUrl}", configuration = {
		FeignErrorDecoderConfig.class, FeignRetryConfig.class})
public interface ProductShipmentClient {
	@GetMapping(value = "/productsShipped/distinctFields")
	ProductShipmentFieldsDTO getDistinctProductFieldsForProductsShipped(@RequestParam("requestorId") String requestorId,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);
	@GetMapping(value = "/productsShipped")
	PageResultDTO getProductsShipped(@RequestParam("requestorId") String requestorId,
			@RequestParam("pageNo") Optional<String> pageNo, @RequestParam("pageSize") Optional<String> pageSize,
			@RequestParam("sortBy") Optional<String> sortBy, @RequestParam("startDate") Optional<String> startDate,
			@RequestParam("endDate") Optional<String> endDate,
			@RequestParam(value = "findAll", required = false) Boolean findAll,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/totalShipped", consumes = MediaType.APPLICATION_JSON_VALUE)
	PageResultDTO getTotalShipped(@RequestParam("requestorId") String requestorId,
			@RequestParam("pageNo") Optional<String> pageNo, @RequestParam("pageSize") Optional<String> pageSize,
			@RequestParam("sortBy") Optional<String> sortBy, @RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/totalShipped/distinctFields")
	TotalShippedFieldsDTO getDistinctProductTypesForTotalShipped(@RequestParam("requestorId") String requestorId,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/stopShipRequests/distinctFields")
	StopShipmentsFieldsDTO getDistinctProductFieldsForStopShippedRequests(
			@RequestParam("requestorId") String requestorId, @RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/stopShipRequests")
	PageResultDTO getStopShippedRequests(@RequestParam("requestorId") String requestorId,
			@RequestParam("pageNo") Optional<String> pageNo, @RequestParam("pageSize") Optional<String> pageSize,
			@RequestParam("sortBy") Optional<String> sortBy, @RequestParam("startDate") Optional<String> startDate,
			@RequestParam("endDate") Optional<String> endDate,
			@RequestParam(value = "findAll", required = false) Boolean findAll,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/futureExpectedShipments/distinctFields")
	FutureExpectedShippmentFieldsDTO getDistinctProductFieldsForFutureExpectedShipped(
			@RequestParam("requestorId") String requestorId, @RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);

	@GetMapping(value = "/futureExpectedShipments")
	PageResultDTO getFutureExpectedShipped(@RequestParam("requestorId") String requestorId,
			@RequestParam("pageNo") Optional<String> pageNo, @RequestParam("pageSize") Optional<String> pageSize,
			@RequestParam("sortBy") Optional<String> sortBy, @RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language);
}
