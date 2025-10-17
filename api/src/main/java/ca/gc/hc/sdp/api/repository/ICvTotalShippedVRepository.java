package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvTotalShippedV;
import java.util.List;
import javax.persistence.QueryHint;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

public interface ICvTotalShippedVRepository extends JpaRepository<CvTotalShippedV, Long> {

	@Query("SELECT t FROM CvTotalShippedV t WHERE t.requestorId = ?1")

	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),

			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvTotalShippedV> findTotalShippedByRequestorId(long requestorId);

	@Query("SELECT DISTINCT t.productTypeEng FROM CvTotalShippedV t WHERE t.requestorId = ?1 ORDER BY t.productTypeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<String> findDistinctProductTypeEngByRequestorId(long requestorId);

	@Query("SELECT DISTINCT t.productTypeFrc FROM CvTotalShippedV t WHERE t.requestorId = ?1 ORDER BY t.productTypeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<String> findDistinctProductTypeFrcByRequestorId(long requestorId);

}
