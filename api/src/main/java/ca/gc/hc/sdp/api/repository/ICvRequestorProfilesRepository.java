package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import java.util.ArrayList;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ICvRequestorProfilesRepository extends CrudRepository<CvRequestorProfiles, Long> {

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.firstName like %?1% or r.lastName like %?1% or r.contactEmail like %?1%")
	public ArrayList<CvRequestorProfiles> getRequestorsBySearchString(String searchString);

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId is not null and (r.firstName like %?1% or r.lastName like %?1% or r.contactEmail like %?1%)")
	public ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveAccount(String searchString);

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId is null and (r.firstName like %?1% or r.lastName like %?1% or r.contactEmail like %?1%)")
	public ArrayList<CvRequestorProfiles> getRequestorsBySearchStringAndHaveNoAccount(String searchString);

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId = ?1")
	public CvRequestorProfiles findRequestorByUserId(String userId);

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId is not null")
	public ArrayList<CvRequestorProfiles> getRequestorsHaveAccount();

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId is null")
	public ArrayList<CvRequestorProfiles> getRequestorsHaveNoAccount();

	@Query("SELECT r FROM CvRequestorProfiles r WHERE r.userId is not null and r.displayMemberFlag = true")
	public ArrayList<CvRequestorProfiles> getRequestorsHaveAccountToDisplay();
}
