package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;

import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;

public interface IWmsDeliverySiteContactRepository extends JpaRepository<WmsDeliverySiteContact, Long> {

	List<WmsDeliverySiteContact> findByDeliverySiteDeliverySiteId(Long dsId, Sort sort);
}
