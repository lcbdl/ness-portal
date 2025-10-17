package ca.gc.hc.sdp.services;

import java.net.HttpURLConnection;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import ca.gc.hc.sdp.common.dtos.ValueIdDTO;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;

public class BaseBusinessService {

	private static final Logger log = LoggerFactory.getLogger(BaseBusinessService.class);

	// @Autowired
	// private UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private ApiBusinessService apiBusinessService;

	@Autowired
	private JSonBusinessService jsonBusinessService;
	/*
	 * protected Integer getTotalPagesByLookUp(String apiEndpoint, Locale locale) {
	 * return getTotalPagesFromJson(apiEndpoint, locale); }
	 * 
	 * private Integer getTotalPagesFromJson(String apiEndpoint, Locale locale) {
	 * int totalPages = -1; try { HttpURLConnection connection =
	 * apiBusinessService.getApiConnection(apiEndpoint); Integer responseCode =
	 * apiBusinessService.doGetRequest((HttpURLConnection) connection,
	 * locale.getLanguage()); if (responseCode == null) { return null; } else if
	 * (responseCode != HttpURLConnection.HTTP_OK) { log.error(getClass().getName()
	 * + "::getTotalPagesFromJson: HTTP error code : " + responseCode); } JsonObject
	 * jsonObject = jsonBusinessService
	 * .deserializeJsonStringToObject(apiBusinessService.getResponse(connection,
	 * true), JsonObject.class); totalPages =
	 * jsonObject.get("totalPages").getAsInt(); log.debug(getClass().getName() +
	 * "::getTotalPagesFromJson: Total Pages: " + totalPages);
	 * 
	 * } catch (Exception ex) { log.debug(getClass().getName() +
	 * "::getTotalPagesFromJson: Unable to get total pages."); } return
	 * Integer.valueOf(totalPages); }
	 */
	/*
	 * public Map<String, String> getCodeDescriptions(String apiEndpoint, Locale
	 * locale) {
	 * 
	 * // TODO remove the mock data String jsonString = ""; // if
	 * (apiEndpoint.toLowerCase().indexOf("product") > -1) { // jsonString =
	 * "[{\"description\": \"Pfizer-diluent\",\"code\": //
	 * \"13691\"},{\"description\": // \"Pfizer-vaccine\",\"code\": \"13690\"}]"; //
	 * } else if (apiEndpoint.toLowerCase().indexOf("deliverysite") > -1) {
	 * jsonString =
	 * "[{\"description\": \"Medicine Hat Regional Hospital\",\"code\": \"487\"},{\"description\": \"Melfort Hospital\",\"code\": \"488\"}]"
	 * ; } else { // province, site detail by siteId, product jsonString =
	 * getCodeDescriptionsJson(apiEndpoint, locale); }
	 * 
	 * if (jsonString == null || jsonString.isEmpty()) { return null; } else if
	 * (jsonString.equals(String.valueOf(HttpURLConnection.HTTP_NOT_FOUND))) {
	 * return null; }
	 * 
	 * // TODO error handling of the conversion List<CodeDescriptionDTO>
	 * codeDescList =
	 * jsonBusinessService.deserializeJsonStringToObjectList(jsonString,
	 * CodeDescriptionDTO[].class); // TODO sort the list, first by sortPriority,
	 * then by description // TODO extract to external method, list to map
	 * Map<String, String> itemMap = new LinkedHashMap<String, String>();
	 * codeDescList.stream().forEach(kv -> { itemMap.put(kv.getCode(),
	 * kv.getDescription()); });
	 * 
	 * return itemMap; }
	 * 
	 * private String getCodeDescriptionsJson(String apiEndpoint, Locale locale) {
	 * try {
	 * 
	 * HttpURLConnection connection =
	 * apiBusinessService.getApiConnection(apiEndpoint);
	 * 
	 * // Get response code Integer responseCode =
	 * apiBusinessService.doGetRequest((HttpURLConnection) connection,
	 * locale.getLanguage()); if (responseCode == null) { return null; } else if
	 * (responseCode != HttpURLConnection.HTTP_OK) { log.error(getClass().getName()
	 * + "::getCodeDescriptionsJson: HTTP error code : " + responseCode); return
	 * String.valueOf(responseCode); }
	 * 
	 * // Get result return apiBusinessService.getResponse(connection, true);
	 * 
	 * } catch (Exception ex) { // Something is wrong log.error(getClass().getName()
	 * + "::getCodeDescriptionsJson: Unable to get list of CodeDescriptions.");
	 * log.debug(ex.getMessage()); return null; } }
	 */
	public Map<String, String> getValueId(String apiEndpoint, Locale locale) {
		String jsonString = getValueIdJson(apiEndpoint, locale);

		if (jsonString == null || jsonString.isEmpty()) {
			return null;
		} else if (jsonString.equals(String.valueOf(HttpURLConnection.HTTP_NOT_FOUND))) {
			return null;
		}

		// TODO error handling of the conversion
		List<ValueIdDTO> valueIdList = jsonBusinessService.deserializeJsonStringToObjectList(jsonString,
				ValueIdDTO[].class);
		// TODO sort the list, first by sortPriority, then by description
		// TODO extract to external method, list to map
		Map<String, String> itemMap = new LinkedHashMap<String, String>();
		valueIdList.stream().forEach(kv -> {
			itemMap.put(kv.getId(), kv.getValue());
		});

		return itemMap;
	}

	public Map<String, String> getValueId(String jsonString) {

		if (jsonString == null || jsonString.isEmpty()) {
			return null;
		} else if (jsonString.equals(String.valueOf(HttpURLConnection.HTTP_NOT_FOUND))) {
			return null;
		}

		// TODO error handling of the conversion
		List<ValueIdDTO> valueIdList = jsonBusinessService.deserializeJsonStringToObjectList(jsonString,
				ValueIdDTO[].class);
		// TODO sort the list, first by sortPriority, then by description
		// TODO extract to external method, list to map
		Map<String, String> itemMap = new LinkedHashMap<String, String>();
		valueIdList.stream().forEach(kv -> {
			itemMap.put(kv.getId(), kv.getValue());
		});

		return itemMap;
	}

	private String getValueIdJson(String apiEndpoint, Locale locale) {
		try {
			HttpURLConnection connection = apiBusinessService.getApiConnection(apiEndpoint);

			// Get response code
			Integer responseCode = apiBusinessService.doGetRequest((HttpURLConnection) connection,
					locale.getLanguage());
			if (responseCode == null) {
				return null;
			} else if (responseCode != HttpURLConnection.HTTP_OK) {
				log.error(getClass().getName() + "::getValueIdJson: HTTP error code : " + responseCode);
				return String.valueOf(responseCode);
			}

			// Get result
			return apiBusinessService.getResponse(connection, true);
		} catch (Exception ex) {
			// Something is wrong
			log.error(getClass().getName() + "::getValueIdJson: Unable to get list of CodeDescriptions.");
			log.debug(ex.getMessage());
			return null;
		}
	}

}
