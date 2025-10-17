package ca.gc.hc.sdp.controllers;

import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;

@Controller
public class RequestsManagerController extends BaseController {

	@RequestMapping({"/requests-manager", "/requests-manager/**"})
	public String displaySolidJsDeliverySite(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {

		// Set user language preference
		Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/menu.js");

		addCustomCssToModel(model, "/css/custom.css", "/solidjs/assets/index.css");
		addModuleJsToModel(model, "/solidjs/assets/index.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);

		String userName = userDetails.getUsername();
		String nameArray[] = userName.split(" ");
		String firstName = nameArray[0];
		String lastName = nameArray[nameArray.length - 1];

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestsManager", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestsManager.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("firstName", firstName);
		model.addAttribute("lastName", lastName);
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("userLocale", locale);
		return "dashboard/requests-manager";
	}
}
