package ca.gc.hc.sdp.api.service;

import static ca.gc.hc.sdp.common.constants.CommonConstants.FIELD_SUBMISSION_DATE;

import ca.gc.hc.sdp.api.constants.ApiConstants;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import ca.gc.hc.sdp.api.repository.CvRepositorySpecification;
import ca.gc.hc.sdp.api.repository.ICvStopshipRequestsVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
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
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CvStopshipRequestsVService extends BaseService implements ICvStopshipRequestsVService {

	@PersistenceContext
	EntityManager entityManager;
	@Autowired
	private ICvStopshipRequestsVRepository iCvStopshipRequestsVRepository;

	@Autowired
	public CvRepositorySpecification cvRepositorySpecification;

	@Override
	public ArrayList<CvStopshipRequestsV> findAllStopshipRequestsByRequestorId(Long requestorId) {
		return (ArrayList<CvStopshipRequestsV>) iCvStopshipRequestsVRepository
				.findStopshipRequestsByRequestorId(requestorId);
	}

	@Override
	public long countAllByRequestorId(Long requestorId) {
		return iCvStopshipRequestsVRepository.countByRequestorId(requestorId);

	}

	@Override
	public Page<CvStopshipRequestsV> findAllStopshipRequestsByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Date startDate, Date endDate, Boolean findAll, Map<String, String> requestParams,
			String language) {
		List<Order> orders = new ArrayList<Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForStopshipRequests(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForStopshipRequests(sortArray[0], sortArray[1], language));
			}

		} else {
			if (CommonConstants.FRENCH.equals(language)) {
				orders.add(new Order(Sort.Direction.ASC, CommonConstants.FIELD_REQUEST_STATUS_FRC));
			} else {
				orders.add(new Order(Sort.Direction.ASC, CommonConstants.FIELD_REQUEST_STATUS_ENG));
			}

		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvStopshipRequestsV cvStopshipRequestsV = new CvStopshipRequestsV();
		cvStopshipRequestsV.setRequestorId(requestorId);

		String requestStatus = requestParams.get(CommonConstants.FIELD_REQUEST_STATUS);
		if (requestStatus != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvStopshipRequestsV.setRequestStatusFrc(requestStatus);
			} else {
				cvStopshipRequestsV.setRequestStatusEng(requestStatus);
			}

		}

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);

		if (productType != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvStopshipRequestsV.setProductTypeFrc(productType);
			} else {
				cvStopshipRequestsV.setProductTypeEng(productType);
			}

		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvStopshipRequestsV.setProductCategoryFrc(productCategory);
			} else {
				cvStopshipRequestsV.setProductCategoryEng(productCategory);
			}

		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvStopshipRequestsV.setSizeFrc(size);
			} else {
				cvStopshipRequestsV.setSizeEng(size);
			}

		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvStopshipRequestsV.setSupplierFrc(supplier);
			} else {
				cvStopshipRequestsV.setSupplierEng(supplier);
			}

		}
		Example<CvStopshipRequestsV> exCvStopshipRequestsV = null;

		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		if (searchBy != null) {
			if (this.isValidDate(searchBy)) {
				searchBy = this.trimDate(searchBy);
			}
			if (CommonConstants.FRENCH.equals(language)) {

				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_FRC,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvStopshipRequestsV.setSearchStringFrc(searchBy);
				exCvStopshipRequestsV = Example.of(cvStopshipRequestsV, matcher);

			} else {
				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_ENG,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvStopshipRequestsV.setSearchStringEng(searchBy);
				exCvStopshipRequestsV = Example.of(cvStopshipRequestsV, matcher);
			}

		} else {
			exCvStopshipRequestsV = Example.of(cvStopshipRequestsV);
		}
		Specification<CvStopshipRequestsV> spec = null;
		if (findAll != null && findAll)
			spec = (Specification<CvStopshipRequestsV>) cvRepositorySpecification.findAllBetweenDates(startDate,
					endDate, FIELD_SUBMISSION_DATE, exCvStopshipRequestsV);
		else
			spec = cvRepositorySpecification.getStopShipSpecFromDatesAndExample(startDate, endDate,
					exCvStopshipRequestsV);

		return iCvStopshipRequestsVRepository.findAll(spec, pageable);
	}

	private Order getOrderForStopshipRequests(String field, String direction, String language) {
		Order order = null;
		if (CommonConstants.FIELD_REQUEST_STATUS.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_REQUEST_STATUS_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_REQUEST_STATUS_ENG);
			}

		} else if (CommonConstants.FIELD_PRODUCT_TYPE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_ENG);
			}

		} else if (CommonConstants.FIELD_PRODUCT_CATEGORY.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_CATEGORY_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_CATEGORY_ENG);
			}

		} else if (CommonConstants.FIELD_SIZE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SIZE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SIZE_ENG);
			}

		} else if (CommonConstants.FIELD_QUALITY.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_QUALITY_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_QUALITY_ENG);
			}

		} else if (CommonConstants.FIELD_SUPPLIER.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SUPPLIER_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SUPPLIER_ENG);
			}

		} else if (CommonConstants.FIELD_PRODUCT_ATTRIBUTE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_ATTRIBUTE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ENG);
			}

		} else if (CommonConstants.FIELD_MANUFACTURER.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_MANUFACTURER_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_MANUFACTURER_ENG);
			}

		} else {
			order = new Order(BaseService.getSortDirection(direction), field);
		}
		return order;
	}

	@Override
	public StopShipmentsFieldsDTO findDistinctFields(Long requestorId, Map<String, String> requestParams,
			String language) {

		List<String> requestStatuses = new ArrayList<>();
		List<String> productTypes = new ArrayList<>();
		List<String> productCategories = new ArrayList<>();
		List<String> sizes = new ArrayList<>();
		List<String> suppliers = new ArrayList<>();
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<String> query = criteriaBuilder.createQuery(String.class);

		Root<CvStopshipRequestsV> cvStopshipRequestsV = query.from(CvStopshipRequestsV.class);
		List<Predicate> predicateList = new ArrayList<Predicate>();
		Predicate predicateRequestId = criteriaBuilder
				.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUESTOR_ID), requestorId);
		predicateList.add(predicateRequestId);

		String shipmentStatus = requestParams.get(CommonConstants.FIELD_REQUEST_STATUS);
		if (shipmentStatus != null) {
			Predicate predicateShipmentStatus = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateShipmentStatus = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_FRC), shipmentStatus);
			} else {
				predicateShipmentStatus = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_ENG), shipmentStatus);
			}
			predicateList.add(predicateShipmentStatus);
			requestStatuses.add(shipmentStatus);
		}

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);

		if (productType != null) {
			Predicate predicateProductType = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductType = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC), productType);
			} else {
				predicateProductType = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG), productType);
			}
			predicateList.add(predicateProductType);
			productTypes.add(productType);
		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			Predicate predicateProductCategory = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductCategory = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC), productCategory);
			} else {
				predicateProductCategory = criteriaBuilder
						.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG), productCategory);
			}
			predicateList.add(predicateProductCategory);
			productCategories.add(productCategory);
		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			Predicate predicateSize = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSize = criteriaBuilder.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_FRC), size);
			} else {
				predicateSize = criteriaBuilder.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_ENG), size);
			}
			predicateList.add(predicateSize);
			sizes.add(size);
		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			Predicate predicateSupplier = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSupplier = criteriaBuilder.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_FRC),
						supplier);
			} else {
				predicateSupplier = criteriaBuilder.equal(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_ENG),
						supplier);
			}
			predicateList.add(predicateSupplier);
			suppliers.add(supplier);
		}

		Predicate[] predicateArray = new Predicate[predicateList.size()];
		predicateArray = predicateList.toArray(predicateArray);
		Predicate allPredicates = criteriaBuilder.and(predicateArray);
		query.where(allPredicates);

		if (shipmentStatus == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_FRC)).distinct(true).orderBy(
						criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_FRC)));
			} else {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_ENG)).distinct(true).orderBy(
						criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_REQUEST_STATUS_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			requestStatuses = removeNullValues(typedQuery.getResultList());
		}

		if (productType == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)));
			} else {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productTypes = removeNullValues(typedQuery.getResultList());
		}

		if (productCategory == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)).distinct(true)
						.orderBy(criteriaBuilder
								.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)));
			} else {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)).distinct(true)
						.orderBy(criteriaBuilder
								.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productCategories = removeNullValues(typedQuery.getResultList());

		}

		if (size == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_FRC)));
			} else {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_SIZE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			sizes = removeNullValues(typedQuery.getResultList());

		}

		if (supplier == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_FRC)));
			} else {
				query.select(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvStopshipRequestsV.get(CommonConstants.FIELD_SUPPLIER_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			suppliers = removeNullValues(typedQuery.getResultList());

		}

		StopShipmentsFieldsDTO stopShipmentRequestFieldsDTO = new StopShipmentsFieldsDTO(requestStatuses, productTypes,
				productCategories, sizes, suppliers);
		return stopShipmentRequestFieldsDTO;

	}

	@Override
	public ResponseEntity<?> getStopshipRequestsResponse(ArrayList<CvStopshipRequestsV> cvStopshipRequestsVS,
			String language) {
		PageResultDTO pageResultDTO = new PageResultDTO();
		ArrayList<StopShipRequestsDTO> stopShipRequestsDTOs = convertEntityToStopshipRequestsDTOs(cvStopshipRequestsVS,
				language);
		pageResultDTO.setData(stopShipRequestsDTOs);
		return new ResponseEntity<PageResultDTO>(pageResultDTO, HttpStatus.OK);
	}

	@Override
	public ArrayList<StopShipRequestsDTO> convertEntityToStopshipRequestsDTOs(
			ArrayList<CvStopshipRequestsV> cvStopshipRequestsVS, String language) {
		ArrayList<StopShipRequestsDTO> stopShipRequestsDTOs = new ArrayList<>();
		for (CvStopshipRequestsV cvStopshipRequestsV : cvStopshipRequestsVS) {
			StopShipRequestsDTO stopShipRequestsDTO = new StopShipRequestsDTO();
			ProductDTO productDTO = new ProductDTO();
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipRequestsDTO.setFptName(cvStopshipRequestsV.getRequestorFrc());
				stopShipRequestsDTO.setRequestStatus(cvStopshipRequestsV.getRequestStatusFrc());
				productDTO.setProductType(cvStopshipRequestsV.getProductTypeFrc());
				productDTO.setProductCategory(cvStopshipRequestsV.getProductCategoryFrc());
				productDTO.setSize(cvStopshipRequestsV.getSizeFrc());
				productDTO.setQuality(cvStopshipRequestsV.getQualityFrc());
				stopShipRequestsDTO.setSupplier(cvStopshipRequestsV.getSupplierFrc());
				productDTO.setManufacturer(cvStopshipRequestsV.getManufacturerFrc());
				productDTO.setAttribute(cvStopshipRequestsV.getProductAttributeFrc());
			} else {
				stopShipRequestsDTO.setFptName(cvStopshipRequestsV.getRequestorEng());
				stopShipRequestsDTO.setRequestStatus(cvStopshipRequestsV.getRequestStatusEng());
				productDTO.setProductType(cvStopshipRequestsV.getProductTypeEng());
				productDTO.setProductCategory(cvStopshipRequestsV.getProductCategoryEng());
				productDTO.setSize(cvStopshipRequestsV.getSizeEng());
				productDTO.setQuality(cvStopshipRequestsV.getQualityEng());
				stopShipRequestsDTO.setSupplier(cvStopshipRequestsV.getSupplierEng());
				productDTO.setManufacturer(cvStopshipRequestsV.getManufacturerEng());
				productDTO.setAttribute(cvStopshipRequestsV.getProductAttributeEng());
			}
			productDTO.setModelNumber(cvStopshipRequestsV.getModel());
			if (cvStopshipRequestsV.getSubmissionDate() != null) {
				stopShipRequestsDTO.setSubmissionDate(
						CommonConstants.dateFormatter.format(cvStopshipRequestsV.getSubmissionDate()));
			}
			stopShipRequestsDTO.setSubmittedBy(cvStopshipRequestsV.getSubmittedBy());
			if (cvStopshipRequestsV.getCancellationDate() != null) {
				stopShipRequestsDTO.setCancellationDate(
						CommonConstants.dateFormatter.format(cvStopshipRequestsV.getCancellationDate()));
			}
			stopShipRequestsDTO.setSubmissionNumber(cvStopshipRequestsV.getSubmissionNumber());
			stopShipRequestsDTO.setProductDTO(productDTO);
			stopShipRequestsDTOs.add(stopShipRequestsDTO);
		}
		return stopShipRequestsDTOs;
	}
}
