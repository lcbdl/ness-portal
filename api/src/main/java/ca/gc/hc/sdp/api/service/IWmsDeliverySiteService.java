package ca.gc.hc.sdp.api.service;

import java.util.List;
import java.util.Optional;

import javax.persistence.EntityNotFoundException;

import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;

public interface IWmsDeliverySiteService {

	Optional<DeliverySiteDTO> findById(Long id);

	List<DeliverySiteDTO> findAllByRequestorId(Long requestorId);

	DeliverySiteDTO create(DeliverySiteRequestDTO site);

	DeliverySiteDTO update(Long deliverySiteId, DeliverySiteRequestDTO site) throws EntityNotFoundException;

	// DeliverySiteDTO update(Long id, DeliverySiteRequestDTO site);

	List<DeliverySiteDTO> findDuplicateDeliverySites(DeliverySiteRequestDTO site);

	void deleteById(Long id);

	List<String> findCityNames(Long requestorId, String query, Integer top);

	List<String> findAllStatus(Long requestorId);

	List<String> findDeliverySiteNames(Long requestorId, String query, Integer top);

}
