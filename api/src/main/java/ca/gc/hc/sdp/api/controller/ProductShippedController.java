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

import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.api.service.CvProductShipmentsVService;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class ProductShippedController extends BaseController {

	@Autowired
	private CvProductShipmentsVService cvProductShipmentsVService;

	/**
	 * Retrieves shipped products for a given requestor, with optional pagination,
	 * sorting, and date range filters.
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
	 *            whether to retrieve all records
	 * @param requestParams
	 *            additional query parameters
	 * @param language
	 *            language preference (EN/FR)
	 * @return response containing shipped product data or error
	 */
	@GetMapping(value = "/productsShipped", params = "requestorId")
	public ResponseEntity<?> getProductsShipped(@RequestParam String requestorId, @RequestParam Optional<String> pageNo,
			@RequestParam Optional<String> pageSize, @RequestParam Optional<String[]> sortBy,
			@RequestParam Optional<String> startDate, @RequestParam Optional<String> endDate,
			@RequestParam(value = "findAll", required = false) Boolean findAll,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling productsShipped API: requestorid=" + requestorId);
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
				Page<CvProductShipmentsV> pageData = cvProductShipmentsVService.findAllProductShipmentByRequestorId(
						Long.parseLong(requestorId), Integer.parseInt(pageNo.get()), Integer.parseInt(pageSize.get()),
						sortBy, from, to, findAll, requestParams, language);
				ArrayList<CvProductShipmentsV> cvProductShipments = new ArrayList<CvProductShipmentsV>(
						pageData.getContent());
				ArrayList<ProductShipmentDTO> productShipmentDTOS = cvProductShipmentsVService
						.convertEntityToProductShipmentDTOs(cvProductShipments, language);
				long count = cvProductShipmentsVService.countAllByRequestorId(Long.parseLong(requestorId));
				return new ResponseEntity<PageResultDTO>(
						convertEntityToPageResultDTO(pageData, productShipmentDTOS, count), HttpStatus.OK);

			} else {
				ArrayList<CvProductShipmentsV> cvProductShipments = cvProductShipmentsVService
						.findAllProductShipmentByRequestorId(Long.parseLong(requestorId));

				if (cvProductShipments != null) {
					return cvProductShipmentsVService.getProductShipmentResponse(cvProductShipments, language);
				} else {
					BaseController.log.error(getClass().getName() + "::getProductsShipped: data errors ");
					throw new RestException("400", "Data errors, can't retrieve in DB");
				}
			}
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	/**
	 * Retrieves distinct product field values for shipped products by requestor.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param requestParams
	 *            search parameters
	 * @param language
	 *            language preference
	 * @return distinct product shipment field values
	 */
	@GetMapping(value = "/productsShipped/distinctFields", params = "requestorId")
	public ResponseEntity<?> getDistinctProductFieldsForProductsShipped(@RequestParam String requestorId,
			@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log
					.debug("Calling getDistinctProductFieldsForProductsShipped API: requestorid=" + requestorId);
			// Clean up searchBy before passing to service
			normalizeSearchBy(requestParams);
			return new ResponseEntity<ProductShipmentFieldsDTO>(cvProductShipmentsVService
					.findDistinctFieldsByRequestorId(Long.parseLong(requestorId), requestParams, language),
					HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
