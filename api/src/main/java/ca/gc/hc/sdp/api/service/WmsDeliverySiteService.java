package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

import javax.persistence.EntityNotFoundException;
import javax.transaction.Transactional;

import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.WmsDeliverySite;
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteAttachment;
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;
import ca.gc.hc.sdp.api.entity.WmsProvinces;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteAttachmentRepository;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteContactRepository;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteRepository;
import ca.gc.hc.sdp.api.repository.IWmsOrganizationRepository;
import ca.gc.hc.sdp.api.repository.IWmsProvinceRepository;
import ca.gc.hc.sdp.common.dtos.ContactRequestDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;
import ca.gc.hc.sdp.common.dtos.ProvincesDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import lombok.AllArgsConstructor;
import lombok.Data;

/**
 * Service class for managing delivery sites. Provides methods for creating,
 * updating, deleting, and fetching delivery sites. Converts between entity
 * objects and DTOs for API responses and requests.
 */
@Service
@Data
@AllArgsConstructor
public class WmsDeliverySiteService implements IWmsDeliverySiteService {

	private final IWmsDeliverySiteRepository repository;
	private final ICvRequestorsRepository requestorsRepository;
	private final IWmsOrganizationRepository organizationRepository;
	private final IWmsProvinceRepository provinceRepository;
	private final IWmsDeliverySiteContactRepository contactRepository;
	private final IWmsDeliverySiteAttachmentRepository attachmentRepository;

	/**
	 * Find a delivery site by its ID, including requestor, province, contacts, and
	 * attachments. Used for viewing and editing a specific delivery site.
	 *
	 * @param id
	 *            the ID of the delivery site
	 * @return an Optional containing a DeliverySiteDTO if found, or empty if not
	 *         found
	 */
	@Override
	@Transactional
	public Optional<DeliverySiteDTO> findById(Long id) {
		Optional<WmsDeliverySite> deliverySite = repository.findByIdWithRequestorAndProvince(id);
		List<WmsDeliverySiteContact> contacts = contactRepository.findByDeliverySiteDeliverySiteId(id,
				Sort.by(Sort.Direction.DESC, "primaryFlag"));
		List<WmsDeliverySiteAttachment> attachments = attachmentRepository.findByDeliverySiteIdWithoutContent(id);
		return deliverySite.map(value -> fromEntity(value, contacts, attachments));
	}

	/**
	 * Find all delivery sites for a given requestor ID.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @return a list of DeliverySiteDTO representing all delivery sites for the
	 *         requestor
	 */
	@Override
	@Transactional
	public List<DeliverySiteDTO> findAllByRequestorId(Long requestorId) {
		return repository.findAllWithRequestorAndProvince(requestorId).stream()
				.map(entity -> fromEntity(entity, null, null)).collect(Collectors.toList());
	}

	/**
	 * Create a new delivery site from the provided request DTO. Also creates
	 * associated contacts and links them to the new site.
	 *
	 * @param dto
	 *            the DeliverySiteRequestDTO containing data for the new site
	 * @return a DeliverySiteDTO representing the newly created delivery site
	 */
	@Override
	@Transactional
	public DeliverySiteDTO create(DeliverySiteRequestDTO dto) {
		WmsDeliverySite newSite = new WmsDeliverySite();
		newSite.setCreatedBy(dto.getCreatedBy());
		fromRequestDto(newSite, dto);

		for (int i = 0; i < dto.getContacts().size(); i++) {
			ContactRequestDTO cDto = dto.getContacts().get(i);
			WmsDeliverySiteContact newContact = WmsDeliverySiteContact.builder()
					.contactName(cDto.getFirstName() + " " + cDto.getLastName()).createdBy(dto.getCreatedBy())
					.lastUpdatedBy(dto.getLastUpdatedBy()).deliverySite(newSite).emailAddress(cDto.getEmail())
					.extension(cDto.getExtension()).phoneNumber(cDto.getPhoneNumber()).primaryFlag(i == 0 ? "Y" : "N")
					.build();
			newSite.getContacts().add(newContact);
		}

		WmsDeliverySite saved = repository.save(newSite);
		return fromEntity(saved, saved.getContacts(), null);
	}

	/**
	 * Update an existing delivery site identified by deliverySiteId using data from
	 * the provided DTO. Replaces existing contacts with those in the DTO.
	 *
	 * @param deliverySiteId
	 *            the ID of the delivery site to update
	 * @param dto
	 *            the DeliverySiteRequestDTO containing updated data
	 * @return a DeliverySiteDTO representing the updated delivery site
	 * @throws EntityNotFoundException
	 *             if the delivery site does not exist
	 */
	@Override
	@Transactional
	public DeliverySiteDTO update(Long deliverySiteId, DeliverySiteRequestDTO dto) throws EntityNotFoundException {
		WmsDeliverySite existingEntity = repository.findById(deliverySiteId).orElseThrow(
				() -> new EntityNotFoundException("Can not found delivery site with ID=" + deliverySiteId));

		// set creation data if this is a new entity
		fromRequestDto(existingEntity, dto);

		existingEntity.getContacts().clear();

		for (int i = 0; i < dto.getContacts().size(); i++) {
			ContactRequestDTO cDto = dto.getContacts().get(i);
			WmsDeliverySiteContact newContact = WmsDeliverySiteContact.builder()
					.contactName(cDto.getFirstName() + " " + cDto.getLastName()).createdBy(dto.getCreatedBy())
					.lastUpdatedBy(dto.getLastUpdatedBy()).deliverySite(existingEntity).emailAddress(cDto.getEmail())
					.extension(cDto.getExtension()).phoneNumber(cDto.getPhoneNumber()).primaryFlag(i == 0 ? "Y" : "N")
					.build();
			existingEntity.getContacts().add(newContact);
		}

		WmsDeliverySite saved = repository.save(existingEntity);

		return fromEntity(saved, saved.getContacts(), null);
	}

