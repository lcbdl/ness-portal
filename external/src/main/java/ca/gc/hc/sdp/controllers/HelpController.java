package ca.gc.hc.sdp.controllers;

import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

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
public class HelpController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(HelpController.class);

	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;
	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	// @RequestMapping(Constants.CONTACTUS_URL_MAPPING)
	public String displayContactUsPage(Model model, HttpSession session, Locale locale) {

		addCustomCssToModel(model);
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.contactUs", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("label.menu.contactUs", locale));
		return Constants.CONTACTUS_VIEW;
	}

	@RequestMapping(Constants.FAQ_URL_MAPPING)
	public String displayFaqPage(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {

		addCustomCssToModel(model);
		// addCustomJsToModel(model, Constants.JS_COMMON); seems to add a duplicate
		// common.js
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("label.menu.faq", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.faq.title", locale));

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		String fptId = StringUtils.trim(userDetails.getFptId());
		String crid = StringUtils.isBlank(currentRequestorId)
				? fptId
				: (userDetails.isAdmin() ? currentRequestorId : fptId);
		HelpController.logger.debug("current requestor id: [" + crid + "]");

		model.addAttribute("ptOgdId", fptId);
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		return Constants.FAQ_VIEW;
	}
}
