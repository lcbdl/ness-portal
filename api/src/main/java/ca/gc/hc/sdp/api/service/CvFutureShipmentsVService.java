package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.constants.ApiConstants;
import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;
import ca.gc.hc.sdp.api.repository.ICvFutureShipmentsVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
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
public class CvFutureShipmentsVService extends BaseService implements ICvFutureShipmentsVService {

	@PersistenceContext
	EntityManager entityManager;
	@Autowired
	private ICvFutureShipmentsVRepository iCvFutureShipmentsVRepository;

	@Override
	public ArrayList<CvFutureShipmentsV> findAllFutureShipmentsByRequestorId(Long requestorId) {
		return (ArrayList<CvFutureShipmentsV>) iCvFutureShipmentsVRepository
				.findFutureShipmentsByRequestorId(requestorId);
	}

	@Override
	public long countAllByRequestorId(Long requestorId) {
		return iCvFutureShipmentsVRepository.countByRequestorId(requestorId);

	}

	@Override
	public Page<CvFutureShipmentsV> findAllFutureShipmentsByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language) {
		List<Order> orders = new ArrayList<Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForFutureShipments(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForFutureShipments(sortArray[0], sortArray[1], language));
			}

		} else {
			orders.add(new Order(Sort.Direction.DESC, CommonConstants.FIELD_WEEK_OF_EXPECTED_SHIP_DATE));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvFutureShipmentsV cvFutureShipmentsV = new CvFutureShipmentsV();
		cvFutureShipmentsV.setRequestorId(requestorId);
		String shipmentStatus = requestParams.get(CommonConstants.FIELD_SHIPMENT_STATUS);
		if (shipmentStatus != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvFutureShipmentsV.setShipmentStatusFrc(shipmentStatus);
			} else {
				cvFutureShipmentsV.setShipmentStatusEng(shipmentStatus);
			}

		}

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);

		if (productType != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvFutureShipmentsV.setProductTypeFrc(productType);
			} else {
				cvFutureShipmentsV.setProductTypeEng(productType);
			}

		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvFutureShipmentsV.setProductCategoryFrc(productCategory);
			} else {
				cvFutureShipmentsV.setProductCategoryEng(productCategory);
			}

		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvFutureShipmentsV.setSizeFrc(size);
			} else {
				cvFutureShipmentsV.setSizeEng(size);
			}

		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvFutureShipmentsV.setSupplierFrc(supplier);
			} else {
				cvFutureShipmentsV.setSupplierEng(supplier);
			}

		}
		Example<CvFutureShipmentsV> exCvFutureShipmentsV = null;
		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		if (searchBy != null) {
			if (this.isValidDate(searchBy)) {
				searchBy = this.trimDate(searchBy);
			}
			if (CommonConstants.FRENCH.equals(language)) {

				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_FRC,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvFutureShipmentsV.setSearchStringFrc(searchBy);
				exCvFutureShipmentsV = Example.of(cvFutureShipmentsV, matcher);

			} else {
				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_ENG,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvFutureShipmentsV.setSearchStringEng(searchBy);
				exCvFutureShipmentsV = Example.of(cvFutureShipmentsV, matcher);
			}

		} else {
			exCvFutureShipmentsV = Example.of(cvFutureShipmentsV);
		}

		return iCvFutureShipmentsVRepository.findAll(exCvFutureShipmentsV, pageable);

	}

	private Order getOrderForFutureShipments(String field, String direction, String language) {
		Order order = null;
		if (CommonConstants.FIELD_PRODUCT_CATEGORY.equals(field)) {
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

		} else if (CommonConstants.FIELD_SHIPMENT_STATUS.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SHIPMENT_STATUS_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SHIPMENT_STATUS_ENG);
			}

		} else {
			order = new Order(BaseService.getSortDirection(direction), field);
		}
		return order;
	}

	@Override
	public FutureExpectedShippmentFieldsDTO findDistinctFields(Long requestorId, Map<String, String> requestParams,
			String language) {

		List<String> shipmentStatuses = new ArrayList<>();
		List<String> productTypes = new ArrayList<>();
		List<String> productCategories = new ArrayList<>();
		List<String> sizes = new ArrayList<>();
		List<String> suppliers = new ArrayList<>();
		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<String> query = criteriaBuilder.createQuery(String.class);

		Root<CvFutureShipmentsV> cvFutureShipmentsV = query.from(CvFutureShipmentsV.class);
		List<Predicate> predicateList = new ArrayList<Predicate>();
		Predicate predicateRequestId = criteriaBuilder.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_REQUESTOR_ID),
				requestorId);
		predicateList.add(predicateRequestId);

		String shipmentStatus = requestParams.get(CommonConstants.FIELD_SHIPMENT_STATUS);
		if (shipmentStatus != null) {
			Predicate predicateShipmentStatus = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateShipmentStatus = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_FRC), shipmentStatus);
			} else {
				predicateShipmentStatus = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_ENG), shipmentStatus);
			}
			predicateList.add(predicateShipmentStatus);
			shipmentStatuses.add(shipmentStatus);
		}

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);

		if (productType != null) {
			Predicate predicateProductType = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductType = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC), productType);
			} else {
				predicateProductType = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG), productType);
			}
			predicateList.add(predicateProductType);
			productTypes.add(productType);
		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			Predicate predicateProductCategory = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductCategory = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC), productCategory);
			} else {
				predicateProductCategory = criteriaBuilder
						.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG), productCategory);
			}
			predicateList.add(predicateProductCategory);
			productCategories.add(productCategory);
		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			Predicate predicateSize = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSize = criteriaBuilder.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_FRC), size);
			} else {
				predicateSize = criteriaBuilder.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_ENG), size);
			}
			predicateList.add(predicateSize);
			sizes.add(size);
		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			Predicate predicateSupplier = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateSupplier = criteriaBuilder.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC),
						supplier);
			} else {
				predicateSupplier = criteriaBuilder.equal(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG),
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
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_FRC)).distinct(true).orderBy(
						criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_FRC)));
			} else {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_ENG)).distinct(true).orderBy(
						criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SHIPMENT_STATUS_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			shipmentStatuses = removeNullValues(typedQuery.getResultList());
		}

		if (productType == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)));
			} else {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productTypes = removeNullValues(typedQuery.getResultList());
		}

		if (productCategory == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)).distinct(true).orderBy(
						criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_FRC)));
			} else {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)).distinct(true).orderBy(
						criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productCategories = removeNullValues(typedQuery.getResultList());

		}

		if (size == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_FRC)));
			} else {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SIZE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			sizes = removeNullValues(typedQuery.getResultList());

		}

		if (supplier == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_FRC)));
			} else {
				query.select(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvFutureShipmentsV.get(CommonConstants.FIELD_SUPPLIER_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			suppliers = removeNullValues(typedQuery.getResultList());

		}

		FutureExpectedShippmentFieldsDTO futureExpectedShippmentFieldsDTO = new FutureExpectedShippmentFieldsDTO(
				shipmentStatuses, productTypes, productCategories, sizes, suppliers);
		return futureExpectedShippmentFieldsDTO;

	}

	@Override
	public ResponseEntity<?> getFutureShipmentsResponse(ArrayList<CvFutureShipmentsV> cvFutureShipmentsVS,
			String language) {
		PageResultDTO pageResultDTO = new PageResultDTO();
		ArrayList<FutureExpectedShippmentDTO> futureExpectedShippmentDTOS = convertEntityToCvFutureShipmentsDTOs(
				cvFutureShipmentsVS, language);
		pageResultDTO.setData(futureExpectedShippmentDTOS);
		return new ResponseEntity<>(pageResultDTO, HttpStatus.OK);
	}

	@Override
	public ArrayList<FutureExpectedShippmentDTO> convertEntityToCvFutureShipmentsDTOs(
			ArrayList<CvFutureShipmentsV> cvFutureShipmentsVS, String language) {
		ArrayList<FutureExpectedShippmentDTO> futureExpectedShippmentDTOs = new ArrayList<>();
		for (CvFutureShipmentsV cvFutureShipmentsV : cvFutureShipmentsVS) {
			FutureExpectedShippmentDTO futureExpectedShippmentDTO = new FutureExpectedShippmentDTO();
			if (language == null) {
				language = CommonConstants.ENGLISH;
			}
			Locale locale = new Locale(language, "CA");

			futureExpectedShippmentDTO.setRowUId(cvFutureShipmentsV.getRowUid());

			futureExpectedShippmentDTO.setShippedDate(cvFutureShipmentsV.getShippedDate() != null
					? CommonConstants.dateFormatter.format(cvFutureShipmentsV.getShippedDate())
					: null);
			if (cvFutureShipmentsV.getExpectedUnits() != null) {
				futureExpectedShippmentDTO
						.setExpUnits(BaseService.formatNumber(locale, cvFutureShipmentsV.getExpectedUnits()));
			}
			if (cvFutureShipmentsV.getExpectedPallets() != null) {
				futureExpectedShippmentDTO
						.setEstPallets(BaseService.formatNumber(locale, cvFutureShipmentsV.getExpectedPallets()));
			}

			ProductDTO productDTO = new ProductDTO();
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				futureExpectedShippmentDTO.setFptName(cvFutureShipmentsV.getRequestorFrc());
				futureExpectedShippmentDTO.setSupplier(cvFutureShipmentsV.getSupplierFrc());
				futureExpectedShippmentDTO.setShipmentStatus(cvFutureShipmentsV.getShipmentStatusFrc());
				productDTO.setProductType(cvFutureShipmentsV.getProductTypeFrc());
				productDTO.setProductCategory(cvFutureShipmentsV.getProductCategoryFrc());
				productDTO.setSize(cvFutureShipmentsV.getSizeFrc());
				productDTO.setQuality(cvFutureShipmentsV.getQualityFrc());

			} else {
				futureExpectedShippmentDTO.setFptName(cvFutureShipmentsV.getRequestorEng());
				futureExpectedShippmentDTO.setSupplier(cvFutureShipmentsV.getSupplierEng());
				futureExpectedShippmentDTO.setShipmentStatus(cvFutureShipmentsV.getShipmentStatusEng());
				productDTO.setProductCategory(cvFutureShipmentsV.getProductCategoryEng());
				productDTO.setProductType(cvFutureShipmentsV.getProductTypeEng());
				productDTO.setSize(cvFutureShipmentsV.getSizeEng());
				productDTO.setQuality(cvFutureShipmentsV.getQualityEng());

			}

			productDTO.setModelNumber(cvFutureShipmentsV.getModel());

			futureExpectedShippmentDTO.setProductDTO(productDTO);
			futureExpectedShippmentDTOs.add(futureExpectedShippmentDTO);
		}
		return futureExpectedShippmentDTOs;
	}
}
