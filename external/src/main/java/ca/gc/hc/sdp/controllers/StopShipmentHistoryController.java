package ca.gc.hc.sdp.controllers;

import java.util.ArrayList;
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
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.StopShipmentRequestForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.StopShipmentRequestService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class StopShipmentHistoryController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(StopShipmentHistoryController.class);
	@Autowired
	private StopShipmentRequestService stopShipmentRequestService;
	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;
	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@RequestMapping(Constants.SS_HISTORY_URL_MAPPING)
	public String displayHistoryPage(Model model, HttpSession session, Locale locale) throws Exception {

		logger.debug("==displayHistoryPage==");
		addCustomCssToModel(model);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		List<StopShipmentRequestDTO> historySSRequestDTOs = stopShipmentRequestService
				.getRequestsHistory(userDetails.getFptId(), locale);

		List<StopShipmentRequestDTO> activeRequests = new ArrayList<StopShipmentRequestDTO>();
		List<StopShipmentRequestDTO> inactiveRequests = new ArrayList<StopShipmentRequestDTO>();

		for (StopShipmentRequestDTO ssRequestDTO : historySSRequestDTOs) {
			if (CommonConstants.STATUS_ACTIVE.equalsIgnoreCase(ssRequestDTO.getStatusId())) {
				activeRequests.add(ssRequestDTO);
			} else {
				inactiveRequests.add(ssRequestDTO);
			}
		}

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.stopShipment.history.pageTitle", locale));
		model.addAttribute("activeRequests", activeRequests);
		model.addAttribute("inactiveRequests", inactiveRequests);
		model.addAttribute("historyForm", new StopShipmentRequestForm());

		return Constants.SS_HISTORY_VIEW;
	}

	@RequestMapping(value = "/cancelStopShipmentRequests", method = RequestMethod.POST)
	public String cancelStopShipmentRequests(Model model,
			@ModelAttribute("historyForm") StopShipmentRequestForm historyForm, HttpSession session, Locale locale) {

		logger.debug("==processStopShipmentRequests==" + historyForm.toString());
		// TODO change status to Inactive in DB, once returns true/success, redirect to
		// the history page
		return redirectTo(Constants.SS_HISTORY_VIEW);
	}

}
