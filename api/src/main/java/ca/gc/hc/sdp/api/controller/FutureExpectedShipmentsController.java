package ca.gc.hc.sdp.api.controller;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;
import ca.gc.hc.sdp.api.service.CvFutureShipmentsVService;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class FutureExpectedShipmentsController extends BaseController {

	@Autowired
	private CvFutureShipmentsVService cvFutureShipmentsVService;

	/**
	 * Retrieves future expected shipments for a given requestor with pagination and
	 * sorting options.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param pageNo
	 *            optional page number
	 * @param pageSize
	 *            optional page size
	 * @param sortBy
	 *            optional sort fields
	 * @param requestParams
	 *            additional query parameters
	 * @param language
	 *            language preference
	 * @return response containing future shipment data
	 */
	@GetMapping(value = "/futureExpectedShipments", params = "requestorId")
	public ResponseEntity<?> getFutureExpectedShipped(@RequestParam String requestorId,
			@RequestParam Optional<String> pageNo, @RequestParam Optional<String> pageSize,
			@RequestParam Optional<String[]> sortBy, @RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling futureExpectedShipments API: requestorid=" + requestorId);
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			if (pageNo.isPresent() && pageSize.isPresent() && isInteger(pageNo.get()) && isInteger(pageSize.get())) {

				Page<CvFutureShipmentsV> pageData = cvFutureShipmentsVService.findAllFutureShipmentsByRequestorId(
						Long.parseLong(requestorId), Integer.parseInt(pageNo.get()), Integer.parseInt(pageSize.get()),
						sortBy, requestParams, language);
				ArrayList<CvFutureShipmentsV> cvFutureShipments = new ArrayList<CvFutureShipmentsV>(
						pageData.getContent());
				ArrayList<FutureExpectedShippmentDTO> futureExpectedShippmentDTOS = cvFutureShipmentsVService
						.convertEntityToCvFutureShipmentsDTOs(cvFutureShipments, language);
				long count = cvFutureShipmentsVService.countAllByRequestorId(Long.parseLong(requestorId));
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, futureExpectedShippmentDTOS, count), HttpStatus.OK);

			} else {
				ArrayList<CvFutureShipmentsV> cvFutureShipmentsV = cvFutureShipmentsVService
						.findAllFutureShipmentsByRequestorId(Long.parseLong(requestorId));

				if (cvFutureShipmentsV != null) {
					return cvFutureShipmentsVService.getFutureShipmentsResponse(cvFutureShipmentsV, language);
				} else {
					BaseController.log.error(getClass().getName() + "::getFutureExpectedShipped: data errors ");
					throw new RestException("400", "Data errors, can't retrieve in DB");
				}
			}
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	/**
	 * Retrieves distinct product fields for future expected shipments.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param requestParams
	 *            additional query parameters
	 * @param language
	 *            language preference
	 * @return distinct fields for future shipments
	 */
	@GetMapping(value = "/futureExpectedShipments/distinctFields", params = "requestorId")
	public ResponseEntity<?> getDistinctProductFieldsForFutureExpectedShipped(@RequestParam String requestorId,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getDistinctProductFieldsForFutureExpectedShipped API:");
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			return new ResponseEntity<FutureExpectedShippmentFieldsDTO>(
					cvFutureShipmentsVService.findDistinctFields(Long.parseLong(requestorId), requestParams, language),
					HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
