package ca.gc.hc.sdp.controllers;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.regex.Pattern;

import javax.servlet.http.HttpSession;
import javax.validation.Valid;

import org.owasp.validator.html.PolicyException;
import org.owasp.validator.html.ScanException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;
import ca.gc.hc.sdp.forms.ContactInformationForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;
import ca.gc.hc.sdp.models.webflow.RfaSubmission;
import ca.gc.hc.sdp.services.FileService;
import ca.gc.hc.sdp.services.RFAService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class ContactInformationController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(ContactInformationController.class);

	@Autowired
	private RFAService rfaService;

	@Autowired
	private FileService fileService;

	@PostMapping(value = "/contactInformationPost")
	public String contactInformationSubmit(Model model,
			@Valid @ModelAttribute("ContactInformationForm") ContactInformationForm contactInformationForm,
			BindingResult bindingResult, HttpSession session, Locale locale)
			throws ScanException, PolicyException, ClassNotFoundException, IllegalAccessException {
		logger.debug("== contactInformationPost == Form has errors: " + bindingResult.hasErrors());
		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);
		// save model to session
		processContactInformationFormSubmit(rfaSubmission, contactInformationForm);
		if (bindingResult.hasErrors()) {
			rfaSubmission.setContactInformationBindingResult(bindingResult);
			setFormValid(false);
			return redirectTo("/" + UrlMapping.rfaContactInformationPage.getEngUrl());
		} else {
			rfaSubmission.setContactInformationBindingResult(null);
			setFormValid(true);
		}

		if (contactInformationForm.getFileScanError()) {
			setFormValid(false);
			return redirectTo("/" + UrlMapping.rfaContactInformationPage.getEngUrl());
		}

		return redirectTo("/" + UrlMapping.rfaRequestFormPage.getEngUrl());
	}

	@RequestMapping(value = {"contactInformation", "/en/contactInformation", "/fr/contactInformation"})
	public String contactInformation(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		logger.debug("== contactInformation ==");

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/menu.js", "/js/fileupload.js",
				"/js/rfaContactInformation.js");

		setCurrentPage(Constants.VIEW_RFA_CONTACT_INFORMATION);
		createNewSanitizationService(session);
		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);

		String crid = retrieveRequestorId(currentRequestorId);

		if (rfaSubmission == null) {
			rfaSubmission = createNewSubmission(session, locale);
		} else {
			rfaSubmission.setFormLanguage(locale.getLanguage());
			validateSubmittedForm(model, rfaSubmission.getContactInformationBindingResult(), locale);
		}

		ContactInformationForm contactInformationForm = populateContactInformationFormFromModel(rfaSubmission, locale);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));
		model.addAttribute("clamAVOnline", true);
		model.addAttribute("areFilesClean", true);
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("crid", crid);

		List<String> listProvincialAuthorities = Arrays.asList("Alberta", "British Columbia", "Manitoba",
				"New Brunswick", "Newfoundland", "Northwest Territories", "Nova Scotia", "Nunavut", "Ontario",
				"Prince Edward Island", "Quebec", "Saskatchewan", "Yukon", "Indigenous Services Canada",
				"Canadian Armed Forces (DND)", "Correctional Services Canada", "Global Affairs Canada");
		model.addAttribute("listProvincialAuthorities", listProvincialAuthorities);
		model.addAttribute("contactInformationForm", contactInformationForm);
		return "assistanceRequest/rfaContactInformation";
	}

	private boolean isValidUUID(String str) {
		Pattern UUID_REGEX_PATTERN = Pattern.compile("^[{]?[0-9a-fA-F]{8}-([0-9a-fA-F]{4}-){3}[0-9a-fA-F]{12}[}]?$");
		if (str == null) {
			return false;
		}
		return UUID_REGEX_PATTERN.matcher(str).matches();
	}

	private List<FileDescriptor> processFileDescriptors(ContactInformationForm contactInformationForm) {
		List<FileDescriptor> fileDescriptors = new ArrayList<>();
		List<String> fileUUIDs = contactInformationForm.getFileUUIDs();
		List<String> fileNames = contactInformationForm.getFileNames();
		int i = 0;
		if (fileUUIDs == null || fileNames == null)
			return fileDescriptors;
		for (String fileUUID : fileUUIDs) {
			if (isValidUUID(fileUUID)) {
				FileDescriptor fileDescriptor = new FileDescriptor(fileUUID, fileNames.get(i));
				fileDescriptors.add(fileDescriptor);
			} else {
				contactInformationForm.setFileScanError(true);
			}
			i++;
		}
		return fileDescriptors;
	}

	private <T> List<T> union(List<T> list1, List<T> list2) {
		Set<T> set = new HashSet<T>();
		set.addAll(list1);
		set.addAll(list2);
		return new ArrayList<T>(set);
	}

	private void processContactInformationFormSubmit(RfaSubmission rfaSubmission,
			ContactInformationForm contactInformationForm) {
		rfaSubmission.setPredeterminedQuestions(contactInformationForm.getPredeterminedQuestions());
		rfaSubmission.setNeedDate(contactInformationForm.getSuppliesRequestForDate());
		rfaSubmission.setRfaDate(contactInformationForm.getRfaDate());
		// request date?
		String provAuth = "";
		for (String prov : contactInformationForm.getProvincialAuthority()) {
			provAuth += prov + ",";
		}
		if (provAuth.length() > 0)
			provAuth = provAuth.substring(0, provAuth.length() - 1);
		rfaSubmission.setRequestoriProvinceAuthority(provAuth);
		rfaSubmission.setContactName(contactInformationForm.getRequestorName());
		rfaSubmission.setRequestorAuthority(contactInformationForm.getRequestorAuthority());
		rfaSubmission.setContactEmail(contactInformationForm.getRequestorEmailAddress());
		rfaSubmission.setContactPhoneNumber(contactInformationForm.getRequestorPhoneNumber());
		rfaSubmission.setReceiverName(contactInformationForm.getDeliveryName());
		rfaSubmission.setReceiverPhoneNumber(contactInformationForm.getDeliveryPhoneNumber());
		rfaSubmission.setStreetNumber(contactInformationForm.getStreetNumber());
		rfaSubmission.setStreetName(contactInformationForm.getStreetName());
		rfaSubmission.setCity(contactInformationForm.getCity());
		rfaSubmission.setProvince(contactInformationForm.getProvince());
		rfaSubmission.setProvinceId(contactInformationForm.getProvinceId());
		rfaSubmission.setPostalCode(contactInformationForm.getPostalCode());
		rfaSubmission.setDeliverySpecification(contactInformationForm.getDeliverySpecification());
		rfaSubmission.setFileUUIDs(contactInformationForm.getFileUUIDs());
		rfaSubmission.setFileNames(contactInformationForm.getFileNames());
		List<FileDescriptor> newAttachments = processFileDescriptors(contactInformationForm);
		if (!newAttachments.isEmpty()) {
			rfaSubmission.setAttachments(union(newAttachments, rfaSubmission.getAttachments()));
		}
		rfaSubmission.setFileScanError(contactInformationForm.getFileScanError());

	}

	private ContactInformationForm populateContactInformationFormFromModel(RfaSubmission rfaSubmission, Locale locale) {
		ContactInformationForm contactInformationForm = new ContactInformationForm();

		if (rfaSubmission != null) {
			contactInformationForm.setPredeterminedQuestions(rfaSubmission.getPredeterminedQuestions());
			contactInformationForm.setSuppliesRequestForDate(rfaSubmission.getNeedDate());
			contactInformationForm.setRfaDate(rfaSubmission.getRfaDate());

			String[] provAuth = new String[0];

			if (rfaSubmission.getRequestoriProvinceAuthority() != null) {
				provAuth = rfaSubmission.getRequestoriProvinceAuthority().split(",");
			}
			contactInformationForm.setProvincialAuthority(provAuth);
			contactInformationForm.setRequestorName(rfaSubmission.getRequestorName());
			contactInformationForm.setRequestorAuthority(rfaSubmission.getRequestorAuthority());
			contactInformationForm.setRequestorEmailAddress(rfaSubmission.getContactEmail());
			contactInformationForm.setRequestorPhoneNumber(rfaSubmission.getContactPhoneNumber());
			contactInformationForm.setDeliveryName(rfaSubmission.getReceiverName());
			contactInformationForm.setDeliveryPhoneNumber(rfaSubmission.getReceiverPhoneNumber());
			contactInformationForm.setStreetNumber(rfaSubmission.getStreetNumber());
			contactInformationForm.setStreetName(rfaSubmission.getStreetName());
			contactInformationForm.setCity(rfaSubmission.getCity());
			contactInformationForm.setProvince(rfaSubmission.getProvince());
			contactInformationForm.setPostalCode(rfaSubmission.getPostalCode());
			contactInformationForm.setDeliverySpecification(rfaSubmission.getDeliverySpecification());
			contactInformationForm.setFileUUIDs(rfaSubmission.getFileUUIDs());
			contactInformationForm.setFileNames(rfaSubmission.getFileNames());
			contactInformationForm.setAttachments(rfaSubmission.getAttachments());
			contactInformationForm.setFileScanError(rfaSubmission.getFileScanError());
		}

		return contactInformationForm;
	}

}
