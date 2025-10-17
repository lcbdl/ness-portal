package ca.gc.hc.sdp.api.controller;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.service.BaseService;
import ca.gc.hc.sdp.api.service.CvRequestorProfilesService;
import ca.gc.hc.sdp.api.service.SGUserService;
import ca.gc.hc.sdp.common.dtos.SGUserDTO;
import ca.gc.hc.sdp.common.dtos.SearchCritiaDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class SGUserController extends BaseController {

	@Autowired
	public SGUserService sgUserService;

	@Autowired
	public CvRequestorProfilesService cvRequestorProfilesService;

	@PostMapping(value = "/sgusers", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> addUserId(@ModelAttribute SGUserDTO sgUserDTO) {
		try {
			if (sgUserDTO != null) {

				List<String> errors = sgUserService.validateSGUser(sgUserDTO);
				if (errors.isEmpty()) {
					CvRequestorProfiles cvRequestorProfiles = cvRequestorProfilesService
							.findById(sgUserDTO.getRequestorProfileId()).get();
					if (cvRequestorProfiles != null) {

						if (cvRequestorProfiles.getUserId() == null) {
							cvRequestorProfiles = cvRequestorProfilesService.saveUserId(cvRequestorProfiles,
									sgUserDTO.getUserId());
						} else {
							BaseController.log.error(
									getClass().getName() + "::addUserId: The Requestor has already had a userId ="
											+ cvRequestorProfiles.getUserId());
							throw new RestException("400", errors);
						}
						return new ResponseEntity<String>(HttpStatus.OK);
					}

				} else {
					BaseController.log.error(getClass().getName() + "::addUserId: " + sgUserDTO.toString());
					throw new RestException("400", errors);
				}
			} else {
				throw new RestException("400", "400.application.null");
			}
		} catch (Exception ex) {
			return handleException(ex);
		}
		return new ResponseEntity<String>(getResourceMessage("500"), HttpStatus.INTERNAL_SERVER_ERROR);
	}

	@PostMapping(value = "/requestors", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> getAllRequestors(@ModelAttribute SearchCritiaDTO searchCritiaDTO) {
		try {

			if (searchCritiaDTO.getType().equals("ppe")) {
				ArrayList<CvRequestorProfiles> cvRequestorProfiles = new ArrayList<>();
				cvRequestorProfiles = searchPPE(searchCritiaDTO, cvRequestorProfiles);

				return BaseService.getDTOListResponse(BaseService.convertToDTOList(cvRequestorProfiles));

			}
		} catch (Exception ex) {
			return handleException(ex);
		}
		return new ResponseEntity<String>(getResourceMessage("500"),

				HttpStatus.INTERNAL_SERVER_ERROR);
	}

	public ArrayList<CvRequestorProfiles> searchPPE(SearchCritiaDTO searchCritiaDTO,
			ArrayList<CvRequestorProfiles> cvRequestorProfiles) {

		if (searchCritiaDTO.getHasAccount() != null) {
			if (searchCritiaDTO.getHasAccount()) {
				if (searchCritiaDTO.getSearchString() != null) {
					cvRequestorProfiles = cvRequestorProfilesService
							.getRequestorsBySearchStringAndHaveAccount(searchCritiaDTO.getSearchString());
				} else {
					cvRequestorProfiles = cvRequestorProfilesService.getRequestorsHaveAccount();
				}
			} else {
				if (searchCritiaDTO.getSearchString() != null) {
					cvRequestorProfiles = cvRequestorProfilesService
							.getRequestorsBySearchStringAndHaveNoAccount(searchCritiaDTO.getSearchString());
				} else {
					cvRequestorProfiles = cvRequestorProfilesService.getRequestorsHaveNoAccount();
				}
			}

		} else if (searchCritiaDTO.getSearchString() != null) {
			cvRequestorProfiles = cvRequestorProfilesService
					.getRequestorBySearchString(searchCritiaDTO.getSearchString());
		} else {
			cvRequestorProfiles = cvRequestorProfilesService.getAllRequestors();
		}
		return cvRequestorProfiles;

	}

}
