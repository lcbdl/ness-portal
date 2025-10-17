package ca.gc.hc.sdp.controllers;

import java.util.Base64;
import java.util.List;

import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.DeliverySiteService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@RestController
@RequestMapping(value = "/api/delivery-sites", produces = "application/json")
public class DeliverySiteController extends BaseController {

	@Autowired
	private DeliverySiteService deliverySiteService;

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@GetMapping
	public ResponseEntity<?> getAllDeliverySites(HttpSession session) {
		String crid = (String) session.getAttribute("crid");
		try {
			List<DeliverySiteDTO> sites = deliverySiteService.getAllDeliverySites(crid);
			return ResponseEntity.ok(sites);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@GetMapping("/{id}")
	public ResponseEntity<?> getDeliverySiteById(@PathVariable("id") Long id) {
		try {
			DeliverySiteDTO site = deliverySiteService.getDeliverySiteById(id);
			return ResponseEntity.ok(site);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@PostMapping
	public ResponseEntity<?> saveDeliverySite(@RequestBody DeliverySiteRequestDTO site) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		String username = userDetails.getUsername();
		site.setCreatedBy(username);

		site.setLastUpdatedBy(username);
		try {
			DeliverySiteDTO savedSite = deliverySiteService.saveDeliverySite(site);
			return ResponseEntity.status(HttpStatus.CREATED).body(savedSite);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@PutMapping("/{id}")
	public ResponseEntity<?> updateDeliverySite(@PathVariable("id") Long id, @RequestBody DeliverySiteRequestDTO site) {
		try {
			CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
			String username = userDetails.getUsername();

			site.setLastUpdatedBy(username);

			DeliverySiteDTO savedSite = deliverySiteService.updateDeliverySite(id, site);
			return ResponseEntity.ok(savedSite);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@PostMapping("/duplicate")
	public ResponseEntity<?> findDuplicateDeliverySites(@RequestBody DeliverySiteRequestDTO site) {
		try {
			List<DeliverySiteDTO> sites = deliverySiteService.findDuplicateDeliverySites(site);
			return ResponseEntity.ok(sites);
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<?> deleteDeliverySite(@PathVariable("id") Long id) {
		try {
			deliverySiteService.deleteDeliverySite(id);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@GetMapping(value = "/city-names")
	public ResponseEntity<?> findCityNames(HttpSession session, @RequestParam("query") String query,
			@RequestParam("top") Integer top) {
		try {
			String crid = (String) session.getAttribute("crid");
			return ResponseEntity.ok(deliverySiteService.findCityNames(crid, query, top));
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@GetMapping(value = "/status")
	public ResponseEntity<?> findAllStatus(HttpSession session) {
		try {
			String crid = (String) session.getAttribute("crid");
			return ResponseEntity.ok(deliverySiteService.findAllStatusByRequestorId(crid));
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@GetMapping(value = "/names")
	public ResponseEntity<?> findDeliverySiteNames(HttpSession session, @RequestParam("query") String query,
			@RequestParam("top") Integer top) {
		try {
			String crid = (String) session.getAttribute("crid");
			return ResponseEntity.ok(deliverySiteService.findDeliverySiteNames(crid, query, top));
		} catch (Exception e) {
			return handleException(e);
		}
	}

	@GetMapping(value = "/{deliverySiteId}/attachments/{attachmentId}", produces = {})
	public ResponseEntity<?> downloadFile(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") final Long attachmentId, HttpServletResponse response) {

		DeliverySiteAttachmentDTO attachmentDTO = deliverySiteService.findDeliverySiteAttachment(deliverySiteId,
				attachmentId);

		byte[] content = Base64.getDecoder().decode(attachmentDTO.getFileContent());

		return ResponseEntity.ok()
				.header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + attachmentDTO.getFileName())
				.contentType(MediaType.parseMediaType(attachmentDTO.getMimeType()))
				.body(new ByteArrayResource(content));
	}

	@DeleteMapping("/{deliverySiteId}/attachments/{attachmentId}")
	public ResponseEntity<?> deleteDeliverySiteAttachment(@PathVariable("deliverySiteId") Long deliverySiteId,
			@PathVariable("attachmentId") Long attachmentId) {
		try {
			deliverySiteService.deleteAttachment(deliverySiteId, attachmentId);
			return ResponseEntity.ok().build();
		} catch (Exception e) {
			return handleException(e);
		}
	}

}
