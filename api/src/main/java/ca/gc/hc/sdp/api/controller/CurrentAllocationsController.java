package ca.gc.hc.sdp.api.controller;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;
import ca.gc.hc.sdp.api.service.CvCurrentAllocationsVService;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsDTO;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class CurrentAllocationsController extends BaseController {

	@Autowired
	private CvCurrentAllocationsVService cvCurrentAllocationsVService;

	/**
	 * Retrieves current allocations with optional pagination.
	 *
	 * @param pageNo
	 *            optional page number
	 * @param pageSize
	 *            optional page size
	 * @param sortBy
	 *            optional sort fields
	 * @param requestParams
	 *            query parameters
	 * @param language
	 *            language preference
	 * @return response containing allocation data
	 */
	@GetMapping(value = "/currentAllocations")
	public ResponseEntity<?> getCurrentAllocations(@RequestParam Optional<String> pageNo,
			@RequestParam Optional<String> pageSize, @RequestParam Optional<String[]> sortBy,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling totalShipped API.");
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			if (pageNo.isPresent() && pageSize.isPresent() && isInteger(pageNo.get()) && isInteger(pageSize.get())) {

				Page<CvCurrentAllocationsV> pageData = cvCurrentAllocationsVService
						.findAllCurrentAllocationsByRequestorId(Integer.parseInt(pageNo.get()),
								Integer.parseInt(pageSize.get()), sortBy, requestParams, language);
				ArrayList<CvCurrentAllocationsV> cvCurrentAllocations = new ArrayList<CvCurrentAllocationsV>(
						pageData.getContent());
				ArrayList<CurrentAllocationsDTO> currentAllocationsDTOS = cvCurrentAllocationsVService
						.convertEntityToCurrentAllocationsDTOs(cvCurrentAllocations, language);
				long count = cvCurrentAllocationsVService.countAll();
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, currentAllocationsDTOS, count), HttpStatus.OK);

			} else {
				ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsV = cvCurrentAllocationsVService
						.findAllCurrentAllocationsByRequestorId();

				if (cvCurrentAllocationsV != null) {
					return cvCurrentAllocationsVService.getCurrentAllocationsResponse(cvCurrentAllocationsV, language);
				} else {
					BaseController.log.error(getClass().getName() + "::getTotalShipped: data errors ");
					throw new RestException("400", "Data errors, can't retrieve in DB");
				}
			}
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	/**
	 * Retrieves distinct product fields for current allocations.
	 *
	 * @param requestParams
	 *            query parameters
	 * @param language
	 *            language preference
	 * @return distinct allocation fields
	 */
	@GetMapping(value = "/currentAllocations/distinctFields")
	public ResponseEntity<?> getDistinctProductFieldsForCurrentAllocations(
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getDistinctProductFieldsForCurrentAllocations API:");
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			return new ResponseEntity<CurrentAllocationsFieldsDTO>(
					cvCurrentAllocationsVService.findDistinctFields(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	/**
	 * Retrieves an attachment by ID.
	 *
	 * @param id
	 *            the attachment ID
	 * @param language
	 *            language preference
	 * @return attachment DTO
	 */
	@GetMapping(value = "/attachments/{id}")
	public ResponseEntity<?> getAttachment(@PathVariable(required = false) String id,
			@RequestHeader(value = "accept-language", required = false) String language) {

		try {
			BaseController.log.debug("Calling getAttachment API:");
			return new ResponseEntity<MasterListAttachmentsDTO>(
					cvCurrentAllocationsVService.getAttachment(Long.parseLong(id), language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
