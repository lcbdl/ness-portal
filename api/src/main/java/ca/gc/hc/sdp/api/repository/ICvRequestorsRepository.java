package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvRequestorsRepository extends JpaRepository<CvRequestors, Long> {

	@Query("SELECT f FROM CvRequestors f WHERE f.visibleInPortal='y' OR f.visibleInPortal='Y' ORDER BY f.requestorNameEng ASC")
	public List<CvRequestors> findAllVisibleByOrderByRequestorNameEngAsc();

	@Query("SELECT f FROM CvRequestors f WHERE f.visibleInPortal='y' OR f.visibleInPortal='Y' ORDER BY f.requestorNameFrc ASC")
	public List<CvRequestors> findAllVisibleByOrderByRequestorNameFrcAsc();

}
