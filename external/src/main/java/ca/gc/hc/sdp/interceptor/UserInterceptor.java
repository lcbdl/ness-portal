package ca.gc.hc.sdp.interceptor;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

import com.blueconic.browscap.Capabilities;
import com.blueconic.browscap.ParseException;
import com.blueconic.browscap.UserAgentParser;
import com.blueconic.browscap.UserAgentService;

import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.exception.UserDetailNotFoundException;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.DashboardService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Component
public class UserInterceptor implements HandlerInterceptor {

	@Autowired
	UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private DashboardService dashboardService;

	protected static final Logger logger = LoggerFactory.getLogger(UserInterceptor.class);

	static UserAgentParser parser;

	static {
		try {
			parser = new UserAgentService().loadParser();
		} catch (IOException e) {
			logger.debug("User Agent Parser Intialization Failed");
			e.printStackTrace();
		} catch (ParseException e) {
			logger.debug("User Agent Parser Intialization Failed");
			e.printStackTrace();
		}
		logger.debug("User Agent Parser Intialized");

	}

	//

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws UserDetailNotFoundException, Exception {
		logger.debug(request.getRequestURI() + " [User Activity]");

		CustomUserDetails customUserDetails = userProfileBusinessService.getCurrentUserDetails();

		if (customUserDetails == null) {
			throw new UserDetailNotFoundException("User Detail Not Found!");
		}

		String userId = customUserDetails.getUserProfileId();
		String username = customUserDetails.getUsername();

		String ip = null;
		for (String header : Constants.IP_HEADER_CANDIDATES) {
			String ipList = request.getHeader(header);
			if (ipList != null && ipList.length() != 0 && !Constants.UNKNOWN.equalsIgnoreCase(ipList)) {
				ip = ipList.split(Constants.COMMA)[0];
			}
		}
		if (ip == null) {
			ip = request.getRemoteAddr();
		}
		String requestURL = request.getRequestURL().toString();
		String requestURI = request.getRequestURI();
		String queryString = request.getQueryString();
		String referer = request.getHeader(Constants.REFERER);

		String userAgent = request.getHeader(Constants.USER_AGENT);

		final Capabilities capabilities = parser.parse(userAgent);
		final String browser = capabilities.getBrowser();
		final String browserType = capabilities.getBrowserType();
		final String browserMajorVersion = capabilities.getBrowserMajorVersion();
		final String deviceType = capabilities.getDeviceType();
		final String platform = capabilities.getPlatform();
		final String platformVersion = capabilities.getPlatformVersion();

		String method = request.getMethod();

		LocalDateTime timestamp = LocalDateTime.now();
		PortalActivitiesDTO portalActivitiesDTO = new PortalActivitiesDTO();
		portalActivitiesDTO.setBrowser(browser);
		portalActivitiesDTO.setBrowserMajorVersion(browserMajorVersion);
		portalActivitiesDTO.setBrowserType(browserType);
		portalActivitiesDTO.setDeviceType(deviceType);
		portalActivitiesDTO.setIpAddress(ip);

		portalActivitiesDTO.setLoggedTime(CommonConstants.FORMATTER_LOG.format(timestamp));
		portalActivitiesDTO.setPlatform(platform);
		portalActivitiesDTO.setPlatformVersion(platformVersion);
		portalActivitiesDTO.setQueryString(queryString);
		portalActivitiesDTO.setReferer(referer);
		portalActivitiesDTO.setRequestMethod(method);
		portalActivitiesDTO.setRequestorProfileId(Long.parseLong(userId));
		portalActivitiesDTO.setRequestUri(requestURI);
		portalActivitiesDTO.setRequestUrl(requestURL);
		portalActivitiesDTO.setUserAgent(userAgent);
		// Get user language preference
		HttpSession session = request.getSession();
		Locale locale = null;
		if (session != null) {
			locale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		}
		if (locale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);

		}
		portalActivitiesDTO.setLanguage(locale.getLanguage());
		dashboardService.savePortalActivity(portalActivitiesDTO, locale);

		return true;
	}
}
