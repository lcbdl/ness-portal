package ca.gc.hc.sdp.api.controller;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvMasterListV;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.service.CvMasterListVService;
import ca.gc.hc.sdp.api.service.CvRequestorProfilesService;
import ca.gc.hc.sdp.api.service.CvRequestorsService;
import ca.gc.hc.sdp.api.service.CvStopShipmentRequestHeadersService;
import ca.gc.hc.sdp.api.service.CvStopshipRequestDetailsService;
import ca.gc.hc.sdp.common.dtos.PortalUserDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class PPERequestsController extends BaseController {

	@Autowired
	private CvRequestorsService cvRequestorsService;

	@Autowired
	private CvRequestorProfilesService cvRequestorProfilesService;

	@Autowired
	private CvMasterListVService cvMasterListVService;

	@Autowired
	private CvStopShipmentRequestHeadersService cvStopShipmentRequestHeadersService;

	@Autowired
	private CvStopshipRequestDetailsService cvStopshipRequestDetailsService;

	@GetMapping(value = "/users", params = "sgAccountId")
	public ResponseEntity<?> getRequestor(@RequestParam final String sgAccountId,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {
			final CvRequestorProfiles cvRequestorProfiles = this.cvRequestorProfilesService
					.findCvRequestorProfilesByUserId(sgAccountId);
			if (cvRequestorProfiles != null) {
				final CvRequestors cvRequestors = cvRequestorProfiles.getCvRequestors();
				if (cvRequestors != null) {
					final PortalUserDTO userDTO = new PortalUserDTO();
					userDTO.setUserProfileId(String.valueOf(cvRequestorProfiles.getRequestorProfileId()));
					userDTO.setFpt(this.cvRequestorsService.convertToCodeDescriptionDTO(cvRequestors, language));
					userDTO.setRoles(this.cvRequestorProfilesService.getRoleList(cvRequestorProfiles.getRoles()));
					userDTO.setName(cvRequestorProfiles.getFirstName() + " " + cvRequestorProfiles.getLastName());
					userDTO.setSgAccountId(cvRequestorProfiles.getUserId());
					userDTO.setEmail(cvRequestorProfiles.getContactEmail());
					userDTO.setPhoneNumber(cvRequestorProfiles.getContactPhoneNumber());
					return new ResponseEntity<PortalUserDTO>(userDTO, HttpStatus.OK);
				} else {
					BaseController.log
							.error(this.getClass().getName() + ":No CvRequestor found for CvRequestorProfiles (id="
									+ cvRequestorProfiles.getRequestorProfileId() + ")the DB");
					throw new RestException("400", "No CvRequestor found in the DB");
				}
			} else {
				BaseController.log
						.error(this.getClass().getName() + "::findCvRequestorProfilesByUserId::No return from the DB");
				throw new RestException("400", "No CvRequestorProfiles found in the DB");

			}
		} catch (final Exception ex) {
			return this.handleException(ex);
		}
	}

	@GetMapping(value = "/ppeProducts")
	public ResponseEntity<?> getProducts(
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {

			final ArrayList<CvMasterListV> products = this.cvMasterListVService.findAllPPEProducts(language);

			if (products != null) {
				return CvMasterListVService
						.getProductListResponse(CvMasterListVService.convertToProductDTOList(products, language));
			} else {
				BaseController.log.error(this.getClass().getName() + ":: No CvMasterListV return from the DB");
				throw new RestException("400", "No CvMasterListV found in the DB");

			}
		} catch (final Exception ex) {
			return this.handleException(ex);
		}
	}

	@GetMapping(value = "/ppeProductGroups")
	public ResponseEntity<?> getProductGroups(
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {

			final ArrayList<CvMasterListV> products = this.cvMasterListVService.findAllPPEProducts(language);

			if (products != null) {
				return CvMasterListVService.getProductGroupListResponse(
						this.cvMasterListVService.convertToProductGroupDTOList(products, language));
			} else {
				BaseController.log.error(this.getClass().getName() + ":: No CvMasterListV return from the DB");
				throw new RestException("400", "No CvMasterListV found in the DB");

			}
		} catch (final Exception ex) {
			return this.handleException(ex);
		}
	}

	@Transactional
	@PostMapping(value = "/stopShipmentRequests", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> createStopShipmentRequests(@RequestBody final RequestHeaderDTO requestHeaderDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {
			CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = this.cvStopShipmentRequestHeadersService
					.convertDTOtoRequestHeaderEntity(requestHeaderDTO);

			if (cvStopShipmentRequestHeaders != null) {
				cvStopShipmentRequestHeaders = this.cvStopShipmentRequestHeadersService
						.save(cvStopShipmentRequestHeaders);
				return this.cvStopShipmentRequestHeadersService
						.getRequestorDetailsResponse(cvStopShipmentRequestHeaders, language);
			} else {
				log.error(this.getClass().getName() + "::stopShipmentRequests: " + requestHeaderDTO.toString());
				throw new RestException("400", "Data errors, can't save in DB");
			}

		} catch (final Exception ex) {
			return this.handleException(ex);
		}

	}

	@GetMapping(value = "/stopShipmentRequests", params = {"userProfileId", "statusId"})
	public ResponseEntity<?> getAllDraftStopShipmentRequests(@RequestParam final String statusId,
			@RequestParam final String userProfileId,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {
			final ArrayList<CvStopshipRequestDetails> cvStopShipmentRequestDetails = this.cvStopshipRequestDetailsService
					.findAllRequestsForUserandStatus(Long.parseLong(userProfileId), Long.parseLong(statusId));

			if (cvStopShipmentRequestDetails != null) {

				return this.cvStopshipRequestDetailsService.getRequestorDetailsResponse(cvStopShipmentRequestDetails,
						Long.parseLong(userProfileId), language);
			} else {
				log.error(this.getClass().getName() + "::stopShipmentRequests: data errors ");
				throw new RestException("400", "Data errors, can't retrieve in DB");
			}

		} catch (final Exception ex) {
			return this.handleException(ex);
		}

	}

	@GetMapping(value = "/requestors")
	public ResponseEntity<?> getRequestors(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getRequestors API:");
			return new ResponseEntity<List<RequestorsDTO>>(cvRequestorsService.findAll(language), HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/requestorProfiles")
	public ResponseEntity<?> getRequestorProfiles(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getRequestorProfiles API:");
			return new ResponseEntity<List<RequestorProfilesDTO>>(
					cvRequestorProfilesService.findRequestorProfiles(language), HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
