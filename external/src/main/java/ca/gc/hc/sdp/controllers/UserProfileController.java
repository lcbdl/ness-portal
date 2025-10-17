package ca.gc.hc.sdp.controllers;

import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class UserProfileController extends BaseController {

	private static final Logger log = LoggerFactory.getLogger(UserProfileController.class);

	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;

	// for future release
	// @RequestMapping(Constants.USER_PROFILE_URL_MAPPING)
	public String displayPage(Model model, HttpSession session, Locale locale) {

		try {
			addCustomCssToModel(model);

			model.addAttribute(Constants.PAGE_TITLE,
					screenDetailBusinessService.getPageTitle("label.accountSettings.pageTitle", locale));

			return Constants.USER_PROFILE_VIEW;

		} catch (Exception ex) {
			log.error(getClass().getName() + "::displayPage: " + ex.getMessage());
			return getError500View(model, locale);
		}
	}
}
