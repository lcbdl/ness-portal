package ca.gc.hc.sdp.services;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.CurrentAllocationClient;
import ca.gc.hc.sdp.client.DashboardClient;
import ca.gc.hc.sdp.client.ProductShipmentClient;
import ca.gc.hc.sdp.client.RequestorClient;
import ca.gc.hc.sdp.client.ResponseHubAttachmentClient;
import ca.gc.hc.sdp.client.RfaClient;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsDTO;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedTableDTO;
import ca.gc.hc.sdp.models.paging.FilterCriterion;

@Service
public class DashboardService extends BaseBusinessService {

	private static final Logger logger = LoggerFactory.getLogger(DashboardService.class);

	@Value("${operation.dashboard.ppeRequestForAssistance}")
	protected String ppeRequestForAssistanceURL;

	@Autowired
	ResponseHubAttachmentClient responseHubAttachmentClient;
	@Autowired
	ProductShipmentClient productShipmentClient;
	@Autowired
	RfaClient rfaClient;
	@Autowired
	CurrentAllocationClient currentAllocationClient;
	@Autowired
	DashboardClient dashboardClient;
	@Autowired
	RequestorClient requestorClient;

	public ProductShipmentFieldsDTO getProductsShippedFields(String fptId, Locale locale) {
		logger.debug("FC::getProductsShippedFields: {}", fptId);
		ProductShipmentFieldsDTO productShipmentFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForProductsShipped(fptId, new HashMap<>(), locale.getLanguage());
		return productShipmentFieldsDTO;
	}

	public ProductShipmentFieldsDTO getProductsShippedFields(String fptId, Locale locale,
			List<FilterCriterion> filters) {
		logger.debug("FC::getProductsShippedFields: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		ProductShipmentFieldsDTO productShipmentFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForProductsShipped(fptId, requestParams, locale.getLanguage());
		return productShipmentFieldsDTO;
	}

	public List<ProductShipmentDTO> getProductsShipped(String fptId, Locale locale) {
		logger.debug("FC::getProductsShipped: {}", fptId);
		PageResultDTO pageResultDTO = productShipmentClient.getProductsShipped(fptId, Optional.empty(),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), false, new HashMap<>(),
				locale.getLanguage());
		return (List<ProductShipmentDTO>) pageResultDTO.getData();
	}

