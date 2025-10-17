package ca.gc.hc.sdp.controllers;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpSession;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;

import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.DashboardService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@ControllerAdvice(assignableTypes = {DashboardController.class, HelpController.class,
		FileUploadManagementController.class, RequestsManagerController.class, AuthorizationController.class,
		ContactInformationController.class, RequestFormController.class,
		ReviewController.class}, annotations = RequestMapping.class)
public class RequestorsControl {

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private DashboardService dashboardService;

	@ModelAttribute
	public void addJurisdictionAttributes(Model model, HttpServletRequest request) {
		String crid = request.getParameter("crid");
		List<RequestorsDTO> requestors = new ArrayList<RequestorsDTO>();
		Locale locale = LocaleContextHolder.getLocale();
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		Boolean isAdmin = userDetails.isAdmin();
		HttpSession session = request.getSession();
		String cridInSession = (String) session.getAttribute("crid");
		if (crid == null) {
			if (cridInSession == null) {
				// use user's default FptId
				crid = userDetails.getFptId();
			} else {
				// Use crid from session
				crid = cridInSession;
			}
		}
		if (!crid.equals(cridInSession)) {
			// save crid in session when it is changed.
			session.setAttribute("crid", crid);
		}
		requestors = dashboardService.getRequestors(locale);

		HashMap<String, Boolean> flagAvailable = new HashMap<String, Boolean>();
		String homeFptId = userDetails.getFptId();
		String homeDescription = "";
		String currDescription = "";
		for (RequestorsDTO requestor : requestors) {
			Boolean present = false;
			// To be able to get french name if applicable
			if (requestor.getRequestorId().equals(homeFptId)) {
				homeDescription = requestor.getRequestorName();
			}
			if (requestor.getRequestorId().equals(crid)) {
				currDescription = requestor.getRequestorName();
			}
			for (String flagId : Constants.REQUESTOR_IDS) {
				if (requestor.getRequestorId().equals(flagId)) {
					present = true;
				}
			}
			flagAvailable.put(requestor.getRequestorId(), present);
		}

		model.addAttribute("requestors", requestors);
		// Gets changed in javascript on page load
		model.addAttribute("currentJurisdiction", new CodeDescriptionDTO(crid, currDescription));
		model.addAttribute("homeJurisdiction", new CodeDescriptionDTO(userDetails.getFptId(), homeDescription));
		model.addAttribute("isAdmin", isAdmin);
		model.addAttribute("flagAvailable", flagAvailable);
	}
}
