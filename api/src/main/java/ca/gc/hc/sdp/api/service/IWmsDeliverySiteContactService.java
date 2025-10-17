package ca.gc.hc.sdp.api.service;

import java.util.List;
import java.util.Optional;

import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;

public interface IWmsDeliverySiteContactService {

	Optional<DeliverySiteContactDTO> findById(Long id);

	List<DeliverySiteContactDTO> findAll();

	DeliverySiteContactDTO save(DeliverySiteContactDTO contact);

	void deleteById(Long id);
}
