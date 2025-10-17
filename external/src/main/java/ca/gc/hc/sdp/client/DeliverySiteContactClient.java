package ca.gc.hc.sdp.client;

import java.util.List;

import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;
import ca.gc.hc.sdp.config.FeignErrorDecoderConfig;
import ca.gc.hc.sdp.config.FeignRetryConfig;

@FeignClient(name = "deliverySiteContactClient", url = "${operation.baseUrl}", configuration = {
		FeignErrorDecoderConfig.class, FeignRetryConfig.class})
public interface DeliverySiteContactClient {

	@GetMapping(value = "/delivery-site-contacts", produces = "application/json")
	List<DeliverySiteContactDTO> getAllDeliverySiteContacts();

	@GetMapping(value = "/delivery-site-contacts/{id}", produces = "application/json")
	DeliverySiteContactDTO getDeliverySiteContactById(@PathVariable("id") Long id);

	@PostMapping(value = "/delivery-site-contacts", consumes = "application/json", produces = "application/json")
	DeliverySiteContactDTO saveDeliverySiteContact(@RequestBody DeliverySiteContactDTO contact);

	@DeleteMapping(value = "/delivery-site-contacts/{id}")
	void deleteDeliverySiteContact(@PathVariable("id") Long id);
}
