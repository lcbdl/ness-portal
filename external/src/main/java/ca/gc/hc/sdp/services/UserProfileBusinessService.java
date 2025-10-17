package ca.gc.hc.sdp.services;

import static ca.gc.hc.sdp.constants.Constants.PROFILE_NO_GATEWAY;

import java.security.Principal;
import java.util.Arrays;
import java.util.Locale;

import javax.annotation.PostConstruct;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.json.JSONObject;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.core.env.Environment;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContext;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.context.HttpSessionSecurityContextRepository;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.support.RequestContextUtils;

import ca.gc.hc.pathfinder.PathfinderApplicationConstants;
import ca.gc.hc.pathfinder.common.service.constants.GenericServiceKeyNameConstants;
import ca.gc.hc.pathfinder.service.model.GenericServiceModel;
import ca.gc.hc.pathfinder.service.model.GenericServiceModelAPI;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Service
public class UserProfileBusinessService {

	private static final Logger logger = LoggerFactory.getLogger(UserProfileBusinessService.class);

	boolean bypassingSecureGateway; // if true, bypass SG login and bypass API call for CustomUserDetails, use local
									// test data instead

	@Autowired
	private LocalTestDataBusinessService localTestDataService;

	@Autowired
	private Environment environment;

	@PostConstruct
	private void postConstruct() {
		bypassingSecureGateway = Arrays.stream(this.environment.getActiveProfiles())
				.anyMatch(PROFILE_NO_GATEWAY::equals);
	}

	public boolean hasSessionLoginInformation(final HttpSession session) {
		final String email = (String) session.getAttribute(Constants.EMAIL);
		if (email == null || email.isEmpty()) {
			logger.error(getClass().getName() + "::hasSessionLoginInformation: Missing session user email.");
			return false;
		}

		final String firstName = (String) session.getAttribute(Constants.FIRST_NAME);
		if (firstName == null || firstName.isEmpty()) {
			logger.error(getClass().getName() + "::hasSessionLoginInformation: Missing session user first name.");
			return false;
		}

		final String lastName = (String) session.getAttribute(Constants.LAST_NAME);
		if (lastName == null || lastName.isEmpty()) {
			logger.error(getClass().getName() + "::hasSessionLoginInformation: Missing session user last name.");
			return false;
		}

		final String sgAccountId = (String) session.getAttribute(Constants.USER_ID);
		if (sgAccountId == null || sgAccountId.isEmpty()) {
			logger.error(getClass().getName()
					+ "::hasSessionLoginInformation: Missing session user secure gateway account id.");
			return false;
		}

		return true;
	}

	// Get user language preference from secure gateway
	public Locale getSgLanguagePreference(final HttpServletRequest request, final HttpServletResponse response) {

		final Locale sgLocale = Locale.CANADA; // default locale is English
		final Cookie[] cookies = request.getCookies();
		if (cookies != null) {
			for (final Cookie cookie : cookies) {
				if (cookie.getName().equals(Constants.LANGUAGE_COOKIE)) {
					if (cookie.getValue().equals(Constants.FRENCH)) {
						return Locale.CANADA_FRENCH; // is French
					}

					return sgLocale; // is English
				}
			}
		}
		return sgLocale; // No cookie, default to English
	}

	// Setting the language preference with the locale provided by secure gateway
	public void setUserLanguagePreference(final HttpServletRequest request, final HttpServletResponse response,
			final Locale locale) {

		final LocaleResolver localeResolver = RequestContextUtils.getLocaleResolver(request);
		localeResolver.setLocale(request, response, locale);

	}

	public void setUserLocaleToSession(final HttpSession session, final Locale locale) {
		if (locale.equals(Locale.CANADA_FRENCH)
				|| locale.getLanguage().equals(new Locale(Constants.FRENCH_TWO_CHARS).getLanguage())) {
			session.setAttribute(Constants.SESSION_LOCALE, Locale.CANADA_FRENCH);
		} else {
			session.setAttribute(Constants.SESSION_LOCALE, Locale.CANADA);
		}
	}

