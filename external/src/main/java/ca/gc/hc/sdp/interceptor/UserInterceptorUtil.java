package ca.gc.hc.sdp.interceptor;

import static ca.gc.hc.sdp.common.constants.CommonConstants.FORMATTER_LOG;
import static ca.gc.hc.sdp.constants.Constants.COMMA;
import static ca.gc.hc.sdp.constants.Constants.IP_HEADER_CANDIDATES;
import static ca.gc.hc.sdp.constants.Constants.REFERER;
import static ca.gc.hc.sdp.constants.Constants.SESSION_LOCALE;
import static ca.gc.hc.sdp.constants.Constants.UNKNOWN;
import static ca.gc.hc.sdp.constants.Constants.USER_AGENT;

import java.io.IOException;
import java.time.LocalDateTime;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import com.blueconic.browscap.Capabilities;
import com.blueconic.browscap.ParseException;
import com.blueconic.browscap.UserAgentParser;
import com.blueconic.browscap.UserAgentService;

import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.FileService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

public final class UserInterceptorUtil {

	private static final Logger logger = LoggerFactory.getLogger(UserInterceptorUtil.class);

	private static UserAgentParser parser;

	private static String[] browscaps = {null, null, null, null, null, null};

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

	private UserInterceptorUtil() {
	}

	private static HttpServletRequest getHttpServletRequest() {
		ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder
				.currentRequestAttributes();
		return servletRequestAttributes.getRequest();
	}

	private static HttpServletResponse getHttpServletResponse() {
		ServletRequestAttributes servletRequestAttributes = (ServletRequestAttributes) RequestContextHolder
				.currentRequestAttributes();
		return servletRequestAttributes.getResponse();
	}

	public static Long requestorProfileId(UserProfileBusinessService userProfileBusinessService) {
		CustomUserDetails customUserDetails = userProfileBusinessService.getCurrentUserDetails();
		String userId = customUserDetails.getUserProfileId();
		return Long.parseLong(userId);
	}

	public static String ipAddress() {
		String ip = null;
		for (String header : IP_HEADER_CANDIDATES) {
			String ipList = getHttpServletRequest().getHeader(header);
			if (ipList != null && ipList.length() != 0 && !UNKNOWN.equalsIgnoreCase(ipList)) {
				ip = ipList.split(COMMA)[0];
			}
		}
		if (ip == null) {
			ip = getHttpServletRequest().getRemoteAddr();
		}
		return ip;
	}

	public static String requestUri() {
		if (getHttpServletRequest() == null)
			return null;
		return getHttpServletRequest().getRequestURI();
	}

	public static String requestUrl() {
		if (getHttpServletRequest() == null)
			return null;
		StringBuffer stringBuffer = getHttpServletRequest().getRequestURL();
		if (stringBuffer == null)
			return null;
		return stringBuffer.toString();
	}

	public static String queryString() {
		if (getHttpServletRequest() == null)
			return null;
		return getHttpServletRequest().getQueryString();
	}

	public static String referer() {
		if (getHttpServletRequest() == null)
			return null;
		return getHttpServletRequest().getHeader(REFERER);
	}

	public static String requestMethod() {
		if (getHttpServletRequest() == null)
			return null;
		return getHttpServletRequest().getMethod();
	}

	public static String loggedTime() {
		LocalDateTime timestamp = LocalDateTime.now();
		return FORMATTER_LOG.format(timestamp);
	}

	public static String userAgent() {
		if (getHttpServletRequest() == null)
			return null;
		return getHttpServletRequest().getHeader(USER_AGENT);
	}

	public static String[] browscaps() {
		String userAgent = userAgent();
		if (userAgent != null) {
			Capabilities capabilities = parser.parse(userAgent);
			if (capabilities != null) {
				browscaps[0] = capabilities.getBrowser();
				browscaps[1] = capabilities.getBrowserType();
				browscaps[2] = capabilities.getBrowserMajorVersion();
				browscaps[3] = capabilities.getDeviceType();
				browscaps[4] = capabilities.getPlatform();
				browscaps[5] = capabilities.getPlatformVersion();
			}
		}
		return browscaps;
	}

	public static String language(UserProfileBusinessService userProfileBusinessService) {
		if (getHttpServletRequest() == null)
			return null;
		HttpSession session = getHttpServletRequest().getSession();
		if (session == null)
			return null;
		Locale locale = (Locale) session.getAttribute(SESSION_LOCALE);
		if (locale == null) {
			locale = userProfileBusinessService.getSgLanguagePreference(getHttpServletRequest(),
					getHttpServletResponse());
		}
		return locale.getLanguage();
	}

	public static String fileName(ScanResultDTO scanResultDTO) {
		if (scanResultDTO == null)
			return null;
		return scanResultDTO.getFilename();
	}

	public static String fileType(ScanResultDTO scanResultDTO) {
		if (scanResultDTO == null)
			return null;
		String filename = scanResultDTO.getFilename();
		if (filename == null)
			return null;
		return FileService.getExtensionByFilename(filename);
	}

}