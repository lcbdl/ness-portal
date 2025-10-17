package ca.gc.hc.sdp.api.service;

import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteContactRepository;
import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;

@Service
public class WmsDeliverySiteContactService implements IWmsDeliverySiteContactService {

	@Autowired
	private IWmsDeliverySiteContactRepository repository;

	@Override
	public Optional<DeliverySiteContactDTO> findById(Long id) {
		return repository.findById(id).map(entity -> convert(entity));
	}

	@Override
	public List<DeliverySiteContactDTO> findAll() {
		return repository.findAll().stream().map(entity -> convert(entity)).collect(Collectors.toList());
	}

	@Override
	public DeliverySiteContactDTO save(DeliverySiteContactDTO dto) {
		WmsDeliverySiteContact entity;

		// If updating, fetch existing entity to preserve fields
		if (dto.getDeliverySiteContactId() != null) {
			entity = repository.findById(dto.getDeliverySiteContactId()).orElseThrow(
					() -> new EntityNotFoundException("Contact not found with ID: " + dto.getDeliverySiteContactId()));
		} else {
			entity = new WmsDeliverySiteContact();
			// set creation data if this is a new entity
			entity.setCreatedBy(dto.getCreatedBy());
			entity.setCreationDate(dto.getCreationDate());
		}

		entity.setDeliverySiteContactId(dto.getDeliverySiteContactId());
		entity.setContactName(dto.getContactName());
		entity.setPrimaryFlag(dto.getPrimaryFlag());
		entity.setPhoneNumber(dto.getPhoneNumber());
		entity.setExtension(dto.getExtension());
		entity.setEmailAddress(dto.getEmailAddress());
		entity.setActivityEndDate(dto.getActivityEndDate());
		entity.setLastUpdatedBy(dto.getLastUpdatedBy());
		entity.setLastUpdateDate(dto.getLastUpdateDate());

		// Nested: delivery site
		if (dto.getDeliverySite() != null && dto.getDeliverySite().getDeliverySiteId() != null) {
			WmsDeliverySite deliverySite = new WmsDeliverySite();
			deliverySite.setDeliverySiteId(dto.getDeliverySite().getDeliverySiteId());
			entity.setDeliverySite(deliverySite);
		}

		return convert(repository.save(entity));
	}

	@Override
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	private DeliverySiteContactDTO convert(WmsDeliverySiteContact entity) {
		if (entity == null) {
			return null;
		}
		return DeliverySiteContactDTO.builder().deliverySiteContactId(entity.getDeliverySiteContactId())
				.contactName(entity.getContactName()).primaryFlag(entity.getPrimaryFlag())
				.phoneNumber(entity.getPhoneNumber()).extension(entity.getExtension())
				.emailAddress(entity.getEmailAddress()).activityEndDate(entity.getActivityEndDate())
				.createdBy(entity.getCreatedBy()).creationDate(entity.getCreationDate())
				.lastUpdatedBy(entity.getLastUpdatedBy()).lastUpdateDate(entity.getLastUpdateDate())
				.deliverySite(entity.getDeliverySite() != null
						? DeliverySiteDTO.builder().deliverySiteId(entity.getDeliverySite().getDeliverySiteId()).build()
						: null)
				.build();
	}
}
