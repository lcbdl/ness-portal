package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import java.util.ArrayList;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ICvStopShipmentRequestHeadersRepository extends CrudRepository<CvStopShipmentRequestHeaders, Long> {

	@Query("SELECT rh FROM CvStopShipmentRequestHeaders rh WHERE rh.cvRequestorProfiles.requestorProfileId = ?1")
	public ArrayList<CvStopShipmentRequestHeaders> findAllRequestsForUser(long userProfileId);

}