	/**
	 * Delete a delivery site by its ID.
	 *
	 * @param id
	 *            the ID of the delivery site to delete
	 */
	@Override
	@Transactional
	public void deleteById(Long id) {
		repository.deleteById(id);
	}

	/**
	 * Find delivery sites that may be duplicates of the provided site.
	 *
	 * @param site
	 *            the DeliverySiteRequestDTO containing data to check for duplicates
	 * @return a list of DeliverySiteDTO that are potential duplicates
	 */
	@Override
	public List<DeliverySiteDTO> findDuplicateDeliverySites(DeliverySiteRequestDTO site) {
		return repository
				.findDuplicateDeliverySites(site.getDeliverySiteId(), site.getDeliverySiteName(), site.getAddress(),
						site.getCity(), site.getProvinceId())
				.stream().map(entity -> fromEntity(entity, entity.getContacts(), null)).collect(Collectors.toList());
	}

	/**
	 * Find city names for a requestor that match a query string.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param query
	 *            the search string to filter city names
	 * @param top
	 *            the maximum number of results to return
	 * @return a list of city names matching the query, or an empty list if query is
	 *         null or empty
	 */
	@Override
	public List<String> findCityNames(Long requestorId, String query, Integer top) {
		if (query != null && query.length() > 0) {
			return repository.findCityNames(requestorId, query, PageRequest.of(0, top == null ? 20 : top));
		} else {
			return List.of();
		}
	}

	/**
	 * Find delivery site names for a requestor that match a query string.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param query
	 *            the search string to filter site names
	 * @param top
	 *            the maximum number of results to return
	 * @return a list of delivery site names matching the query, or an empty list if
	 *         query is null or empty
	 */
	@Override
	public List<String> findDeliverySiteNames(Long requestorId, String query, Integer top) {
		PageRequest topParam = PageRequest.of(0, top == null ? 20 : top);
		if (query == null || query.length() == 0) {
			return List.of();
		}
		return repository.findDeliverySiteNames(requestorId, query, topParam);

	}

	/**
	 * Find all distinct statuses for a given requestor.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @return a list of status strings
	 */
	@Override
	public List<String> findAllStatus(Long requestorId) {
		return repository.findAllStatus(requestorId);
	}

	/**
	 * Map a DeliverySiteRequestDTO to a WmsDeliverySite entity. Populates basic
	 * fields, requestor, and province relationships.
	 *
	 * @param entity
	 *            the WmsDeliverySite entity to populate
	 * @param dto
	 *            the DeliverySiteRequestDTO containing data
	 * @return the populated WmsDeliverySite entity
	 */
	private WmsDeliverySite fromRequestDto(WmsDeliverySite entity, DeliverySiteRequestDTO dto) {
		entity.setLastUpdatedBy(dto.getLastUpdatedBy());
		entity.setDeliverySiteId(dto.getDeliverySiteId());
		entity.setDeliverySiteNameEng(dto.getDeliverySiteName());
		entity.setDeliverySiteNameFrc(dto.getDeliverySiteName());
		entity.setActivityEndDate(dto.getActivityEndDate());
		entity.setUltraLowFlag(dto.getUltraLowFlag());
		entity.setDelFacilityFlag(dto.getDelFacilityFlag());
		entity.setDelFacilityNumber(dto.getDelFacilityNumber());
		entity.setAddress(dto.getAddress());
		entity.setAddress2(dto.getAddress2());
		entity.setCity(dto.getCity());
		entity.setPostalCode(dto.getPostalCode());
		// entity.setState(dto.getState());
		entity.setCountry(dto.getCountry());
		entity.setLatitude(dto.getLatitude());
		entity.setLongitude(dto.getLongitude());
		entity.setDeliveryInstructions(dto.getDeliveryInstructions());
		entity.setLoadingDockExists(dto.getLoadingDockExists());
		entity.setLastUpdateDate(dto.getLastUpdateDate());
		entity.setLastUpdatedBy(dto.getLastUpdatedBy());
		entity.setStatus(dto.getStatus());
		entity.setPalletRackingFlag(dto.getPalletRackingFlag());
		entity.setStandardFreezerFlag(dto.getStandardFreezerFlag());
		entity.setHeatingFlag(dto.getHeatingFlag());
		entity.setCoolingFlag(dto.getCoolingFlag());
		entity.setSiteNumber(dto.getSiteNumber());

		// Nested: cvRequestor
		if (dto.getRequestorId() != null) {
			CvRequestors requestor = requestorsRepository.findById(dto.getRequestorId()).orElse(null);
			entity.setRequestor(requestor);
		}

		entity.setOrgId(dto.getOrgId());

		// Nested: wmsProvince
		if (dto.getProvinceId() != null) {
			WmsProvinces province = provinceRepository.findById(dto.getProvinceId()).orElse(null);
			entity.setProvince(province);
		}

		return entity;
	}

