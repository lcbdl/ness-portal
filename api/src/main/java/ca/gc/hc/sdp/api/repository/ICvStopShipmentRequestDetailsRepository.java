package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import java.util.ArrayList;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ICvStopShipmentRequestDetailsRepository extends CrudRepository<CvStopshipRequestDetails, Long> {

	@Query("SELECT rd FROM CvStopshipRequestDetails rd WHERE rd.cvStopShipmentRequestHeaders.cvRequestorProfiles.requestorProfileId = ?1")
	public ArrayList<CvStopshipRequestDetails> findAllRequestsForUser(long userProfileId);

}
