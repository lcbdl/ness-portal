package ca.gc.hc.sdp.client;

import ca.gc.hc.sdp.common.dtos.DataRoot;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.ProductGroupDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;

import ca.gc.hc.sdp.config.FeignRetryConfig;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;

import java.util.List;

@FeignClient(name = "productClient", url = "${operation.baseUrl}", configuration = {FeignErrorDecoderConfig.class,
		FeignRetryConfig.class})
public interface ProductClient {
	@GetMapping(value = "/ppeProducts")
	DataRoot<ProductDTO> getProducts(@RequestHeader(value = "accept-language", required = false) final String language);

	@GetMapping(value = "/ppeProductGroups")
	List<ProductGroupDTO> getProductGroups(
			@RequestHeader(value = "accept-language", required = false) final String language);

}