	/**
	 * Map a WmsDeliverySite entity to a DeliverySiteDTO. Populates contacts,
	 * attachments, requestor, and province information.
	 *
	 * @param entity
	 *            the WmsDeliverySite entity to convert
	 * @param contacts
	 *            a list of contacts to include (optional)
	 * @param attachments
	 *            a list of attachments to include (optional)
	 * @return the corresponding DeliverySiteDTO
	 */
	private DeliverySiteDTO fromEntity(WmsDeliverySite entity, List<WmsDeliverySiteContact> contacts,
			List<WmsDeliverySiteAttachment> attachments) {
		if (entity == null) {
			return null;
		}

		List<DeliverySiteAttachmentDTO> attachmentDTOs = new ArrayList<>();
		if (attachments != null && !attachments.isEmpty()) {
			attachmentDTOs = attachments.stream()
					.map(attachment -> DeliverySiteAttachmentDTO.builder().attachmentId(attachment.getAttachmentId())
							.fileContent(null).mimeType(attachment.getMimeType())
							.characterSet(attachment.getCharacterSet()).fileName(attachment.getFileName())
							.fileSize(attachment.getFileSize()).notes(attachment.getNotes())
							.creationDate(attachment.getCreationDate()).createdBy(attachment.getCreatedBy())
							.lastUpdateDate(attachment.getLastUpdateDate()).lastUpdatedBy(attachment.getLastUpdatedBy())
							.build())
					.collect(Collectors.toList());
		}

		return DeliverySiteDTO.builder().deliverySiteId(entity.getDeliverySiteId())
				.deliverySiteNameEng(entity.getDeliverySiteNameEng())
				.deliverySiteNameFrc(entity.getDeliverySiteNameFrc()).activityEndDate(entity.getActivityEndDate())
				.ultraLowFlag(entity.getUltraLowFlag()).delFacilityFlag(entity.getDelFacilityFlag())
				.delFacilityNumber(entity.getDelFacilityNumber()).address(entity.getAddress())
				.address2(entity.getAddress2()).city(entity.getCity()).postalCode(entity.getPostalCode())
				.state(entity.getState()).country(entity.getCountry()).latitude(entity.getLatitude())
				.longitude(entity.getLongitude()).deliveryInstructions(entity.getDeliveryInstructions())
				.loadingDockExists(entity.getLoadingDockExists()).creationDate(entity.getCreationDate())
				.createdBy(entity.getCreatedBy()).lastUpdateDate(entity.getLastUpdateDate())
				.lastUpdatedBy(entity.getLastUpdatedBy()).status(entity.getStatus())
				.palletRackingFlag(entity.getPalletRackingFlag()).standardFreezerFlag(entity.getStandardFreezerFlag())
				.heatingFlag(entity.getHeatingFlag()).coolingFlag(
						entity.getCoolingFlag())
				.siteNumber(entity.getSiteNumber())
				.requestor(
						entity.getRequestor() != null
								? RequestorsDTO.builder()
										.requestorId(entity.getRequestor().getRequestorId() != null
												? entity.getRequestor().getRequestorId().toString()
												: null)
										.build()
								: null)
				.orgId(entity.getOrgId())
				.province(entity.getProvince() != null
						? ProvincesDTO.builder().provinceId(entity.getProvince().getProvinceId())
								.provinceNameEng(entity.getProvince().getProvinceNameEng())
								.provinceNameFrc(entity.getProvince().getProvinceNameFrc())
								.provinceShortNameEng(entity.getProvince().getProvinceShortNameEng())
								.provinceShortNameFrc(entity.getProvince().getProvinceShortNameFrc()).build()
						: null)
				.contacts(contacts == null
						? new ArrayList<>()
						: contacts.stream()
								.map(c -> DeliverySiteContactDTO.builder()
										.deliverySiteContactId(c.getDeliverySiteContactId())
										.activityEndDate(c.getActivityEndDate()).contactName(c.getContactName())
										.createdBy(c.getCreatedBy()).creationDate(c.getCreationDate())
										.emailAddress(c.getEmailAddress()).extension(c.getExtension())
										.lastUpdateDate(c.getLastUpdateDate()).lastUpdatedBy(c.getLastUpdatedBy())
										.phoneNumber(c.getPhoneNumber()).primaryFlag(c.getPrimaryFlag()).build())
								.collect(Collectors.toList()))
				.attachments(attachmentDTOs).build();
	}
}
