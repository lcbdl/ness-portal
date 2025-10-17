package ca.gc.hc.sdp.services;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.ProductClient;
import ca.gc.hc.sdp.client.RequestorClient;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.DataRoot;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.StopShipmentRequestByProductGroupForm;
import ca.gc.hc.sdp.forms.StopShipmentRequestByProductItemForm;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class StopShipmentRequestService extends BaseBusinessService {

	private static final Logger logger = LoggerFactory.getLogger(StopShipmentRequestService.class);

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	// @Autowired
	// private ApiBusinessService apiBusinessService;

	@Autowired
	private JSonBusinessService jsonBusinessService;

	@Autowired
	private LocalTestDataBusinessService testDataService;
	/*
	 * @Value("${operation.ppeProductURL}") protected String productsURL;
	 * 
	 * @Value("${operation.stopShipmentRequests}") protected String requestURL;
	 */
	@Value("${bypassingAPI:false}")
	protected boolean bypassingAPI; // if true, use static test data

	@Autowired
	ProductClient productClient;
	@Autowired
	RequestorClient requestorClient;
	// @PostConstruct
	// private void postConstruct() {
	// logger.info("bypassingAPI={}", bypassingAPI);
	// }

	public List<ProductDTO> getProductMasterList(Locale locale) {
		DataRoot<ProductDTO> dataRoot;
		if (bypassingAPI) {
			String successResponse = testDataService.getProductMasterListTestData();
			dataRoot = jsonBusinessService.deserializeJsonStringToDataCollection(successResponse, ProductDTO.class);
		} else {
			logger.debug("FC::getProductMasterList");
			dataRoot = productClient.getProducts(locale.getLanguage());
			/*
			 * HttpURLConnection connection =
			 * apiBusinessService.getApiConnection(productsURL); // Get response code
			 * Integer responseCode = apiBusinessService.doGetRequest((HttpURLConnection)
			 * connection, locale.getLanguage()); if (responseCode != null && responseCode
			 * == HttpURLConnection.HTTP_OK) { // Get result successResponse =
			 * apiBusinessService.getResponse(connection, true); } else { String
			 * errorResponse = ""; if (responseCode != null && responseCode.intValue() >=
			 * 400) { errorResponse = apiBusinessService.getResponse(connection, false); }
			 * logger.error("getProductMasterList: url=" + connection.getURL() +
			 * " HTTP status code=" + responseCode + " Response=" + errorResponse); return
			 * null; }
			 * 
			 */
		}

		return dataRoot.getData();
	}

	public List<StopShipmentRequestDTO> getDraftRequests(String userProfileId, Locale locale) {
		List<StopShipmentRequestDTO> stopShipmentRequestDTOS;
		if (bypassingAPI) {
			String successResponse = testDataService.getDraftStopShipmentRequestsTestData();
			stopShipmentRequestDTOS = jsonBusinessService.deserializeJsonStringToObjectList(successResponse,
					StopShipmentRequestDTO[].class);
		} else {
			logger.debug("FC::getDraftRequests: {}", userProfileId);
			stopShipmentRequestDTOS = requestorClient.getAllDraftStopShipmentRequests("1", userProfileId,
					locale.getLanguage());
			/*
			 * HttpURLConnection connection = apiBusinessService
			 * .getApiConnection(requestURL + "?statusId=1&userProfileId=" + userProfileId);
			 * // Get response code Integer responseCode =
			 * apiBusinessService.doGetRequest((HttpURLConnection) connection,
			 * locale.getLanguage()); if (responseCode != null && responseCode ==
			 * HttpURLConnection.HTTP_OK) { // Get result successResponse =
			 * apiBusinessService.getResponse(connection, true); } else { String
			 * errorResponse = ""; if (responseCode != null && responseCode.intValue() >=
			 * 400) { errorResponse = apiBusinessService.getResponse(connection, false); }
			 * logger.error("getDraftRequests: url=" + connection.getURL() +
			 * " HTTP status code=" + responseCode + " Response=" + errorResponse); return
			 * null; }
			 * 
			 */
		}
		return stopShipmentRequestDTOS;
		// return jsonBusinessService.deserializeJsonStringToObjectList(successResponse,
		// StopShipmentRequestDTO[].class);
	}
	/*
	 * public String deleteRequest(String requestDetailId, Locale locale) { return
	 * "TODO"; }
	 */
	public boolean postRequests(RequestHeaderDTO requestHeaderDTO, Locale locale) {

		if (bypassingAPI) {
			return true;
		} else {
			logger.debug("FC::postRequests");
			requestorClient.createStopShipmentRequests(requestHeaderDTO, locale.getLanguage());
			return true;
			/*
			 * String jsonString =
			 * jsonBusinessService.serializeObjectToJsonString(requestHeaderDTO);
			 * logger.debug("postRequests==>" + jsonString); HttpURLConnection connection =
			 * apiBusinessService.getApiConnection(requestURL);
			 * 
			 * // Get response code Integer responseCode =
			 * apiBusinessService.doPostRequest(connection, jsonString,
			 * locale.toLanguageTag()); if (responseCode != null && responseCode ==
			 * HttpURLConnection.HTTP_CREATED) { return true; } else { String errorResponse
			 * = ""; if (responseCode != null) { errorResponse =
			 * apiBusinessService.getResponse(connection, false); }
			 * logger.error("postRequests: url=" + connection.getURL() +
			 * " HTTP status code=" + responseCode + " Response=" + errorResponse); return
			 * false; }
			 * 
			 */
		}
	}

	public List<StopShipmentRequestDTO> getRequestsHistory(String fptId, Locale locale) throws Exception {
		// TODO use apiServie
		String jsonString = testDataService.getStopShipmentRequestsHistoryTestData();

		DataRoot<StopShipmentRequestDTO> dataRoot = jsonBusinessService
				.deserializeJsonStringToDataCollection(jsonString, StopShipmentRequestDTO.class);

		return dataRoot.getData();
	}

	public RequestHeaderDTO convertProductItemFormToDTO(StopShipmentRequestByProductItemForm productListForm,
			HttpSession session, Locale locale) {

		List<String> combinedIds = productListForm.getIds();
		List<RequestDetailsDTO> detailDTOs = new ArrayList<RequestDetailsDTO>();

		for (String combinedId : combinedIds) {
			logger.debug("combinedId=>{}", combinedId);

			RequestDetailsDTO detailDTO = new RequestDetailsDTO();
			detailDTO.setStatusId(CommonConstants.STATUS_DRAFT);
			// combinedId example at~14-pc~221-man~599-pm~296
			String[] idGroups = combinedId.split(CommonConstants.DASH);
			for (String idGroup : idGroups) {
				String[] splittedIdStr = idGroup.split(CommonConstants.ID_DELIMITER);
				if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.ASSET_TYPE_ID_PREFIX)) {
					detailDTO.setAssetTypeId(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.PRODUCT_CATEGORY_ID_PREFIX)) {
					detailDTO.setProductCategoryId(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.SIZE_ID_PREFIX)) {
					detailDTO.getProductSizeId().add(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.QUALITY_ID_PREFIX)) {
					detailDTO.getProductQualityId().add(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.ATTRIBUTE_ID_PREFIX)) {
					detailDTO.getProductAttributeId().add(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.MANUFACTURER_ID_PREFIX)) {
					detailDTO.setManufacturerId(splittedIdStr[1]);
				} else if (splittedIdStr[0].equalsIgnoreCase(CommonConstants.MODEL_ID_PREFIX)) {
					detailDTO.setProductModelId(splittedIdStr[1]);
				}
			}
			detailDTOs.add(detailDTO);
		}

		RequestHeaderDTO headerDTO = createRequestHeaderDTO(session, locale);
		headerDTO.setRequestDetailsDTOs(detailDTOs);

		return headerDTO;
	}

	public RequestHeaderDTO convertProductGroupFormToDTO(StopShipmentRequestByProductGroupForm productGroupForm,
			HttpSession session, Locale locale) {

		RequestDetailsDTO detailDTO = productGroupForm.getDto();
		detailDTO.setStatusId(CommonConstants.STATUS_DRAFT);
		if (detailDTO.getProductSizeId() != null && detailDTO.getProductSizeId().size() == 1
				&& Constants.PRODUCT_GROUP_ALL_VALUE.equalsIgnoreCase(detailDTO.getProductSizeId().get(0))) {
			detailDTO.setProductSizeId(null);
		}
		if (detailDTO.getProductQualityId() != null && detailDTO.getProductQualityId().size() == 1
				&& Constants.PRODUCT_GROUP_ALL_VALUE.equalsIgnoreCase(detailDTO.getProductQualityId().get(0))) {
			detailDTO.setProductQualityId(null);
		}
		if (detailDTO.getProductAttributeId() != null && detailDTO.getProductAttributeId().size() == 1
				&& Constants.PRODUCT_GROUP_ALL_VALUE.equalsIgnoreCase(detailDTO.getProductAttributeId().get(0))) {
			detailDTO.setProductAttributeId(null);
		}

		List<RequestDetailsDTO> detailDTOs = new ArrayList<RequestDetailsDTO>();
		detailDTOs.add(detailDTO);

		RequestHeaderDTO headerDTO = createRequestHeaderDTO(session, locale);
		headerDTO.setRequestDetailsDTOs(detailDTOs);

		return headerDTO;
	}

	private RequestHeaderDTO createRequestHeaderDTO(HttpSession session, Locale locale) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		RequestHeaderDTO headerDTO = new RequestHeaderDTO();
		headerDTO.setRequestorId(userDetails.getFptId());
		headerDTO.setRequestorProfileId(userDetails.getUserProfileId());
		headerDTO.setContactName(userDetails.getUsername());

		return headerDTO;
	}
}
