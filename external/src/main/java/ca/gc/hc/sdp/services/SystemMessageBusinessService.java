package ca.gc.hc.sdp.services;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import ca.gc.hc.sdp.common.dtos.SystemMessageDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.SystemMessage;

@Service
public class SystemMessageBusinessService extends BaseBusinessService {

	private static final Logger log = LoggerFactory.getLogger(SystemMessageBusinessService.class);

	// @Value("${operation.systemMessageURL}")
	// protected String systemMessageURL;

	// @Autowired
	// private ApiBusinessService apiBusinessService;

	@Autowired
	private JSonBusinessService jsonBusinessService;

	public List<SystemMessage> getSystemMessages() {
		// TODO uncomment it when the api is ready
		// String systemMessageJsonStr = getSystemMessagesJsonString();
		String systemMessageJsonStr = "";
		if (!StringUtils.isEmpty(systemMessageJsonStr.trim())) {
			List<SystemMessageDTO> systemMessageDtos = jsonBusinessService
					.deserializeJsonStringToObjectList(systemMessageJsonStr, SystemMessageDTO[].class);

			List<SystemMessage> systemMessages = systemMessageDtos.stream().map(dto -> convertDtoToFormModel(dto))
					.collect(Collectors.toList());

			return systemMessages;

		} else {
			return new ArrayList<SystemMessage>();
		}
	}

	private SystemMessage convertDtoToFormModel(SystemMessageDTO systemMessageDto) {
		SystemMessage systemMessage = new SystemMessage();
		systemMessage.setCssClass(Constants.SYSTEM_MESSAGE_IMPORTANT_NOTICE.equals(systemMessageDto.getTypeId())
				? "alert-warning"
				: Constants.SYSTEM_MESSAGE_OUTAGE_INFO.equals(systemMessageDto.getTypeId()) ? "alert-danger" : "");
		systemMessage.setTypeDescription(systemMessageDto.getTypeDescription());
		systemMessage.setDetails(systemMessageDto.getDetails());
		return systemMessage;
	}
	/*
	 * private String getSystemMessagesJsonString(Locale locale) { try {
	 * 
	 * HttpURLConnection connection =
	 * apiBusinessService.getApiConnection(systemMessageURL);
	 * 
	 * Integer responseCode = apiBusinessService.doGetRequest((HttpURLConnection)
	 * connection, locale.getLanguage());
	 * 
	 * if (responseCode != null) { if (responseCode == HttpURLConnection.HTTP_OK) {
	 * return apiBusinessService.getResponse(connection, true); } else if
	 * (responseCode != HttpURLConnection.HTTP_NOT_FOUND) { return ""; } } else {
	 * throw new ResourceNotFoundException(
	 * "getSystemMessages: Unable to get the system messages. HTTP error code : " +
	 * responseCode); }
	 * 
	 * } catch (Exception ex) { // Something is wrong log.debug(getClass().getName()
	 * + ex.getMessage()); throw ex; } return ""; }
	 */
}
