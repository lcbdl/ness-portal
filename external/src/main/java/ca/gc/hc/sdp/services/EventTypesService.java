package ca.gc.hc.sdp.services;

import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.EventFolderClient;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import ca.gc.hc.sdp.exception.CustomException;
import ca.gc.hc.sdp.exception.SdpApiException;

@Service
public class EventTypesService {
	private static final Logger logger = LoggerFactory.getLogger(EventTypesService.class);
	/*
	 * @Autowired private ApiBusinessService apiBusinessService;
	 * 
	 * @Autowired private JSonBusinessService jsonBusinessService;
	 * 
	 * @Value("${operation.dashboard.ppeEventType}") protected String
	 * dashboardPPEEventTypeURL;
	 * 
	 * @Value("${operation.dashboard.ppeEventFolder}") protected String requestURL;
	 */
	@Autowired
	EventFolderClient eventFolderClient;

	public List<EventTypesDTO> getEventTypes(Locale locale) {
		logger.debug("FC::getEventTypes");
		try {
			List<EventTypesDTO> result = eventFolderClient.getEventTypes(new HashMap<>(), locale.getLanguage());
			return result;
		} catch (SdpApiException sae) {
			if (sae.getHttpStatus().equals(HttpStatus.NOT_FOUND)) {
				return null;
			} else {
				throw new CustomException(sae.getMessage());
			}
		}
		/*
		 * String successResponse = ""; HttpURLConnection connection =
		 * apiBusinessService.getApiConnection(dashboardPPEEventTypeURL); // Get
		 * response code Integer responseCode =
		 * apiBusinessService.doGetRequest((HttpURLConnection) connection,
		 * locale.getLanguage()); if (responseCode != null && responseCode ==
		 * HttpURLConnection.HTTP_OK) { // Get result successResponse =
		 * apiBusinessService.getResponse(connection, true); } else { if (responseCode
		 * != null && responseCode.intValue() >= 400) { if (responseCode.intValue() ==
		 * 404) { return null; } else { String errorResponse =
		 * apiBusinessService.getResponse(connection, false); throw new
		 * CustomException("getRequestors: url=" + connection.getURL() +
		 * " HTTP status code=" + responseCode + " Response=" + errorResponse); } } }
		 * return jsonBusinessService.deserializeJsonStringToObjectList(successResponse,
		 * EventTypesDTO[].class);
		 * 
		 */
	}
}
