package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvRequestHeadersRepository extends JpaRepository<CvRequestHeaders, Long> {

	@Query("SELECT rh FROM CvRequestHeaders rh WHERE rh.cvRequestors.requestorId = ?1")
	public List<CvRequestHeaders> findAllByRequestorId(long requestorId);

}
