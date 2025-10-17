package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;
import java.util.List;
import javax.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

public interface ICvCurrentAllocationsVRepository extends JpaRepository<CvCurrentAllocationsV, Long> {

	@Query("SELECT c FROM CvCurrentAllocationsV c")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvCurrentAllocationsV> findAllCurrentAllocationsV();

}
