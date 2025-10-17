package ca.gc.hc.sdp.api.controller;

import static ca.gc.hc.sdp.common.constants.CommonConstants.FRENCH;

import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvTotalShippedV;
import ca.gc.hc.sdp.api.service.CvRequestorsService;
import ca.gc.hc.sdp.api.service.CvTotalShippedVService;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedTableDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class TotalShippedController extends BaseController {

	@Autowired
	private CvTotalShippedVService cvTotalShippedVService;

	@Autowired
	private CvRequestorsService cvRequestorsService;

	/**
	 * 
	 * Retrieves total shipped data for a given requestor with optional pagination.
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
	 * @return response containing total shipped data
	 */
	@GetMapping(value = "/totalShipped", params = "requestorId", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getTotalShipped(@RequestParam String requestorId, @RequestParam Optional<String> pageNo,
			@RequestParam Optional<String> pageSize, @RequestParam Optional<String[]> sortBy,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling totalShipped API: requestorid=" + requestorId);
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			Optional<CvRequestors> cvRequestorsOptional = cvRequestorsService.findById(Long.parseLong(requestorId));
			String ftpDescription = null;
			if (cvRequestorsOptional.isPresent()) {
				if (language != null && language.equals(FRENCH)) {
					ftpDescription = cvRequestorsOptional.get().getRequestorNameFrc();
				} else {
					ftpDescription = cvRequestorsOptional.get().getRequestorNameEng();
				}

			} else {
				BaseController.log.error(getClass().getName()
						+ "::getTotalShipped: No data return for CvRequestors :: requestorId=" + requestorId);
			}
			if (pageNo.isPresent() && pageSize.isPresent() && this.isInteger(pageNo.get())
					&& this.isInteger(pageSize.get())) {
				Page<CvTotalShippedV> pageData = cvTotalShippedVService.findAllTotalShippedByRequestorId(
						Long.parseLong(requestorId), Integer.parseInt(pageNo.get()), Integer.parseInt(pageSize.get()),
						sortBy, requestParams, language);
				ArrayList<CvTotalShippedV> cvTotalShipped = new ArrayList<CvTotalShippedV>(pageData.getContent());
				ArrayList<TotalShippedTableDTO> totalShippedDTOS = cvTotalShippedVService
						.convertEntityToTotalShippedTableDTOs(cvTotalShipped, language);
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, totalShippedDTOS, pageData.getNumberOfElements()),
						HttpStatus.OK);

			} else {
				ArrayList<CvTotalShippedV> cvTotalShipped = cvTotalShippedVService
						.findAllTotalShippedByRequestorId(Long.parseLong(requestorId));
				if (cvTotalShipped != null) {
					return cvTotalShippedVService.getTotalShippedResponse(cvTotalShipped, ftpDescription, language);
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
	 * Retrieves distinct product types for total shipped data by requestor.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param language
	 *            language preference
	 * @return distinct product type fields
	 */
	@GetMapping(value = "/totalShipped/distinctFields", params = "requestorId")
	public ResponseEntity<?> getDistinctProductTypesForTotalShipped(@RequestParam String requestorId,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getDistinctProductTypesForTotalShipped API: requestorid=" + requestorId);
			return new ResponseEntity<TotalShippedFieldsDTO>(
					cvTotalShippedVService.findDistinctProductTypeByRequestorId(Long.parseLong(requestorId), language),
					HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
