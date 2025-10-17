package ca.gc.hc.sdp.services;

import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.client.UserClient;
import ca.gc.hc.sdp.common.dtos.PortalUserDTO;
import ca.gc.hc.sdp.exception.SdpApiException;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class CustomUserDetailsService {

	private static final Logger log = LoggerFactory.getLogger(UserProfileBusinessService.class);
	/*
	 * @Value("${operation.userURL}") protected String userURL;
	 * 
	 * @Autowired private ApiBusinessService apiBusinessService;
	 * 
	 * @Autowired private JSonBusinessService jsonBusinessService;
	 * 
	 * 
	 */
	@Autowired
	UserClient userClient;

	public CustomUserDetails getUserBySgAccountId(String sgAccountId, Locale locale) throws UsernameNotFoundException {
		log.debug("FC::getUserBySgAccountId: {}", sgAccountId);
		try {
			PortalUserDTO portalUserDTO = userClient.getRequestor(sgAccountId, locale.getLanguage());
			return new CustomUserDetails(portalUserDTO);
		} catch (SdpApiException sae) {
			throw new UsernameNotFoundException("getUserBySgAccountId: Unable to get the user info for sgAccountId "
					+ sgAccountId + sae.getMessage());
		} catch (Exception e) {
			log.error(e.getMessage());
			throw e;
		}

		/*
		 * try {
		 * 
		 * HttpURLConnection connection = apiBusinessService.getApiConnection(userURL +
		 * "?sgAccountId=" + sgAccountId);
		 * 
		 * Integer responseCode = apiBusinessService.doGetRequest((HttpURLConnection)
		 * connection, locale.getLanguage());
		 * 
		 * if (responseCode != null && responseCode == HttpURLConnection.HTTP_OK) {
		 * String successResponse = apiBusinessService.getResponse(connection, true);
		 * PortalUserDTO userDto =
		 * jsonBusinessService.deserializeJsonStringToObject(successResponse,
		 * PortalUserDTO.class); return new CustomUserDetails(userDto); } else { throw
		 * new UsernameNotFoundException(
		 * "getUserBySgAccountId: Unable to get the user infor for sgAccountId " +
		 * sgAccountId + ". HTTP responseCode is " + responseCode); } } catch (Exception
		 * ex) { // Something is wrong log.debug(getClass().getName() +
		 * ex.getMessage()); throw ex; }
		 * 
		 */
	}
}
