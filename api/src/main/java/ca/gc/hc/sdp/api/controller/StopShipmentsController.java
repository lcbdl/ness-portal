package ca.gc.hc.sdp.api.controller;

import static ca.gc.hc.sdp.common.constants.CommonConstants.ISO8601;

import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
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

import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import ca.gc.hc.sdp.api.service.CvStopshipRequestsVService;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class StopShipmentsController extends BaseController {

	@Autowired
	private CvStopshipRequestsVService cvStopshipRequestsVService;

	/**
	 * Retrieves stop ship requests for a given requestor with optional pagination
	 * and date filtering.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param pageNo
	 *            optional page number
	 * @param pageSize
	 *            optional page size
	 * @param sortBy
	 *            optional sort fields
	 * @param startDate
	 *            optional start date
	 * @param endDate
	 *            optional end date
	 * @param findAll
	 *            whether to retrieve all
	 * @param requestParams
	 *            query parameters
	 * @param language
	 *            language preference
	 * @return response containing stop ship requests
	 */
	@GetMapping(value = "/stopShipRequests", params = "requestorId")
	public ResponseEntity<?> getStopShippedRequests(@RequestParam String requestorId,
			@RequestParam Optional<String> pageNo, @RequestParam Optional<String> pageSize,
			@RequestParam Optional<String[]> sortBy, @RequestParam Optional<String> startDate,
			@RequestParam Optional<String> endDate, @RequestParam(value = "findAll", required = false) Boolean findAll,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling stopShipRequests API: requestorid=" + requestorId);
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			if (pageNo.isPresent() && pageSize.isPresent() && isInteger(pageNo.get()) && isInteger(pageSize.get())) {
				Date from = null;
				Date to = null;
				SimpleDateFormat simpleDateFormat = new SimpleDateFormat(ISO8601);
				if (startDate.isPresent())
					from = simpleDateFormat.parse(startDate.get().trim());
				if (endDate.isPresent())
					to = simpleDateFormat.parse(endDate.get().trim());
				Page<CvStopshipRequestsV> pageData = cvStopshipRequestsVService.findAllStopshipRequestsByRequestorId(
						Long.parseLong(requestorId), Integer.parseInt(pageNo.get()), Integer.parseInt(pageSize.get()),
						sortBy, from, to, findAll, requestParams, language);
				ArrayList<CvStopshipRequestsV> CvStopshipRequests = new ArrayList<CvStopshipRequestsV>(
						pageData.getContent());
				ArrayList<StopShipRequestsDTO> stopShipRequestsDTOS = cvStopshipRequestsVService
						.convertEntityToStopshipRequestsDTOs(CvStopshipRequests, language);
				long count = cvStopshipRequestsVService.countAllByRequestorId(Long.parseLong(requestorId));
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, stopShipRequestsDTOS, count), HttpStatus.OK);

			} else {
				ArrayList<CvStopshipRequestsV> cvStopshipRequestsVs = cvStopshipRequestsVService
						.findAllStopshipRequestsByRequestorId(Long.parseLong(requestorId));

				if (cvStopshipRequestsVs != null) {
					return cvStopshipRequestsVService.getStopshipRequestsResponse(cvStopshipRequestsVs, language);
				} else {
					BaseController.log.error(getClass().getName() + "::getStopShippedRequests: data errors ");
					throw new RestException("400", "Data errors, can't retrieve in DB");
				}
			}
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	/**
	 * Retrieves distinct product fields for stop ship requests.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param requestParams
	 *            query parameters
	 * @param language
	 *            language preference
	 * @return distinct stop ship request fields
	 */
	@GetMapping(value = "/stopShipRequests/distinctFields", params = "requestorId")
	public ResponseEntity<?> getDistinctProductFieldsForStopShippedRequests(@RequestParam String requestorId,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getDistinctProductFieldsForCurrentAllocations API:");
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			return new ResponseEntity<StopShipmentsFieldsDTO>(
					cvStopshipRequestsVService.findDistinctFields(Long.parseLong(requestorId), requestParams, language),
					HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
