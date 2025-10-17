package ca.gc.hc.sdp.controllers;

import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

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
import ca.gc.hc.sdp.common.dtos.RFAAssetDTO;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;
import ca.gc.hc.sdp.models.webflow.RfaSubmission;
import ca.gc.hc.sdp.services.RFAService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class ReviewController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(ReviewController.class);

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private RFAService rfaService;

	@RequestMapping(value = {"review", "/en/review", "/fr/review"})
	public String review(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		logger.debug("== review ==");

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/menu.js", "/js/rfaReview.js", "/js/requestForAssistance.js",
				"/js/dataTables.select.min.js");

		String crid = getRequestorId(currentRequestorId);
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());

		setCurrentPage(Constants.VIEW_RFA_REVIEW);
		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);

		model.addAttribute("needDate", rfaSubmission.getNeedDate());
		model.addAttribute("requestorProvinceAuthority", rfaSubmission.getRequestoriProvinceAuthority());
		model.addAttribute("requestorName", rfaSubmission.getContactName());
		model.addAttribute("contactEmail", rfaSubmission.getContactEmail());
		model.addAttribute("contactPhone", rfaSubmission.getContactPhoneNumber());
		model.addAttribute("receiverName", rfaSubmission.getReceiverName());
		model.addAttribute("receiverPhone", rfaSubmission.getReceiverPhoneNumber());

		model.addAttribute("attachmentList", rfaSubmission.getAttachments());
		model.addAttribute("crid", crid);

		String deliveryAddress = rfaSubmission.getStreetNumber() + " " + rfaSubmission.getStreetName() + ", "
				+ rfaSubmission.getCity() + ", " + rfaSubmission.getProvince() + ", " + rfaSubmission.getPostalCode();

		model.addAttribute("deliveryAddress", deliveryAddress);

		List<RFAAssetDTO> reviewAssets = rfaSubmission.getAssetDTOs();

		// either convert RFAAssetDTOs to a class that thymeleaf can use, or use it
		// directly

		model.addAttribute("reviewAssets", reviewAssets);

		return "assistanceRequest/rfaReview";
	}

	@RequestMapping("/ReviewFormSubmitPage")
	public String authorizationSubmit(Model model, HttpSession session, Locale locale) {

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);

		if (!isFormValid(Constants.VIEW_RFA_CONTACT_INFORMATION))
			return redirectTo("/" + UrlMapping.rfaContactInformationPage.getEngUrl());

		RFAResponseDTO response = rfaService.submitRFARequest(rfaSubmission,
				populateReviewFormForFileUUIDs(rfaSubmission), userDetails.getFptId(), locale.getLanguage());

		String redirect = "";

		if (response != null) { // should probably receive and check server status code here
			String confirmationId = "RFA-" + response.getRequestHeaderId().toString();
			model.addAttribute("confirmationId", confirmationId);

			session.removeAttribute(Constants.RFA_MODEL);

			redirect = "assistanceRequest/confirmation";
		} else {
			redirect = redirectTo(Constants.ERROR_500_VIEW);
		}

		return redirect;
	}

	private String[] populateReviewFormForFileUUIDs(RfaSubmission rfaSubmission) {
		String[] fileUUIDs = {};
		if (rfaSubmission != null) {
			List<FileDescriptor> fileAttachements = rfaSubmission.getAttachments();
			int size = fileAttachements.size();
			fileUUIDs = new String[size];
			for (int i = 0; i < size; i++) {
				fileUUIDs[i] = fileAttachements.get(i).getUuid();
			}
		}
		return fileUUIDs;
	}

}
