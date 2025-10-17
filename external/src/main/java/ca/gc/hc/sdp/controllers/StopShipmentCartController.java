package ca.gc.hc.sdp.controllers;

import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.StopShipmentRequestForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.StopShipmentRequestService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class StopShipmentCartController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(StopShipmentCartController.class);
	@Autowired
	private StopShipmentRequestService stopShipmentRequestService;
	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;
	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@RequestMapping(Constants.SS_CART_URL_MAPPING)
	public String displayCartPage(Model model, HttpSession session, Locale locale) {

		logger.debug("==displayCartPage==");
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, Constants.JS_SSCART);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		List<StopShipmentRequestDTO> draftRequests = stopShipmentRequestService
				.getDraftRequests(userDetails.getUserProfileId(), locale);

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.stopShipment.viewUnsubmitted.pageTitle", locale));
		model.addAttribute("cartForm", new StopShipmentRequestForm());
		model.addAttribute("draftRequests", draftRequests);

		return Constants.SS_CART_VIEW;
	}

	@RequestMapping(value = "/processStopShipmentRequests", method = RequestMethod.POST)
	public String processStopShipmentRequests(Model model, @ModelAttribute("cartForm") StopShipmentRequestForm cartForm,
			HttpSession session, Locale locale) {

		logger.debug("==processStopShipmentRequests==" + cartForm.toString());
		// TODO if no action, return to different page depends on action
		// if action=submit, change all records for (this userProfileId + status=draft)
		// to status=active
		// in DB
		// if action=cancelAll, delete all records for this userProfileId and which
		// status=draft from DB
		// if action=delete, just delete this record
		// action success/fail will redirect/go to different pages
		return redirectTo(Constants.SS_CART_URL_MAPPING);
	}

}
