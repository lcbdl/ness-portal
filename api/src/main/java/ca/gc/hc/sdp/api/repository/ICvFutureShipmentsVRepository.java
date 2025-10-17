package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;
import java.util.List;
import javax.persistence.QueryHint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

public interface ICvFutureShipmentsVRepository extends JpaRepository<CvFutureShipmentsV, Long> {

	@Query("SELECT f FROM CvFutureShipmentsV f WHERE f.requestorId = ?1")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvFutureShipmentsV> findFutureShipmentsByRequestorId(long requestorId);

	Page<CvFutureShipmentsV> findAllByRequestorId(long requestorId, Pageable pageable);

	long countByRequestorId(long requestorId);

}
