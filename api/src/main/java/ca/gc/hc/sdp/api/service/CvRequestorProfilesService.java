package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvPortalRoles;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;

@Service
public class CvRequestorProfilesService extends BaseService implements ICvRequestorProfilesService {

	@Autowired
	public ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	@PersistenceContext
	private EntityManager em;

	@Override
	public ArrayList<CvRequestorProfiles> getAllRequestors() {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.findAll();
		return requestors;
	}

	public List<RequestorProfilesDTO> findRequestorProfiles(String language) {
		List<RequestorProfilesDTO> requestorProfilesDTOList = new ArrayList<>();
		List<CvRequestorProfiles> cvRequestorProfilesList = null;
		// Choose those with accounts only
		cvRequestorProfilesList = iCvRequestorProfilesRepository.getRequestorsHaveAccountToDisplay();

		if (cvRequestorProfilesList != null) {
			cvRequestorProfilesList.forEach(cvRequestorProfiles -> {
				RequestorProfilesDTO requestorProfilesDTO = new RequestorProfilesDTO();
				// The requestor profile ID
				requestorProfilesDTO.setRequestorProfileId(Long.toString(cvRequestorProfiles.getRequestorProfileId()));
				// Populate the name, phone number, email, province id
				requestorProfilesDTO.setFirstName(cvRequestorProfiles.getFirstName());
				requestorProfilesDTO.setLastName(cvRequestorProfiles.getLastName());
				requestorProfilesDTO
						.setContactName(requestorProfilesDTO.getFirstName() + " " + requestorProfilesDTO.getLastName());
				requestorProfilesDTO.setContactPhoneNumber(cvRequestorProfiles.getContactPhoneNumber());
				requestorProfilesDTO.setContactEmail(cvRequestorProfiles.getContactEmail());
				requestorProfilesDTO
						.setRequestorId(Long.toString(cvRequestorProfiles.getCvRequestors().getRequestorId()));
				// See language for the flag and province name
				if (CommonConstants.FRENCH.equals(language)) {
					requestorProfilesDTO
							.setRequestorProvName(cvRequestorProfiles.getCvRequestors().getRequestorNameFrc());
					requestorProfilesDTO
							.setRequestorProvShortName(cvRequestorProfiles.getCvRequestors().getShortNameFrc());
				} else {
					requestorProfilesDTO
							.setRequestorProvName(cvRequestorProfiles.getCvRequestors().getRequestorNameEng());
					requestorProfilesDTO
							.setRequestorProvShortName(cvRequestorProfiles.getCvRequestors().getShortNameEng());
				}
				requestorProfilesDTOList.add(requestorProfilesDTO);
			});
		}
		return requestorProfilesDTOList;
	}

	@Override
	public ArrayList<CvRequestorProfiles> getRequestorBySearchString(final String searchString) {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.getRequestorsBySearchString(searchString);
		return requestors;

	}

	@Override
	public ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveAccount(final String searchString) {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.getRequestorsBySearchStringAndHaveAccount(searchString);
		return requestors;

	}

	@Override
	public ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveNoAccount(final String searchString) {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.getRequestorsBySearchStringAndHaveNoAccount(searchString);
		return requestors;

	}

	@Override
	public CvRequestorProfiles findCvRequestorProfilesByUserId(final String userId) {
		return this.iCvRequestorProfilesRepository.findRequestorByUserId(userId);
	}

	@Override
	public ArrayList<CvRequestorProfiles> getRequestorsHaveAccount() {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.getRequestorsHaveAccount();
		return requestors;
	}

	@Override
	public ArrayList<CvRequestorProfiles> getRequestorsHaveNoAccount() {
		final ArrayList<CvRequestorProfiles> requestors = (ArrayList<CvRequestorProfiles>) this.iCvRequestorProfilesRepository
				.getRequestorsHaveNoAccount();
		return requestors;

	}

	@Override
	public List<String> getRoleList(final Set<CvPortalRoles> roles) {
		final List<String> names = new ArrayList<>();
		roles.forEach(role -> {
			names.add(role.getRoleName());
		});
		return names;
	}

	@Override
	public Optional<CvRequestorProfiles> findById(final Long id) {
		return this.iCvRequestorProfilesRepository.findById(id);
	}

	@Override
	public CvRequestorProfiles saveUserId(final CvRequestorProfiles cvRequestorProfiles, final String userId) {
		cvRequestorProfiles.setUserId(userId);
		return this.iCvRequestorProfilesRepository.save(cvRequestorProfiles);
	}
}
