package ca.gc.hc.sdp.controllers;

import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.web.servlet.error.ErrorController;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

// override ErrorController in order to add the custom CSS file to the error page
@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class CustomErrorController extends BaseController implements ErrorController {

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@RequestMapping(Constants.ERROR_URL_MAPPING)
	public String displayHelpPage(Model model, HttpSession session, Locale locale) {
		// addCustomCssToModel(model);
		// addCustomJsToModel(model, "/js/menu.js");
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		return Constants.ERROR_VIEW;
	}

}
