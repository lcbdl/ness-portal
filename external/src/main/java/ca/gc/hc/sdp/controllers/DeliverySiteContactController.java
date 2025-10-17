package ca.gc.hc.sdp.controllers;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.client.DeliverySiteContactClient;
import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@RestController
@RequestMapping(value = "/api/delivery-site-contacts", produces = "application/json")
public class DeliverySiteContactController {

	@Autowired
	private DeliverySiteContactClient deliverySiteContactClient;

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@GetMapping
	public ResponseEntity<List<DeliverySiteContactDTO>> getAllDeliverySiteContacts() {
		List<DeliverySiteContactDTO> contacts = deliverySiteContactClient.getAllDeliverySiteContacts();
		return ResponseEntity.ok(contacts);
	}

	@GetMapping("/{id}")
	public ResponseEntity<DeliverySiteContactDTO> getDeliverySiteContactById(@PathVariable("id") Long id) {
		DeliverySiteContactDTO contact = deliverySiteContactClient.getDeliverySiteContactById(id);
		return ResponseEntity.ok(contact);
	}

	@PostMapping
	public ResponseEntity<DeliverySiteContactDTO> saveDeliverySiteContact(@RequestBody DeliverySiteContactDTO contact) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		String username = userDetails.getUsername();

		if (contact.getDeliverySiteContactId() == null) {
			contact.setCreatedBy(username);
		}

		contact.setLastUpdatedBy(username);

		DeliverySiteContactDTO savedContact = deliverySiteContactClient.saveDeliverySiteContact(contact);
		return ResponseEntity.ok(savedContact);
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteDeliverySiteContact(@PathVariable("id") Long id) {
		deliverySiteContactClient.deleteDeliverySiteContact(id);
		return ResponseEntity.ok().build();
	}
}
