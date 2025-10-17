package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.CrudRepository;

public interface ICvDashboardKpisVRepository extends CrudRepository<CvDashboardKpisV, Long> {

	@Query("SELECT d FROM CvDashboardKpisV d WHERE d.requestorId = ?1")
	public CvDashboardKpisV findCvDashboardKpisByRequestorId(long requestorId);

}
