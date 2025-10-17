package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvPortalRoles;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.Set;

public interface ICvRequestorProfilesService {

	ArrayList<CvRequestorProfiles> getAllRequestors();

	ArrayList<CvRequestorProfiles> getRequestorBySearchString(final String searchString);

	CvRequestorProfiles findCvRequestorProfilesByUserId(final String userId);

	ArrayList<CvRequestorProfiles> getRequestorsHaveAccount();

	ArrayList<CvRequestorProfiles> getRequestorsHaveNoAccount();

	List<String> getRoleList(final Set<CvPortalRoles> roles);

	Optional<CvRequestorProfiles> findById(Long id);

	CvRequestorProfiles saveUserId(CvRequestorProfiles cvRequestorProfiles, String userId);

	ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveAccount(String searchString);

	ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveNoAccount(String searchString);

}
