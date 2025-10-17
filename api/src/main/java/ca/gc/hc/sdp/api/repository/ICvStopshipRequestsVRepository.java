package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import java.util.List;
import javax.persistence.QueryHint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

public interface ICvStopshipRequestsVRepository
		extends
			JpaRepository<CvStopshipRequestsV, Long>,
			JpaSpecificationExecutor<CvStopshipRequestsV> {

	@Query("SELECT t FROM CvStopshipRequestsV t WHERE t.requestorId = ?1")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvStopshipRequestsV> findStopshipRequestsByRequestorId(long requestorId);

	Page<CvStopshipRequestsV> findAllByRequestorId(long requestorId, Pageable pageable);

	long countByRequestorId(long requestorId);
}
