package ca.gc.hc.sdp.api.service;

import static ca.gc.hc.sdp.common.constants.CommonConstants.FIELD_SHIPPED_DATE;

import ca.gc.hc.sdp.api.constants.ApiConstants;
import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.api.repository.CvRepositorySpecification;
import ca.gc.hc.sdp.api.repository.ICvProductShipmentsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Date;
import java.util.Calendar;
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
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Sort.Order;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CvProductShipmentsVService extends BaseService implements ICvProductShipmentsVService {

	@Autowired
	public ICvProductShipmentsRepository iCvProductShipmentsRepository;

	@Autowired
	public CvRepositorySpecification cvRepositorySpecification;

	@PersistenceContext
	EntityManager entityManager;

	@Override
	public ArrayList<CvProductShipmentsV> findAllProductShipmentByRequestorId(Long requestorId) {
		return (ArrayList<CvProductShipmentsV>) iCvProductShipmentsRepository
				.findProductShipmentsVByRequestorId(requestorId);

	}

	@Override
	public long countAllByRequestorId(Long requestorId) {
		return iCvProductShipmentsRepository.countByPtOgdId(requestorId);

	}

	public Page<CvProductShipmentsV> findAllProductShipmentsByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language) {

		List<Order> orders = new ArrayList<>();
		Date startDate = null;
		Date endDate = null;

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {
				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForProductsShipped(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForProductsShipped(sortArray[0], sortArray[1], language));
			}
		} else {
			orders.add(new Order(Sort.Direction.DESC, CommonConstants.FIELD_SHIPPED_DATE));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);

		String startDateString = requestParams.get("startDate");
		String endDateString = requestParams.get("endDate");

		if (startDateString != null) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			try {
				startDate = dateFormat.parse(startDateString);
			} catch (ParseException e) {

			}
		}

		if (endDateString != null) {
			SimpleDateFormat dateFormat = new SimpleDateFormat("yyyy-MM-dd");
			try {
				endDate = dateFormat.parse(endDateString);
			} catch (ParseException e) {

			}
		}

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);
		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		String quality = requestParams.get(CommonConstants.FIELD_QUALITY);
		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		boolean englishSearch = language.equals("en");

		List<CvProductShipmentsV> query = null;

		if (startDateString == null && endDateString == null) {
			int currentYear = Calendar.getInstance().get(Calendar.YEAR);
			Date defaultDate = new Date(currentYear - 1900, Calendar.JANUARY, 1);
			query = iCvProductShipmentsRepository.filterAfterStart(requestorId, defaultDate, productType,
					productCategory, supplier, size, quality, searchBy);
		} else if (startDateString == null) {
			query = iCvProductShipmentsRepository.filterBeforeEnd(requestorId, endDate, productType, productCategory,
					supplier, size, quality, searchBy, englishSearch);
		} else if (endDateString == null) {
			query = iCvProductShipmentsRepository.filterAfterStart(requestorId, startDate, productType, productCategory,
					supplier, size, quality, searchBy);
		} else {
			query = iCvProductShipmentsRepository.filterBetween(requestorId, startDate, endDate, productType,
					productCategory, supplier, size, quality, searchBy);
		}

		return new PageImpl<>(query, pageable, query.size());
	}

	@Override
	public Page<CvProductShipmentsV> findAllProductShipmentByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Date startDate, Date endDate, Boolean findAll, Map<String, String> requestParams,
			String language) {
		BaseService.log.debug("Service API: findAllProductShipmentByRequestorId");
		List<Order> orders = new ArrayList<Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForProductsShipped(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForProductsShipped(sortArray[0], sortArray[1], language));
			}

		} else {
			orders.add(new Order(Sort.Direction.DESC, CommonConstants.FIELD_SHIPPED_DATE));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvProductShipmentsV cvProductShipmentsV = new CvProductShipmentsV();

		cvProductShipmentsV.setPtOgdId(requestorId);
		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);
		if (productType != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvProductShipmentsV.setProductTypeFrc(productType);
			} else {
				cvProductShipmentsV.setProductTypeEng(productType);
			}

		}

		String productCategory = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY);
		if (productCategory != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvProductShipmentsV.setProductCategoryFrc(productCategory);
			} else {
				cvProductShipmentsV.setProductCategoryEng(productCategory);
			}

		}

		String supplier = requestParams.get(CommonConstants.FIELD_SUPPLIER);
		if (supplier != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvProductShipmentsV.setSupplierFrc(supplier);
			} else {
				cvProductShipmentsV.setSupplierEng(supplier);
			}

		}

		String size = requestParams.get(CommonConstants.FIELD_SIZE);
		if (size != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvProductShipmentsV.setSizeFrc(size);
			} else {
				cvProductShipmentsV.setSizeEng(size);
			}

		}

		String quality = requestParams.get(CommonConstants.FIELD_QUALITY);
		if (quality != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				cvProductShipmentsV.setQualityFrc(quality);
			} else {
				cvProductShipmentsV.setQualityEng(quality);
			}

		}

		Example<CvProductShipmentsV> exCvProductShipmentsV = null;
		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		if (searchBy != null) {
			if (this.isValidDate(searchBy)) {
				searchBy = this.trimDate(searchBy);
			}
			if (CommonConstants.FRENCH.equals(language)) {

				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_FRC,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvProductShipmentsV.setSearchStringFrc(searchBy);
				exCvProductShipmentsV = Example.of(cvProductShipmentsV, matcher);

			} else {
				ExampleMatcher matcher = ExampleMatcher.matching().withMatcher(CommonConstants.FIELD_SEARCH_STRING_ENG,
						ExampleMatcher.GenericPropertyMatchers.contains().ignoreCase());
				cvProductShipmentsV.setSearchStringEng(searchBy);
				exCvProductShipmentsV = Example.of(cvProductShipmentsV, matcher);
			}

		} else {
			exCvProductShipmentsV = Example.of(cvProductShipmentsV);
		}
		Specification<CvProductShipmentsV> spec = null;
		if (findAll != null && findAll)
			spec = (Specification<CvProductShipmentsV>) cvRepositorySpecification.findAllBetweenDates(startDate,
					endDate, FIELD_SHIPPED_DATE, exCvProductShipmentsV);
		else
			spec = cvRepositorySpecification.getProductShippedSpecFromDatesAndExample(startDate, endDate,
					exCvProductShipmentsV);

		return iCvProductShipmentsRepository.findAll(spec, pageable);
	}

	private Order getOrderForProductsShipped(String field, String direction, String language) {
		Order order = null;
		if (CommonConstants.FIELD_PT_OGD.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PT_OGD_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PT_OGD_ENG);
			}

		} else if (CommonConstants.FIELD_PRODUCT_TYPE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_ENG);
			}

		} else if (CommonConstants.FIELD_SOURCE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SOURCE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_SOURCE_ENG);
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
	public ProductShipmentFieldsDTO findDistinctFieldsByRequestorId(Long requestorId, Map<String, String> requestParams,
			String language) {
		List<String> productTypes = new ArrayList<>();
		List<String> productCategories = new ArrayList<>();
		List<String> suppliers = new ArrayList<>();
		List<String> sizes = new ArrayList<>();
		List<String> qualities = new ArrayList<>();

		CriteriaBuilder criteriaBuilder = entityManager.getCriteriaBuilder();
		CriteriaQuery<String> query = criteriaBuilder.createQuery(String.class);

		Root<CvProductShipmentsV> cvProductShipmentsV = query.from(CvProductShipmentsV.class);
		List<Predicate> predicateList = new ArrayList<Predicate>();
		Predicate predicateRequestId = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_PT_OGD_ID),
				requestorId);
		predicateList.add(predicateRequestId);

		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);

		if (productType != null) {
			Predicate predicateProductType = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateProductType = criteriaBuilder
						.equal(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC), productType);
			} else {
				predicateProductType = criteriaBuilder
						.equal(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG), productType);
			}
			predicateList.add(predicateProductType);
			productTypes.add(productType);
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

		String quality = requestParams.get(CommonConstants.FIELD_QUALITY);
		if (quality != null) {
			Predicate predicateQuality = null;
			if (CommonConstants.FRENCH.equals(language)) {
				predicateQuality = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_FRC),
						quality);
			} else {
				predicateQuality = criteriaBuilder.equal(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_ENG),
						quality);
			}
			predicateList.add(predicateQuality);
			qualities.add(quality);
		}

		Predicate[] predicateArray = new Predicate[predicateList.size()];
		predicateArray = predicateList.toArray(predicateArray);
		Predicate allPredicates = criteriaBuilder.and(predicateArray);
		query.where(allPredicates);

		if (productType == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_PRODUCT_TYPE_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			productTypes = removeNullValues(typedQuery.getResultList());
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

		if (quality == null) {
			if (CommonConstants.FRENCH.equals(language)) {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_FRC)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_FRC)));
			} else {
				query.select(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_ENG)).distinct(true)
						.orderBy(criteriaBuilder.asc(cvProductShipmentsV.get(CommonConstants.FIELD_QUALITY_ENG)));
			}
			TypedQuery<String> typedQuery = entityManager.createQuery(query);
			typedQuery.setHint(ApiConstants.STANDARD_QUERY_CACHE_REGION, true);
			qualities = removeNullValues(typedQuery.getResultList());

		}

		ProductShipmentFieldsDTO productShipmentFieldsDTO = new ProductShipmentFieldsDTO(productTypes,
				productCategories, suppliers, sizes, qualities);
		return productShipmentFieldsDTO;

	}

	@Override
	public ResponseEntity<?> getProductShipmentResponse(ArrayList<CvProductShipmentsV> cvProductShipmentsVS,
			String language) {
		PageResultDTO pageResultDTO = new PageResultDTO();
		pageResultDTO.setData(convertEntityToProductShipmentDTOs(cvProductShipmentsVS, language));
		return new ResponseEntity<PageResultDTO>(pageResultDTO, HttpStatus.OK);
	}

	@Override
	public ArrayList<ProductShipmentDTO> convertEntityToProductShipmentDTOs(
			ArrayList<CvProductShipmentsV> cvProductShipmentsVS, String language) {
		ArrayList<ProductShipmentDTO> productShipmentDTOS = new ArrayList<>();
		for (CvProductShipmentsV cvProductShipmentsV : cvProductShipmentsVS) {
			ProductShipmentDTO productShipmentDTO = new ProductShipmentDTO();

			if (cvProductShipmentsV.getShippedDate() != null) {
				productShipmentDTO
						.setShipDate(CommonConstants.dateFormatter.format(cvProductShipmentsV.getShippedDate()));
			}
			if (cvProductShipmentsV.getExpiryDate() != null) {
				productShipmentDTO
						.setExpiryDate(CommonConstants.dateFormatter.format(cvProductShipmentsV.getExpiryDate()));
			}
			if (language == null) {
				language = CommonConstants.ENGLISH;
			}
			Locale locale = new Locale(language, "CA");
			if (cvProductShipmentsV.getShippedUnits() != null) {
				productShipmentDTO
						.setShipUnits(BaseService.formatNumber(locale, cvProductShipmentsV.getShippedUnits()));
			}
			productShipmentDTO.setLot(cvProductShipmentsV.getLotNumber());
			productShipmentDTO.setSku(cvProductShipmentsV.getSku());
			productShipmentDTO.setTrackingIdentifier(cvProductShipmentsV.getTrackingIdentifier());
			if (cvProductShipmentsV.getUnitsPerPackage() != null) {
				productShipmentDTO
						.setUnitsPerPackage(BaseService.formatNumber(locale, cvProductShipmentsV.getUnitsPerPackage()));
			}
			CvProductShipmentsVService.populateProductShipmentDTOBasedOnLanguage(cvProductShipmentsV,
					productShipmentDTO, language);
			productShipmentDTOS.add(productShipmentDTO);
		}
		return productShipmentDTOS;
	}

	public static void populateProductShipmentDTOBasedOnLanguage(CvProductShipmentsV cvProductShipmentsV,
			ProductShipmentDTO productShipmentDTO, String language) {
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productShipmentDTO.setFptName(cvProductShipmentsV.getPtOgdFrc());
		} else {
			productShipmentDTO.setFptName(cvProductShipmentsV.getPtOgdEng());
		}
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productShipmentDTO.setSource(cvProductShipmentsV.getSourceFrc());
		} else {
			productShipmentDTO.setSource(cvProductShipmentsV.getSourceEng());;
		}

		ProductDTO productDTO = new ProductDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productDTO.setProductType(cvProductShipmentsV.getProductTypeFrc());
		} else {
			productDTO.setProductType(cvProductShipmentsV.getProductTypeEng());
		}

		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productDTO.setProductCategory(cvProductShipmentsV.getProductCategoryFrc());
		} else {
			productDTO.setProductCategory(cvProductShipmentsV.getProductCategoryEng());
		}
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productDTO.setManufacturer(cvProductShipmentsV.getManufacturerFrc());
		} else {
			productDTO.setManufacturer(cvProductShipmentsV.getManufacturerEng());
		}

		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productDTO.setQuality(cvProductShipmentsV.getQualityFrc());
		} else {
			productDTO.setQuality(cvProductShipmentsV.getQualityEng());
		}

		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productDTO.setSize(cvProductShipmentsV.getSizeFrc());
		} else {
			productDTO.setSize(cvProductShipmentsV.getSizeEng());
		}
		productDTO.setModelNumber(cvProductShipmentsV.getModel());

		productShipmentDTO.setCarrier(cvProductShipmentsV.getCarrierName());

		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productShipmentDTO.setSupplier(cvProductShipmentsV.getSupplierFrc());
		} else {
			productShipmentDTO.setSupplier(cvProductShipmentsV.getSupplierEng());
		}

		productShipmentDTO.setProductDTO(productDTO);
	}
}