	public PageResultDTO getProductsShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy) {
		PageResultDTO pageResultDTO = productShipmentClient.getProductsShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), false, new HashMap<>(), locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getProductsShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy, boolean findAll) {
		PageResultDTO pageResultDTO = productShipmentClient.getProductsShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), findAll, new HashMap<>(), locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getProductsShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy, List<FilterCriterion> filters, FilterCriterion search) {
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getProductsShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), false, requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getProductsShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy, boolean findAll, List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getProductShipped: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getProductsShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), findAll, requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getMasterList(String fptId, Locale locale, Integer pageNo, Integer pageSize, String sortBy,
			List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getMasterList: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		requestParams.put("requestorId", fptId);
		requestParams.put("pageNo", Integer.toString(pageNo));
		requestParams.put("pageSize", Integer.toString(pageSize));
		requestParams.put("sortBy", sortBy);
		List<MasterListDTO> masterListDTOs = rfaClient.getMasterLists(requestParams, locale.getLanguage());
		long totalElements = Long.valueOf("" + masterListDTOs.size());

		int totalPages = Long.valueOf(totalElements / 25).intValue();

		if (totalElements % 25 > 0)
			totalPages = totalPages + 1;

		long totalFilteredElements = totalElements;
		PageResultDTO pageResultDTO = new PageResultDTO();
		pageResultDTO.setTotalPages(totalPages);
		pageResultDTO.setTotalElements(totalElements);
		pageResultDTO.setTotalFilteredElements(totalFilteredElements);
		pageResultDTO.setData(masterListDTOs);
		return pageResultDTO;
	}

	public TotalShippedDTO getTotalShipped(String fptId, Locale locale) {
		logger.debug("FC::getTotalShipped:{}", fptId);
		PageResultDTO pageResultDTO = productShipmentClient.getTotalShipped(fptId, Optional.empty(), Optional.empty(),
				Optional.empty(), new HashMap<>(), locale.getLanguage());
		LinkedHashMap result = (LinkedHashMap) pageResultDTO.getElement();
		TotalShippedDTO totalShippedDTO = new TotalShippedDTO();
		totalShippedDTO.setFtpDescription((String) result.get("ftpDescription"));
		totalShippedDTO
				.setTotalShippedTableDTOList((List<TotalShippedTableDTO>) result.get("totalShippedTableDTOList"));
		return totalShippedDTO;
	}

	public PageResultDTO getTotalShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize, String sortBy) {
		PageResultDTO pageResultDTO = productShipmentClient.getTotalShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				new HashMap<>(), locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getTotalShipped(String fptId, Locale locale, Integer pageNo, Integer pageSize, String sortBy,
			List<FilterCriterion> filters) {
		logger.debug("FC::getTotalShipped: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getTotalShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public TotalShippedFieldsDTO getTotalShippedFields(String fptId, Locale locale) {
		return productShipmentClient.getDistinctProductTypesForTotalShipped(fptId, locale.getLanguage());
	}

	public CurrentAllocationsFieldsDTO getCurrentAllocationsFields(String fptId, Locale locale) {
		logger.debug("FC::getCurrentAllocationsFields: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("requestorId", fptId);
		CurrentAllocationsFieldsDTO currentAllocationsFieldsDTO = currentAllocationClient
				.getDistinctProductFieldsForCurrentAllocations(requestParams, locale.getLanguage());
		return currentAllocationsFieldsDTO;
	}

	public CurrentAllocationsFieldsDTO getCurrentAllocationsFields(String fptId, Locale locale,
			List<FilterCriterion> filters) {
		logger.debug("FC::getCurrentAllocationsFields: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("requestorId", fptId);
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		CurrentAllocationsFieldsDTO currentAllocationsFieldsDTO = currentAllocationClient
				.getDistinctProductFieldsForCurrentAllocations(requestParams, locale.getLanguage());
		return currentAllocationsFieldsDTO;
	}

	public Map<String, String> getRequestForAssistanceProductType(String fptId, Locale locale) {
		logger.debug("FC::getRequestForAssistanceProductType: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("requestorId", fptId);
		String jsonStr = rfaClient.getProductTypes(requestParams, locale.getLanguage());
		Map<String, String> productTypes = getValueId(jsonStr);
		return productTypes;
	}

	public Map<String, String> getRequestForAssistanceProductTypeByManufacturerId(String manufacturerId,
			Locale locale) {
		Map<String, String> productTypes;
		String apiURL = ppeRequestForAssistanceURL + "/producttypes?manufacturerId=" + manufacturerId;
		productTypes = getValueId(apiURL, locale);
		return productTypes;
	}

	public Map<String, String> getRequestForAssistanceProductCategory(String fptId, Locale locale) {
		Map<String, String> productCategories;
		String apiURL = ppeRequestForAssistanceURL + "/productcategories?requestorId=" + fptId;

		productCategories = getValueId(apiURL, locale);
		return productCategories;
	}

	public Map<String, String> getRequestForAssistanceProductCategoryByProductTypeId(String productTypeId,
			Locale locale) {
		Map<String, String> productCategories = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL + "/productcategories?productTypeId=" + productTypeId;

		productCategories = getValueId(apiURL, locale);

		return productCategories;
	}

	public Map<String, String> getRequestForAssistanceProductCategoryByProductTypeIdAndManufacturerId(
			String productTypeId, String manufacturerId, Locale locale) {
		Map<String, String> productCategories = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL + "/productcategories?productTypeId=" + productTypeId
				+ "&manufacturerId=" + manufacturerId;

		productCategories = getValueId(apiURL, locale);

		return productCategories;
	}

	public Map<String, String> getRequestForAssistanceProductCategoryByManufacturerId(String manufacturerId,
			Locale locale) {
		Map<String, String> productCategories = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL + "/productcategories?manufacturerId=" + manufacturerId;

		productCategories = getValueId(apiURL, locale);

		return productCategories;
	}

	public Map<String, String> getRequestForAssistanceProductSizes(String filter1, String id1, String filter2,
			String id2, Locale locale) {
		Map<String, String> productSizes = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL;

		apiURL += "/productsizes?";

		if (filter1 != null && id1 != null) {
			apiURL += filter1 + "=" + id1 + "&";
		}

		if (filter2 != null && id2 != null) {
			apiURL += filter2 + "=" + id2 + "&";
		}
		productSizes = getValueId(apiURL.substring(0, apiURL.length() - 1), locale);

		return productSizes;
	}

	public Map<String, String> getRequestForAssistanceProductManufacturer(String fptId, Locale locale) {
		Map<String, String> manufacturer;
		String apiURL = ppeRequestForAssistanceURL + "/manufacturers?requestorId=" + fptId;

		manufacturer = getValueId(apiURL, locale);
		return manufacturer;
	}

	public Map<String, String> getRequestForAssistanceProductAttributes(String fptId, Locale locale, String productType,
			String productCategory, String productSize, String productQuality, String manufacturer) {
		Map<String, String> attibute;
		String apiURL = ppeRequestForAssistanceURL + "/productattributes?requestorId=" + fptId;

		if (!StringUtils.isBlank(productType))
			apiURL = apiURL + "&productTypeId=" + productType;

		if (!StringUtils.isBlank(productCategory))
			apiURL = apiURL + "&productCategoryId=" + productCategory;

		if (!StringUtils.isBlank(productSize))
			apiURL = apiURL + "&productSizeId=" + productSize;

		if (!StringUtils.isBlank(productQuality))
			apiURL = apiURL + "&productQualityId=" + productQuality;

		if (!StringUtils.isBlank(manufacturer))
			apiURL = apiURL + "&manufacturerId=" + manufacturer;

		attibute = getValueId(apiURL, locale);
		return attibute;
	}

	public Map<String, String> getRequestForAssistanceProductAttributes(String fptId, Locale locale) {
		Map<String, String> attibute;
		String apiURL = ppeRequestForAssistanceURL + "/productattributes?requestorId=" + fptId;
		attibute = getValueId(apiURL, locale);
		return attibute;
	}

	public Map<String, String> getRequestForAssistanceProductModels(String fptId, Locale locale, String productType,
			String productCategory, String productSize, String productQuality, String manufacturer,
			String productAttribute) {
		Map<String, String> attibute;
		String apiURL = ppeRequestForAssistanceURL + "/productmodels?requestorId=" + fptId;

		if (!StringUtils.isBlank(productType))
			apiURL = apiURL + "&productTypeId=" + productType;

		if (!StringUtils.isBlank(productCategory))
			apiURL = apiURL + "&productCategoryId=" + productCategory;

		if (!StringUtils.isBlank(productSize))
			apiURL = apiURL + "&productSizeId=" + productSize;

		if (!StringUtils.isBlank(productQuality))
			apiURL = apiURL + "&productQualityId=" + productQuality;

		if (!StringUtils.isBlank(manufacturer))
			apiURL = apiURL + "&manufacturerId=" + manufacturer;

		if (!StringUtils.isBlank(productAttribute))
			apiURL = apiURL + "&productAttributeId=" + productAttribute;

		attibute = getValueId(apiURL, locale);
		return attibute;
	}

	public Map<String, String> getRequestForAssistanceProductModels(String fptId, Locale locale) {
		Map<String, String> model;
		String apiURL = ppeRequestForAssistanceURL + "/productmodels?requestorId=" + fptId;

		model = getValueId(apiURL, locale);
		return model;
	}

	public Map<String, String> getRequestForAssistanceProductQuality(String filterType, String id, String sizes,
			Locale locale) {
		Map<String, String> productQualities = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL;

		if (filterType == null && id == null) {
			apiURL += "/productqualities";
		} else {
			if (sizes == null) {
				apiURL += "/productqualities?" + filterType + "=" + id;
			} else {
				apiURL += "/productqualities?" + filterType + "=" + id + "&productSizeId" + "=" + sizes;
			}

		}
		productQualities = getValueId(apiURL, locale);

		return productQualities;
	}

	public Map<String, String> getRequestForAssistanceProductQualityByManufacturer(String filterType, String id,
			String sizes, String manufacturerId, Locale locale) {
		Map<String, String> productQualities = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL;

		apiURL += "/productqualities?";

		if (filterType != null && id != null) {
			apiURL += filterType + "=" + id + "&";
		}

		if (sizes != null) {
			apiURL += "productSizeId=" + sizes + "&";
		}

		if (manufacturerId != null) {
			apiURL += "manufacturerId=" + manufacturerId + "&";
		}

		logger.debug("Huh? - " + apiURL.substring(0, apiURL.length() - 1));
		productQualities = getValueId(apiURL.substring(0, apiURL.length() - 1), locale);

		return productQualities;
	}

	public Map<String, String> getRequestForAssistanceProductManufacturers(String filterType, String id, String sizes,
			String qualities, Locale locale) {
		Map<String, String> productSizes = new java.util.LinkedHashMap<String, String>();
		String apiURL = ppeRequestForAssistanceURL;

		if (filterType == null && id == null) {
			apiURL += "/manufacturers";
		} else {
			apiURL += "/manufacturers?" + filterType + "=" + id;

			if (!sizes.equals("none")) {
				apiURL += "&productSizeId" + "=" + sizes;
			}

			if (!qualities.equals("none")) {
				apiURL += "&productQualityId" + "=" + qualities;
			}
		}

		logger.debug("DashboardService apiURL = " + apiURL);

		productSizes = getValueId(apiURL, locale);

		return productSizes;
	}

	public List<CurrentAllocationsDTO> getCurrentAllocations(String fptId, Locale locale) {
		logger.debug("FC::getCurrentAllocations: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("requestorId", fptId);
		PageResultDTO pageResultDTO = currentAllocationClient.getCurrentAllocations(Optional.empty(), Optional.empty(),
				Optional.empty(), requestParams, locale.getLanguage());
		return (List<CurrentAllocationsDTO>) pageResultDTO.getData();
	}

	public PageResultDTO getCurrentAllocations(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy, List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getCurrentAllocations: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("requestorId", fptId);
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = currentAllocationClient.getCurrentAllocations(
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public StopShipmentsFieldsDTO getStopShipmentsFields(String fptId, Locale locale) {
		logger.debug("FC::getStopShipmentsFields: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		StopShipmentsFieldsDTO stopShipmentsFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForStopShippedRequests(fptId, requestParams, locale.getLanguage());
		return stopShipmentsFieldsDTO;
	}

	public StopShipmentsFieldsDTO getStopShipmentsFields(String fptId, Locale locale, List<FilterCriterion> filters) {
		logger.debug("FC::getStopShipmentsFields: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		StopShipmentsFieldsDTO stopShipmentsFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForStopShippedRequests(fptId, requestParams, locale.getLanguage());
		return stopShipmentsFieldsDTO;
	}

	public PageResultDTO getStopShipments(String fptId, Locale locale, Integer pageNo, Integer pageSize, String sortBy,
			List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getStopShipments {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getStopShippedRequests(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), false, requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public PageResultDTO getStopShipments(String fptId, Locale locale, Integer pageNo, Integer pageSize, String sortBy,
			boolean findAll, List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getStopShipments: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getStopShippedRequests(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				Optional.empty(), Optional.empty(), findAll, requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public List<StopShipRequestsDTO> getStopShipments(String fptId, Locale locale) {
		logger.debug("FC::getStopShipments: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		PageResultDTO pageResultDTO = productShipmentClient.getStopShippedRequests(fptId, Optional.empty(),
				Optional.empty(), Optional.empty(), Optional.empty(), Optional.empty(), false, requestParams,
				locale.getLanguage());
		return (List<StopShipRequestsDTO>) pageResultDTO.getData();
	}

	public FutureExpectedShippmentFieldsDTO getFutureExpectedShippmentFields(String fptId, Locale locale) {
		logger.debug("FC::getFutureExpectedShippmentFields: {}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		FutureExpectedShippmentFieldsDTO futureExpectedShippmentFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForFutureExpectedShipped(fptId, requestParams, locale.getLanguage());
		return futureExpectedShippmentFieldsDTO;

	}

	public FutureExpectedShippmentFieldsDTO getFutureExpectedShippmentFields(String fptId, Locale locale,
			List<FilterCriterion> filters) {
		logger.debug("FC::getFutureExpectedShippmentFields: {} {}", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		FutureExpectedShippmentFieldsDTO futureExpectedShippmentFieldsDTO = productShipmentClient
				.getDistinctProductFieldsForFutureExpectedShipped(fptId, requestParams, locale.getLanguage());
		return futureExpectedShippmentFieldsDTO;
	}

	public PageResultDTO getFutureExpectedShipments(String fptId, Locale locale, Integer pageNo, Integer pageSize,
			String sortBy, List<FilterCriterion> filters, FilterCriterion search) {
		logger.debug("FC::getFutureExpectedShippmentFields: {} {} search", fptId, filters.size());
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		if (search != null) {
			requestParams.put(search.getKey(), search.getHtmlEncodedtValue());
		}
		PageResultDTO pageResultDTO = productShipmentClient.getFutureExpectedShipped(fptId,
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				requestParams, locale.getLanguage());
		return pageResultDTO;
	}

	public List<FutureExpectedShippmentDTO> getFutureExpectedShipments(String fptId, Locale locale) {
		logger.debug("FC::getFutureExpectedShipments:{}", fptId);
		Map<String, String> requestParams = new HashMap<>();
		PageResultDTO pageResultDTO = productShipmentClient.getFutureExpectedShipped(fptId, Optional.empty(),
				Optional.empty(), Optional.empty(), requestParams, locale.getLanguage());
		return (List<FutureExpectedShippmentDTO>) pageResultDTO.getData();
	}

	public DashboardKpisDTO getDashboardKpis(String fptId, Locale locale) {
		logger.debug("FC::getDashboardKpis: {}", fptId);
		return dashboardClient.getDashboardKpis(fptId, locale.getLanguage());
	}

	public MasterListAttachmentsDTO getAttachmentById(String attachmentId, Locale locale) {
		logger.debug("FC::getAttachmentById: {}", attachmentId);
		MasterListAttachmentsDTO masterListAttachmentsDTO = currentAllocationClient.getAttachment(attachmentId,
				locale.getLanguage());
		return masterListAttachmentsDTO;
	}

	public List<RequestorsDTO> getRequestors(Locale locale) {
		logger.debug("FC::getRequestors");
		return requestorClient.getRequestors(new HashMap<>(), locale.getLanguage());
	}

	public List<RequestorProfilesDTO> getRequestorsProfiles(Locale locale) {
		logger.debug("FC::getRequestorsProfiles");
		return requestorClient.getRequestorProfiles(new HashMap<>(), locale.getLanguage());
	}

	public void savePortalActivity(PortalActivitiesDTO portalActivitiesDTO, Locale locale) {
		logger.debug("FC::savePortalActivity");
		dashboardClient.savePortalActivity(portalActivitiesDTO, locale.getLanguage());
	}

	public RequestAttachmentsDTO getRequestAttachmentsDTOById(String attachmentId, Locale locale) {
		logger.debug("FC::getRequestAttachmentsDTOById:{}", attachmentId);
		RequestAttachmentsDTO requestAttachmentsDTO = requestorClient.getAttachment(locale, attachmentId);
		return requestAttachmentsDTO;

	}

	public void deleteAttachmentById(String attachmentId, Locale locale) {
		requestorClient.deleteAttachment(attachmentId);
	}

	public PageResultDTO getResponseHubAttachments(Locale locale, Integer pageNo, Integer pageSize, String sortBy,
			List<FilterCriterion> filters) {
		logger.debug("FC::getResponseHubAttachments");
		Map<String, String> requestParams = new HashMap<>();
		for (FilterCriterion filter : filters) {
			requestParams.put(filter.getKey(), filter.getValueString());
		}
		PageResultDTO pageResultDTO = responseHubAttachmentClient.getResponseHubAttachments(
				Optional.of(Integer.toString(pageNo)), Optional.of(Integer.toString(pageSize)), Optional.of(sortBy),
				requestParams, locale.getLanguage());
		return pageResultDTO;
	}
}