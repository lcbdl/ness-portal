package ca.gc.hc.sdp.api.controller;

import java.util.List;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.service.IWmsDeliverySiteAttachmentService;
import ca.gc.hc.sdp.api.service.IWmsDeliverySiteService;
import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;

@RestController
@RequestMapping(value = "/delivery-sites", produces = "application/json")
public class DeliverySiteController extends BaseController {

	@Autowired
	private IWmsDeliverySiteService deliverySiteService;

	@Autowired
	private IWmsDeliverySiteAttachmentService attachmentService;

	@CrossOrigin(origins = "*")
	@GetMapping(params = "requestorId")
	public ResponseEntity<?> getAllDeliverySitesByRequestorId(@RequestParam("requestorId") Long requestorId) {
		BaseController.log.debug("Calling getAllDeliverySites API");
		try {
			List<DeliverySiteDTO> sites = deliverySiteService.findAllByRequestorId(requestorId);
			return new ResponseEntity<>(sites, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping("/{id}")
	public ResponseEntity<?> getDeliverySiteById(@PathVariable("id") Long id) {
		BaseController.log.debug("Calling getDeliverySiteById API with ID [" + id + "]");
		try {
			Optional<DeliverySiteDTO> site = deliverySiteService.findById(id);
			return site.map(value -> new ResponseEntity<>(value, HttpStatus.OK))
					.orElseGet(() -> new ResponseEntity<>(HttpStatus.NOT_FOUND));
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(consumes = "application/json")
	public ResponseEntity<?> saveDeliverySite(@RequestBody DeliverySiteRequestDTO site) {
		BaseController.log.debug("Calling saveDeliverySite API");
		try {
			DeliverySiteDTO saved = deliverySiteService.create(site);
			return new ResponseEntity<>(saved, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PutMapping(value = "/{id}", consumes = "application/json")
	public ResponseEntity<?> updateDeliverySite(@PathVariable("id") Long id, @RequestBody DeliverySiteRequestDTO site) {
		BaseController.log.debug("Calling updateDeliverySite API");
		try {
			DeliverySiteDTO saved = deliverySiteService.update(id, site);
			return new ResponseEntity<>(saved, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDeliverySite(@PathVariable("id") Long id) {
		BaseController.log.debug("Calling deleteDeliverySite API with ID [" + id + "]");
		try {
			deliverySiteService.deleteById(id);
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/{id}/attachments", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	public ResponseEntity<?> uploadAttachments(@PathVariable("id") Long deliverySiteId,
			@RequestPart("multipleFiles") MultipartFile[] files) {

		StringBuffer sb = new StringBuffer("received files: ");

		for (MultipartFile f : files) {
			sb.append(f.getOriginalFilename()).append(" (").append(f.getSize()).append(" bytes), ");
		}
		try {
			List<DeliverySiteAttachmentDTO> attachments = attachmentService.saveDeliverySiteAttachments(deliverySiteId,
					files);
			return new ResponseEntity<>(attachments, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Get a specific attachment for a delivery site.
	 * 
	 * @param deliverySiteId
	 * @param attachmentId
	 * @return DeliverySiteAttachmentDTO type of data
	 */
	@CrossOrigin(origins = "*")
	@GetMapping("/{deliverySiteId}/attachments/{attachmentId}")
	public ResponseEntity<?> findDeliverySiteAttachment(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") Long attachmentId) {
		Optional<DeliverySiteAttachmentDTO> optionalAttachment = attachmentService
				.findByIdAndDeliverySiteId(attachmentId, deliverySiteId);
		if (optionalAttachment.isEmpty()) {
			return ResponseEntity.notFound().build();
		}
		return new ResponseEntity<>(optionalAttachment.get(), HttpStatus.OK);
	}

	@DeleteMapping(value = "/{deliverySiteId}/attachments/{attachmentId}", produces = "application/json")
	ResponseEntity<?> deleteDeliverySiteAttachment(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") Long attachmentId) {
		try {
			attachmentService.deleteAttachment(deliverySiteId, attachmentId);
			return new ResponseEntity<>(null, HttpStatus.OK);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/duplicate", consumes = "application/json")
	public ResponseEntity<?> findDuplicateDeliverySites(@RequestBody DeliverySiteRequestDTO dto) {
		try {
			List<DeliverySiteDTO> sites = deliverySiteService.findDuplicateDeliverySites(dto);
			return new ResponseEntity<>(sites, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/city-names")
	public ResponseEntity<?> findCityNames(@RequestParam("requestorId") Long requestorId,
			@RequestParam("query") String query, @RequestParam("top") Integer top) {
		try {
			List<String> cityNames = deliverySiteService.findCityNames(requestorId, query, top);
			return new ResponseEntity<>(cityNames, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/status")
	public ResponseEntity<?> findAllStatus(@RequestParam("requestorId") Long requestorId) {
		try {
			List<String> statusList = deliverySiteService.findAllStatus(requestorId);
			return new ResponseEntity<>(statusList, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/names")
	public ResponseEntity<?> findDeliverySiteNames(@RequestParam("requestorId") Long requestorId,
			@RequestParam("query") String query, @RequestParam("top") Integer top) {
		try {
			List<String> cityNames = deliverySiteService.findDeliverySiteNames(requestorId, query, top);
			return new ResponseEntity<>(cityNames, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
