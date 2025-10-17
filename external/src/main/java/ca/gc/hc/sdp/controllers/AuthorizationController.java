package ca.gc.hc.sdp.controllers;

/*import java.util.List;


import org.springframework.web.bind.annotation.GetMapping;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.multipart.MultipartFile;
*/
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;
import ca.gc.hc.sdp.forms.AuthorizationForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.webflow.RfaSubmission;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Controller
public class AuthorizationController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(AuthorizationController.class);

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@RequestMapping(value = {"authorization", "/en/authorization", "/fr/authorization"})
	public String authorization(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		logger.debug("== authorization ==");

		String crid = retrieveRequestorId(currentRequestorId);
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/menu.js", "/js/rfaAuthorization.js");

		setCurrentPage(Constants.VIEW_RFA_AUTHORIZATION);
		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);

		if (rfaSubmission == null) {
			rfaSubmission = createNewSubmission(session, locale);
		} else {
			rfaSubmission.setFormLanguage(locale.getLanguage());
		}

		AuthorizationForm authorizationForm = populateAuthorizationFormFromModel(rfaSubmission, locale);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("ptOgd", userDetails.getFptDescription());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("userPhoneNumber", userDetails.getPhoneNumber());
		model.addAttribute("authorizationForm", authorizationForm);
		model.addAttribute("crid", crid);

		return "assistanceRequest/rfaAuthorization";
	}

	@RequestMapping("/authorizationSubmitPage")
	public String authorizationSubmit(Model model, HttpSession session,
			@ModelAttribute AuthorizationForm authorizationForm, Locale locale) {

		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);
		processAuthorizationSubmitedForm(rfaSubmission, authorizationForm);

		// return redirectTo(UrlMapping.rfaContactInformationPage, locale);
		return redirectTo("/" + UrlMapping.rfaContactInformationPage.getEngUrl());
	}

	private AuthorizationForm populateAuthorizationFormFromModel(RfaSubmission rfaSubmission, Locale locale) {
		AuthorizationForm authorizationForm = new AuthorizationForm();

		if (rfaSubmission != null) {
			authorizationForm.setSubmitAuthorized(rfaSubmission.getAuthorized());
		}

		return authorizationForm;
	}

	private void processAuthorizationSubmitedForm(RfaSubmission rfaSubmission, AuthorizationForm authorizationForm) {
		rfaSubmission.setAuthorized(authorizationForm.getSubmitAuthorized());
	}

}
