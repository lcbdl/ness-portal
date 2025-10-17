package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequests;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ICvRequestsRepository extends JpaRepository<CvRequests, Long> {

}
