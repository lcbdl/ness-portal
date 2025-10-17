package ca.gc.hc.sdp.controllers;

import java.security.Principal;
import java.util.Locale;

import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class HomeController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(HomeController.class);

	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private Environment env;

	@Value("${operation.logoutURL:./SGLogout}")
	protected String securityGatewayLogoutUrl;

	// @Autowired
	// private SystemMessageBusinessService systemMessageBusinessService;

	// @RequestMapping(value = {Constants.ROOT_URL_MAPPING,
	// Constants.HOME_URL_MAPPING})
	public String welcome(final HttpServletRequest request, final HttpServletResponse response, final Model model,
			final HttpSession session, Locale locale, final Principal securityPrincipal) {

		addCustomCssToModel(model);

		// Set user language preference
		final Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}

		// uncomment it when need to get system messages
		// List<SystemMessage> systemMessages = this.systemMessageBusinessService
		// .getSystemMessages();
		// model.addAttribute("systemMessages", systemMessages);

		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("label.menu.home", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("label.menu.home", locale));

		CustomUserDetails userDetails = this.userProfileBusinessService.getCurrentUserDetails();
		String paragrah1 = this.screenDetailBusinessService.getResourceMessage("label.stopShipment.home.paragraph1",
				locale, userDetails.getUsername(), userDetails.getFptDescription(), userDetails.getPhoneNumber(),
				userDetails.getEmail());
		model.addAttribute("paragrah1", paragrah1);

		return Constants.HOME_VIEW;
	}

	// for future releases
	// @PostMapping(Constants.HOME_URL_MAPPING)
	// public ModelAndView submit(final Model model, final HttpSession session,
	// final Locale locale) {
	// session.setAttribute(Constants.SESSION_DISCLAIMER_AGREED, true);
	// return this.redirect("stop-shipment-search-options");
	// }
	//
	// @RequestMapping("/nojsHome")
	// public static String displayNojsHomePage() {
	// return "nojsHome";
	// }
	//
	// // TODO this is test codes, cleanup later
	// @RequestMapping("/manager/home")
	// public String displayRoleTestPage(final HttpServletRequest request,
	// final HttpServletResponse response, final Model model) {
	// this.addCustomCssToModel(model);
	// return "role-test";
	// }
	@RequestMapping(Constants.LOGOUT_URL)
	public ModelAndView displayRoleTestPage(Locale locale, final HttpServletRequest request,
			final HttpServletResponse response, HttpSession session) {
		session.invalidate();
		this.clearCookies(locale, response);
		return new ModelAndView("redirect:" + securityGatewayLogoutUrl);
	}

	private void clearCookies(Locale locale, HttpServletResponse response) {
		String cookieName = this.env.getProperty("pathfinder.secureGatewayDevModeCookieName");
		Cookie cookie = new Cookie(cookieName, (String) null);
		cookie.setMaxAge(0);
		cookie.setDomain(this.env.getProperty("pathfinder.SHARED_COOKIE_DOMAIN"));
		response.addCookie(cookie);
		String langCookieName = this.env.getProperty("pathfinder.LANGUAGE_COOKIE_NAME");
		Cookie langCookie = new Cookie(langCookieName, (String) null);
		langCookie.setMaxAge(0);
		langCookie.setDomain(this.env.getProperty("pathfinder.SHARED_COOKIE_DOMAIN"));
		response.addCookie(langCookie);

	}

}
