package ca.gc.hc.sdp.api.controller;

import java.io.IOException;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.service.ICvAssetTypesService;
import ca.gc.hc.sdp.api.service.ICvManufacturersService;
import ca.gc.hc.sdp.api.service.ICvMasterListVService;
import ca.gc.hc.sdp.api.service.ICvProductAttributesService;
import ca.gc.hc.sdp.api.service.ICvProductModelsService;
import ca.gc.hc.sdp.api.service.ICvProductQualtitiesService;
import ca.gc.hc.sdp.api.service.ICvProductSizesService;
import ca.gc.hc.sdp.api.service.ICvProductsCategoriesService;
import ca.gc.hc.sdp.api.service.ICvRFAService;
import ca.gc.hc.sdp.api.service.ICvRequestAttachmentsService;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;

@RestController
public class RFAController extends BaseController {

	@Autowired
	private ICvAssetTypesService iCvAssetTypesService;

	@Autowired
	private ICvProductsCategoriesService iCvProductsCategoriesService;

	@Autowired
	private ICvProductSizesService iCvProductSizesService;

	@Autowired
	private ICvProductQualtitiesService ICvProductQualtitiesService;

	@Autowired
	private ICvManufacturersService iCvManufacturersService;

	@Autowired
	private ICvProductAttributesService iCvProductAttributesService;

	@Autowired
	private ICvProductModelsService iCvProductModelsService;

	@Autowired
	private ICvMasterListVService iCvMasterListVService;

	@Autowired
	private ICvRFAService iCvRFAService;

	@Autowired
	private ICvRequestAttachmentsService iCvRequestAttachmentsService;

	@GetMapping(value = "/rfa/producttypes")
	public ResponseEntity<?> getProductTypes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductTypes API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvAssetTypesService.findProductTypes(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/productcategories")
	public ResponseEntity<?> getProductCategories(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductCategories API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvProductsCategoriesService.findProductCategories(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/productsizes")
	public ResponseEntity<?> getProductSizes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductSizes API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvProductSizesService.findProductSizes(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/productqualities")
	public ResponseEntity<?> getProductQualities(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductQualities API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					ICvProductQualtitiesService.findProductQualities(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/manufacturers")
	public ResponseEntity<?> getManufacturers(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getManufacturers API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvManufacturersService.findManufacturers(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/productattributes")
	public ResponseEntity<?> getProductAttributes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductAttributes API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvProductAttributesService.findProductAttributes(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/productmodels")
	public ResponseEntity<?> getProductmodels(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getProductmodels API:");
			return new ResponseEntity<List<Map<String, Object>>>(
					iCvProductModelsService.findProductModels(requestParams, language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/rfa/masterlists")
	public ResponseEntity<?> getMasterLists(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getMasterLists API:");
			return new ResponseEntity<List<?>>(iCvMasterListVService.findMasterLists(requestParams, language),
					HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/rfa/save", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> saveRFA(@RequestBody RFASubmissionDTO rFASubmissionDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {

		try {
			BaseController.log.debug("Calling saveRFA API:");
			// cvPortalActivitiesService.save(portalActivitiesDTO);
			RFAResponseDTO rfaResponseDTO = iCvRFAService.save(rFASubmissionDTO);
			return new ResponseEntity<>(rfaResponseDTO, HttpStatus.OK);

		} catch (Exception ex) {
			// return new ResponseEntity<>(HttpStatus.SERVICE_UNAVAILABLE);
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PostMapping(value = "/rfa/requestor/{id}/save", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> saveRFAByRequestor(@PathVariable(required = true) String id,
			@RequestBody RFASubmissionDTO rFASubmissionDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling saveRFA API with requestorid [" + id + "]");
		try {
			RFAResponseDTO rfaResponseDTO = iCvRFAService.save(Long.parseLong(id), rFASubmissionDTO);
			return new ResponseEntity<>(rfaResponseDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@PostMapping(value = "/rfa/uploadFiles/requestHeader/{requestHeaderId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
	@ResponseBody
	public ResponseEntity<?> uploadAttachmentsByRequestHeaderId(
			@PathVariable("requestHeaderId") final String requestHeaderId,
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files) throws IOException {
		try {
			iCvRequestAttachmentsService.saveAllAttachmentsByRequestHeaderId(Long.parseLong(requestHeaderId), files);
			return new ResponseEntity(null, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	@RequestMapping(value = "/rfa/uploadFiles/{requestorId}", produces = MediaType.APPLICATION_JSON_VALUE, consumes = MediaType.MULTIPART_FORM_DATA_VALUE, method = RequestMethod.POST)
	@ResponseBody
	public ResponseEntity<ScanResponseDTO> uploadAttachments(@PathVariable("requestorId") final String requestorId,
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files) throws IOException {
		try {
			iCvRequestAttachmentsService.saveAllAttachmentsByRequestorId(Long.parseLong(requestorId), files);
		} catch (Exception ex) {
			return new ResponseEntity(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}

		return new ResponseEntity(null, HttpStatus.OK);
	}
}