	public boolean hasSetSgAccountId(final HttpSession session, final GenericServiceModelAPI nameGsm) {
		try {
			final String sgAccountId = getSgAccountIdFromPrincipal(nameGsm);

			if (sgAccountId == null || sgAccountId.isEmpty()) {
				logger.error(getClass().getName() + "::hasSetSgAccountId: Missing secure gateway account id.");
				return false;
			}

			session.setAttribute(Constants.USER_ID, sgAccountId);

			return true;

		} catch (final Exception ex) {
			logger.error(getClass().getName()
					+ "::hasSetSgAccountId: Unable to get secure gateway account id from profile.");
			return false;
		}
	}

	public String getSgAccountIdFromPrincipal(GenericServiceModelAPI nameGsm) {
		final String sgAccountId = GenericServiceModel
				.fromGSMJSONString(nameGsm.getReferenceObject().getString(PathfinderApplicationConstants._ACCOUNT))
				.getString(GenericServiceKeyNameConstants.ID.getValue());
		return sgAccountId;

	}

	private boolean hasSetProfileFirstName(final HttpSession session, final JSONObject profileFields) {
		try {
			final String firstName = profileFields.getString(Constants.FIRST_NAME);
			if (firstName == null || firstName.isEmpty()) {
				logger.error(getClass().getName() + "::hasSetProfileFirstName: Missing secure gateway first name.");
				return false;
			}

			session.setAttribute(Constants.FIRST_NAME, firstName);

			return true;

		} catch (final Exception ex) {
			logger.error(getClass().getName()
					+ "::hasSetProfileFirstName: Unable to get secure gateway user first name from profile.");
			return false;
		}
	}

	private boolean hasSetProfileLastName(final HttpSession session, final JSONObject profileFields) {
		try {
			final String lastName = profileFields.getString(Constants.LAST_NAME);
			if (lastName == null || lastName.isEmpty()) {
				logger.error(getClass().getName() + "::hasSetProfileLastName: Missing secure gateway last name.");
				return false;
			}

			session.setAttribute(Constants.LAST_NAME, lastName);

			return true;

		} catch (final Exception ex) {
			logger.error(getClass().getName()
					+ "::hasSetProfileLastName: Unable to get secure gateway user last name from profile.");
			return false;
		}
	}

	private boolean hasSetProfileEmail(final HttpSession session, final JSONObject profileFields) {
		try {
			final String email = profileFields.getString(Constants.EMAIL);
			if (email == null || email.isEmpty()) {
				logger.error(getClass().getName() + "::hasSetProfileEmail: Missing secure gateway email address.");
				return false;
			}

			session.setAttribute(Constants.EMAIL, email);

			return true;

		} catch (final Exception ex) {
			logger.error(getClass().getName()
					+ "::hasSetProfileEmail: Unable to get secure gateway email address from profile.");
			return false;
		}
	}

	public boolean hasCurrentUserDetails(final HttpSession session, final Principal securityPrincipal) {
		if (bypassingSecureGateway) {
			return true;
		}

		if (securityPrincipal != null && securityPrincipal instanceof UsernamePasswordAuthenticationToken) {
			if (((UsernamePasswordAuthenticationToken) securityPrincipal).getPrincipal() instanceof CustomUserDetails) {
				return true;
			}
		}
		return false;
	}

	// when running on server, after SecurityGateway login,
	// CustomAuthenticationFilter replaces the
	// principal with CustomUserDetails in Spring security SecurityContextHolder
	// when running locally for development, and we don't have a SG VM running, we
	// have to bypass SG
	// login and use fake CustomUserDetails data
	public CustomUserDetails getCurrentUserDetails() {
		CustomUserDetails userDetails = null;
		if (bypassingSecureGateway) {
			userDetails = localTestDataService.getUserDetailsTestData();
		} else {
			SecurityContext securityContext = SecurityContextHolder.getContext();
			if (securityContext == null || securityContext.getAuthentication() == null) {
				ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder
						.currentRequestAttributes();
				securityContext = (SecurityContext) attr.getRequest().getSession()
						.getAttribute(HttpSessionSecurityContextRepository.SPRING_SECURITY_CONTEXT_KEY);

			}
			Authentication authentication = securityContext.getAuthentication();
			try {
				userDetails = (CustomUserDetails) authentication.getPrincipal();
			} catch (Exception e) {
				logger.debug(getClass().getName() + "fail to get current user details.");
			}
		}
		logger.debug(
				getClass().getName() + "::getCurrentUserDetails==> bypassingSecureGateway is {}, currentUser is {}",
				bypassingSecureGateway, userDetails);
		return userDetails;
	}
}
