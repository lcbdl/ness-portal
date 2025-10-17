package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.constants.ApiConstants;
import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;
import ca.gc.hc.sdp.api.entity.CvMasterListAttachments;
import ca.gc.hc.sdp.api.repository.ICvCurrentAllocationsVRepository;
import ca.gc.hc.sdp.api.repository.ICvMasterListAttachmentsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.*;
import ca.gc.hc.sdp.common.util.BinaryArrayGsonUtil;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.ExampleMatcher;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CvCurrentAllocationsVService extends BaseService implements ICvCurrentAllocationsVService {

	@PersistenceContext
	EntityManager entityManager;
	@Autowired
	private ICvCurrentAllocationsVRepository iCvCurrentAllocationsVRepository;

	@Autowired
	private ICvMasterListAttachmentsRepository iCvMasterListAttachmentsRepository;

	protected static Boolean convertYesNoToBoolean(String str) {
		if (str == null) {
			return null;
		} else if ("y".equalsIgnoreCase(str)) {
			return true;
		} else {
			return false;
		}
	}

	@Override
	public ArrayList<CvCurrentAllocationsV> findAllCurrentAllocationsByRequestorId() {
		return (ArrayList<CvCurrentAllocationsV>) iCvCurrentAllocationsVRepository.findAllCurrentAllocationsV();

	}

	@Override
	public long countAll() {
		return iCvCurrentAllocationsVRepository.count();

	}

	@Override
	public Page<CvCurrentAllocationsV> findAllCurrentAllocationsByRequestorId(int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language) {
		List<Order> orders = new ArrayList<Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForCurrentAllocation(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForCurrentAllocation(sortArray[0], sortArray[1], language));
			}

		} else {
			orders.add(new Order(Sort.Direction.DESC, CommonConstants.FIELD_STATUS));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvCurrentAllocationsV cvCurrentAllocationsV = new CvCurrentAllocationsV();

		String status = requestParams.get(CommonConstants.FIELD_STATUS);
		if (status != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvCurrentAllocationsV.setStatusFrc(status);
			} else {
				cvCurrentAllocationsV.setStatusEng(status);
			}
		}

		String model = requestParams.get(CommonConstants.FIELD_MODEL);
		if (model != null) {
			cvCurrentAllocationsV.setModel(model);
		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvCurrentAllocationsV.setProductCategoryFrc(productCategory);
			} else {
				cvCurrentAllocationsV.setProductCategoryEng(productCategory);
			}

		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvCurrentAllocationsV.setSizeFrc(size);
			} else {
				cvCurrentAllocationsV.setSizeEng(size);
			}

		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvCurrentAllocationsV.setSupplierFrc(supplier);
			} else {
				cvCurrentAllocationsV.setSupplierEng(supplier);
			}

		}

		Example<CvCurrentAllocationsV> exCvCurrentAllocationsV = null;
		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		if (searchBy != null) {

			if (CommonConstants.FRENCH.equals(language)) {

				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_FRC,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvCurrentAllocationsV.setSearchStringFrc(searchBy);
				exCvCurrentAllocationsV = Example.of(cvCurrentAllocationsV, matcher);

			} else {
				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_ENG,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvCurrentAllocationsV.setSearchStringEng(searchBy);
				exCvCurrentAllocationsV = Example.of(cvCurrentAllocationsV, matcher);
			}

		} else {
			exCvCurrentAllocationsV = Example.of(cvCurrentAllocationsV);
		}

		return iCvCurrentAllocationsVRepository.findAll(exCvCurrentAllocationsV, pageable);

	}

	private Order getOrderForCurrentAllocation(String field, String direction, String language) {
		Order order = null;

		if (CommonConstants.FIELD_PRODUCT_CATEGORY.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_CATEGORY_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_CATEGORY_ENG);
			}

		} else if (CommonConstants.FIELD_SUPPLIER.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SUPPLIER_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SUPPLIER_ENG);
			}

		} else if (CommonConstants.FIELD_SIZE.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SIZE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SIZE_ENG);
			}

		} else if (CommonConstants.FIELD_QUALITY.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_QUALITY_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_QUALITY_ENG);
			}

		} else if (CommonConstants.FIELD_STATUS.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_STATUS__FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_STATUS_ENG);
			}
		} else if (CommonConstants.FIELD_PRODUCT_DESCRIPTION.equals(field)) {
			if (CommonConstants.FRENCH.equals(language)) {
				order = new Order(BaseService.getSortDirection(direction),
						CommonConstants.FIELD_PRODUCT_DESCRIPTION_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction),
						CommonConstants.FIELD_PRODUCT_DESCRIPTION_ENG);
			}
		} else {
			order = new Order(BaseService.getSortDirection(direction), field);
		}
		return order;
	}

	@Override
	public CurrentAllocationsFieldsDTO findDistinctFields(Map<String, String> requestParams, String language) {

		List<String> statuses = new ArrayList<>();
		List<String> models = new ArrayList<>();
		List<String> productCategories = new ArrayList<>();
		List<String> sizes = new ArrayList<>();
		List<String> suppliers = new ArrayList<>();
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<String> query = criteriaBuilder.createQuery(String.class);

		Root<CvCurrentAllocationsV> cvProductShipmentsV = query.from(CvCurrentAllocationsV.class);
		List<Predicate> predicateList = new ArrayList<Predicate>();

		String status = requestParams.get(CommonConstants.FIELD_STATUS);
		if (status != null) {
			Predicate predicateStatus = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateStatus = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS__FRC),
						status);
			} else {
				predicateStatus = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS_ENG),
						status);
			}
			predicateList.add(predicateStatus);
			statuses.add(status);
		}

		String model = requestParams.get(CommonConstants.FIELD_MODEL);
		if (model != null) {
			Predicate predicateModel = null;
			predicateModel = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_MODEL), model);
			predicateList.add(predicateModel);
			models.add(model);
		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			Predicate predicateProductCategory = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductCategory = criteriaBuilder
						.equal(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC), productCategory);
			} else {
				predicateProductCategory = criteriaBuilder
						.equal(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG), productCategory);
			}
			predicateList.add(predicateProductCategory);
			productCategories.add(productCategory);
		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			Predicate predicateSize = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSize = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_FRC), size);
			} else {
				predicateSize = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_ENG), size);
			}
			predicateList.add(predicateSize);
			sizes.add(size);
		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			Predicate predicateSupplier = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSupplier = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC),
						supplier);
			} else {
				predicateSupplier = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG),
						supplier);
			}
			predicateList.add(predicateSupplier);
			suppliers.add(supplier);
		}

		Predicate[] predicateArray = new Predicate[predicateList.size()];
		predicateArray = predicateList.toArray(predicateArray);
		Predicate allPredicates = criteriaBuilder.and(predicateArray);
		query.where(allPredicates);

		if (status == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS__FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS__FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_STATUS_ENG)));
			}

			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			statuses = removeNullValues(typedQuery.getResultList());
		}

		if (model == null) {
			query.select(cvProductShipmentsV.get(CommonConstants.FIELD_MODEL)).distinct(true)
					.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_MODEL)));
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			models = removeNullValues(typedQuery.getResultList());
		}

		if (productCategory == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)).distinct(true)
						.orderBy(criteriaBuilder
								.asc(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)).distinct(true)
						.orderBy(criteriaBuilder
								.asc(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productCategories = removeNullValues(typedQuery.getResultList());

		}

		if (size == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_SIZE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			sizes = removeNullValues(typedQuery.getResultList());

		}

		if (supplier == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			suppliers = removeNullValues(typedQuery.getResultList());

		}

		CurrentAllocationsFieldsDTO currentAllocationsFieldsDTO = new CurrentAllocationsFieldsDTO(statuses, models,
				productCategories, sizes, suppliers);
		return currentAllocationsFieldsDTO;

	}

	@Override
	public ResponseEntity<?> getCurrentAllocationsResponse(ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsVS,
			String language) {
		PageResultDTO pageResultDTO = new PageResultDTO();
		ArrayList<CurrentAllocationsDTO> currentAllocationsDTOs = convertEntityToCurrentAllocationsDTOs(
				cvCurrentAllocationsVS, language);
		pageResultDTO.setData(currentAllocationsDTOs);
		return new ResponseEntity<PageResultDTO>(pageResultDTO, HttpStatus.OK);
	}

	@Override
	public ArrayList<CurrentAllocationsDTO> convertEntityToCurrentAllocationsDTOs(
			ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsVS, String language) {
		ArrayList<CurrentAllocationsDTO> currentAllocatinDTOs = new ArrayList<>();
		for (CvCurrentAllocationsV cvCurrentAllocationsV : cvCurrentAllocationsVS) {
			CurrentAllocationsDTO currentAllocationsDTO = new CurrentAllocationsDTO();
			if (language == null) {
				language = CommonConstants.ENGLISH;
			}
			Locale locale = new Locale(language, "CA");
			if (cvCurrentAllocationsV.getMasterListId() != null) {
				currentAllocationsDTO
						.setMasterListId(BaseService.formatNumber(locale, cvCurrentAllocationsV.getMasterListId()));
			}
			currentAllocationsDTO.setHighPriorityItem(
					CvCurrentAllocationsVService.convertYesNoToBoolean(cvCurrentAllocationsV.getHighPriorityItem()));

			currentAllocationsDTO.setInPhacPossession(
					CvCurrentAllocationsVService.convertYesNoToBoolean(cvCurrentAllocationsV.getInPhacPossession()));
			currentAllocationsDTO.setManufacturerSpecSheetAvailable(CvCurrentAllocationsVService
					.convertYesNoToBoolean(cvCurrentAllocationsV.getManufacturerSpecFlag()));
			currentAllocationsDTO.setManufacturerSpecSheetAvailable(CvCurrentAllocationsVService
					.convertYesNoToBoolean(cvCurrentAllocationsV.getManufacturerSpecFlag()));
			currentAllocationsDTO.setVaccineSupplies(cvCurrentAllocationsV.getVaccineSupplies());
			currentAllocationsDTO.setManufacturerSpecSheetLink(cvCurrentAllocationsV.getManufacturerSpecLink());
			currentAllocationsDTO.setPhacProductInfoSheet(CvCurrentAllocationsVService
					.convertYesNoToBoolean(cvCurrentAllocationsV.getPhacProductSheetFlag()));
			currentAllocationsDTO.setInPhacPossession(
					CvCurrentAllocationsVService.convertYesNoToBoolean(cvCurrentAllocationsV.getInPhacPossession()));
			currentAllocationsDTO.setUploadedBy(cvCurrentAllocationsV.getUploadedBy());
			currentAllocationsDTO.setUploadedDate(cvCurrentAllocationsV.getUploadedDate() != null
					? CommonConstants.dateFormatter.format(cvCurrentAllocationsV.getUploadedDate())
					: null);

			currentAllocationsDTO.setStatusUpdateDate(cvCurrentAllocationsV.getStatusUpdateDate() != null
					? CommonConstants.dateFormatter.format(cvCurrentAllocationsV.getStatusUpdateDate())
					: null);
			ProductDTO productDTO = new ProductDTO();
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				currentAllocationsDTO.setSupplier(cvCurrentAllocationsV.getSupplierFrc());
				productDTO.setProductCategory(cvCurrentAllocationsV.getProductCategoryFrc());
				productDTO.setSize(cvCurrentAllocationsV.getSizeFrc());
				productDTO.setQuality(cvCurrentAllocationsV.getQualityFrc());
				productDTO.setAttribute(cvCurrentAllocationsV.getAttributesFrc());
				currentAllocationsDTO.setStatus(cvCurrentAllocationsV.getStatusFrc());
				productDTO.setProductDescription(cvCurrentAllocationsV.getProductDescriptionFrc());
			} else {
				currentAllocationsDTO.setSupplier(cvCurrentAllocationsV.getSupplierEng());
				productDTO.setProductCategory(cvCurrentAllocationsV.getProductCategoryEng());
				productDTO.setSize(cvCurrentAllocationsV.getSizeEng());
				productDTO.setQuality(cvCurrentAllocationsV.getQualityEng());
				productDTO.setAttribute(cvCurrentAllocationsV.getAttributesEng());
				currentAllocationsDTO.setStatus(cvCurrentAllocationsV.getStatusEng());
				productDTO.setProductDescription(cvCurrentAllocationsV.getProductDescriptionEng());
			}

			productDTO.setModelNumber(cvCurrentAllocationsV.getModel());

			currentAllocationsDTO.setProductDTO(productDTO);
			List<CvMasterListAttachments> cvMasterListAttachmentsList = iCvMasterListAttachmentsRepository
					.findAllExceptFileByMasterListId(cvCurrentAllocationsV.getMasterListId());
			if (cvMasterListAttachmentsList != null && cvMasterListAttachmentsList.size() > 0) {
				List<MasterListAttachmentsDTO> masterListAttachmentsDTOList = new ArrayList<MasterListAttachmentsDTO>();
				for (CvMasterListAttachments cvMasterListAttachments : cvMasterListAttachmentsList) {
					MasterListAttachmentsDTO masterListAttachmentsDTO = new MasterListAttachmentsDTO();
					masterListAttachmentsDTO.setAttachmentId(cvMasterListAttachments.getAttachmentId());
					masterListAttachmentsDTO.setFileName(cvMasterListAttachments.getFileName());
					masterListAttachmentsDTO.setFileSize(cvMasterListAttachments.getFileSize());
					masterListAttachmentsDTO.setFileType(cvMasterListAttachments.getFileType());
					masterListAttachmentsDTO.setMimeType(cvMasterListAttachments.getMimeType());
					if (CommonConstants.FRENCH.equals(language)) {
						masterListAttachmentsDTO.setLabel(cvMasterListAttachments.getLabelFrc());
						masterListAttachmentsDTO.setDescription(cvMasterListAttachments.getDescriptionFrc());

					} else {
						masterListAttachmentsDTO.setLabel(cvMasterListAttachments.getLabelEng());
						masterListAttachmentsDTO.setDescription(cvMasterListAttachments.getDescriptionEng());

					}
					masterListAttachmentsDTOList.add(masterListAttachmentsDTO);

				}
				currentAllocationsDTO.setMasterListAttachments(masterListAttachmentsDTOList);
			}
			currentAllocatinDTOs.add(currentAllocationsDTO);
		}
		return currentAllocatinDTOs;
	}

	@Override
	public MasterListAttachmentsDTO getAttachment(Long attachmentId, String language) {
		Optional<CvMasterListAttachments> cvMasterListAttachmentsOpt = iCvMasterListAttachmentsRepository
				.findById(attachmentId);
		MasterListAttachmentsDTO masterListAttachmentsDTO = null;
		if (cvMasterListAttachmentsOpt.isPresent()) {
			CvMasterListAttachments cvMasterListAttachments = cvMasterListAttachmentsOpt.get();
			masterListAttachmentsDTO = new MasterListAttachmentsDTO();
			masterListAttachmentsDTO.setAttachmentId(cvMasterListAttachments.getAttachmentId());
			masterListAttachmentsDTO.setFileName(cvMasterListAttachments.getFileName());
			masterListAttachmentsDTO.setFileSize(cvMasterListAttachments.getFileSize());
			masterListAttachmentsDTO.setFileType(cvMasterListAttachments.getFileType());
			masterListAttachmentsDTO.setMimeType(cvMasterListAttachments.getMimeType());
			if (CommonConstants.FRENCH.equals(language)) {
				masterListAttachmentsDTO.setLabel(cvMasterListAttachments.getLabelFrc());
				masterListAttachmentsDTO.setDescription(cvMasterListAttachments.getDescriptionFrc());

			} else {
				masterListAttachmentsDTO.setLabel(cvMasterListAttachments.getLabelEng());
				masterListAttachmentsDTO.setDescription(cvMasterListAttachments.getDescriptionEng());

			}
			masterListAttachmentsDTO
					.setAttachmentFile(BinaryArrayGsonUtil.gson.toJson(cvMasterListAttachments.getAttachmentFile()));
		}
		return masterListAttachmentsDTO;
	}
}
