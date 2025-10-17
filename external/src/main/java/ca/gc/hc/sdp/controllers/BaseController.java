package ca.gc.hc.sdp.controllers;

import java.text.DateFormat;
import java.text.DecimalFormat;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;

import javax.inject.Provider;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.apache.tika.mime.MimeType;
import org.apache.tika.mime.MimeTypes;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.validation.FieldError;
import org.springframework.web.multipart.MaxUploadSizeExceededException;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.view.RedirectView;

import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.common.exception.RestException;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;
import ca.gc.hc.sdp.exception.FormFieldError;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.webflow.FormsControl;
import ca.gc.hc.sdp.models.webflow.RfaSubmission;
import ca.gc.hc.sdp.services.ClamAVService;
import ca.gc.hc.sdp.services.DashboardService;
import ca.gc.hc.sdp.services.LocalTestDataBusinessService;
import ca.gc.hc.sdp.services.SanitizationService;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

public class BaseController {

	protected static final Logger log = LoggerFactory.getLogger(BaseController.class);

	protected String userId = null;

	protected Boolean adminRole = new Boolean(false);

	@Autowired
	protected Provider<FormsControl> formsControl;

	@Autowired
	protected ScreenDetailBusinessService screenDetailBusinessService;

	@Autowired
	protected LocalTestDataBusinessService localTestDataBusinessService;

	@Autowired
	protected UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private DashboardService dashboardService;

	@Autowired
	private ClamAVService clamAVService;

	@Autowired
	private SanitizationService sanitizationService;

	protected void addCustomJsToModel(Model model) {
		model.addAttribute(Constants.JS_INCLUDES, Constants.JS_COMMON);
	}

	protected void addCustomJsToModel(Model model, String... jsFiles) {
		model.addAttribute(Constants.JS_INCLUDES, jsFiles);
	}

	protected void addModuleJsToModel(Model model, String... jsFiles) {
		model.addAttribute(Constants.JS_MODULES, jsFiles);
	}

	protected void addCustomCssToModel(Model model) {
		model.addAttribute(Constants.CSS_INCLUDES, Constants.CSS_INCLUDES_FILE);
	}

	protected void addCustomCssToModel(Model model, String... cssFiles) {
		model.addAttribute(Constants.CSS_INCLUDES, cssFiles);
	}

	protected void addCustomCssAndJsToModel(Model model) {
		addCustomJsToModel(model);
		addCustomCssToModel(model);
	}

	// TODO cleanup
	// protected CustomUserDetails getUserfromSession(HttpSession session) {
	// return (CustomUserDetails) session.getAttribute("user");
	// }
	//
	// protected String getUserFptfromSession(HttpSession session) {
	// CustomUserDetails userDetails = getUserfromSession(session);
	// return userDetails.getFptId();
	// }
	//
	// protected String getUserProfileIdfromSession(HttpSession session) {
	// CustomUserDetails userDetails = getUserfromSession(session);
	// return userDetails.getUserProfileId();
	// }

	protected ModelAndView redirect(String redirectUrlMapping) {
		RedirectView view = new RedirectView(redirectUrlMapping, true);
		view.setExposeModelAttributes(false);
		return new ModelAndView(view);
	}

	protected String getError404View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.404.title", locale));
		return Constants.ERROR_404_VIEW;
	}

	protected ModelAndView redirectError404View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.404.title", locale));
		return redirect(Constants.ERROR_404_VIEW);
	}

	protected ModelAndView redirectError409View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.409.title", locale));
		return redirect(Constants.ERROR_409_VIEW);
	}

	protected String getError409View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.409.title", locale));
		return Constants.ERROR_409_VIEW;
	}

	protected String getError500View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.500.title", locale));
		return Constants.ERROR_500_VIEW;
	}

	protected ModelAndView redirectError500View(Model model, Locale locale) {
		model.addAttribute(Constants.PAGE_TITLE, screenDetailBusinessService.getPageTitle("error.500.title", locale));
		return redirect(Constants.ERROR_500_VIEW);
	}

	protected String redirectTo(String urlMapping) {
		return Constants.REDIRECT + urlMapping;
	}

	protected String redirectToHome() {
		return redirectTo(Constants.HOME_URL_MAPPING);
	}

	protected String redirectTo(UrlMapping urlMapping, Locale locale) {
		return Constants.REDIRECT + getLanguageSpecificUrl(urlMapping, locale);
	}

	protected void setCurrentPage(Model model, String pageName) {
		model.addAttribute(Constants.CURRENT_PAGE, pageName);
	}

	protected String getMessageOrigin() {
		return this.getClass().getName() + ":";
	}

	@SuppressWarnings("unused")
	protected boolean isNumeric(String number) {
		try {
			Integer index = Integer.parseInt(number);
		} catch (Exception ex) {
			return false;
		}

		return true;
	}

	protected String get2DecimalsFormat(double number) {
		DecimalFormat df2 = new DecimalFormat("#.##");
		return df2.format(number);
	}

	protected ScanResultDTO getScanResult(String sha256) {
		ScanResultDTO scanResultDTO;
		try {
			scanResultDTO = clamAVService.checkScanCache(sha256);
		} catch (Exception ex) {
			return null;
		}
		return scanResultDTO;
	}

	protected boolean isScanResultClean(ScanResultDTO scanResultDTO) {
		if (scanResultDTO != null)
			return scanResultDTO.getClean();
		else
			return false;
	}

	protected boolean assessClamAVHealth() {
		return clamAVService.isHealthy();
	}

	protected void logAllSessionAttributes(HttpSession session) {

		Enumeration<String> keys = session.getAttributeNames();
		System.out.println("=========start==========");
		while (keys.hasMoreElements()) {
			String key = (String) keys.nextElement();
			System.out.println(key + ": " + session.getAttribute(key));
		}
		System.out.println("=========end==========");
	}

	public void setCurrentPage(String pageName) {
		formsControl.get().setCurrentPage(pageName);
	}

	public boolean isFormValid(String pageName) {
		return ((FormsControl) this.formsControl.get()).getFormPage(pageName).getFormValid();
	}

	public void setFormValid(boolean valid) {
		((FormsControl) this.formsControl.get()).getCurrentPage().setFormValid(valid);
	}

	public RfaSubmission getRfaSubmissionFromSession(HttpSession session) {
		return (RfaSubmission) session.getAttribute(Constants.RFA_MODEL);
	}

	protected RfaSubmission createNewSubmission(HttpSession session, Locale locale) {
		RfaSubmission rfaSubmission = new RfaSubmission();
		rfaSubmission.setFormLanguage(locale.getLanguage());

		session.setAttribute(Constants.RFA_MODEL, rfaSubmission);

		return rfaSubmission;
	}

	protected String getLanguageSpecificUrl(UrlMapping urlMapping, Locale locale) {
		String languageSpecificUrl = "fr".equals(locale.getLanguage())
				? Constants.URL_FRA + "/" + urlMapping.getFraUrl()
				: Constants.URL_ENG + "/" + urlMapping.getEngUrl();
		return "/" + languageSpecificUrl;
	}

	protected String getRequestorId(String requestorId) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		String fptId = StringUtils.trim(userDetails.getFptId());
		return StringUtils.isBlank(requestorId) ? fptId : (userDetails.isAdmin() ? requestorId : fptId);
	}

	protected SanitizationService createNewSanitizationService(HttpSession session) {
		session.setAttribute(Constants.SERVICE_SANITIZATION, sanitizationService);
		return sanitizationService;
	}

	protected void validateSubmittedForm(Model model, BindingResult bindingResult, Locale locale) {
		if (bindingResult != null) {
			List<FieldError> fieldErrors = bindingResult.getFieldErrors();
			for (FieldError fieldError : fieldErrors) {
				String field = fieldError.getField();
				String message = screenDetailBusinessService.getResourceMessage(fieldError.getDefaultMessage(), locale);
				log.debug(field + ": " + message + ", rejected value: " + fieldError.getRejectedValue());
				model.addAttribute(field + "_message", message);
				model.addAttribute("formHasError", true);
			}
		}
	}

	protected Map validateSubmittedForm(BindingResult bindingResult, Locale locale) {
		Map<String, List<FormFieldError>> errorsByField = new HashMap<String, List<FormFieldError>>();
		if (bindingResult != null) {
			List<FieldError> fieldErrors = bindingResult.getFieldErrors();
			for (FieldError fieldError : fieldErrors) {
				String field = fieldError.getField();
				String defaultMessage = fieldError.getDefaultMessage();
				String message = screenDetailBusinessService.getResourceMessage(defaultMessage, locale);
				FormFieldError formFieldError = new FormFieldError();
				formFieldError.setFieldName(field);
				defaultMessage = defaultMessage.substring(defaultMessage.lastIndexOf(".") + 1);
				formFieldError.setDefaultMessage(defaultMessage);
				formFieldError.setMessage(message);
				formFieldError.setRejectedValue(fieldError.getRejectedValue());
				errorsByField.computeIfAbsent(field, k -> new ArrayList<>()).add(formFieldError);
				log.debug(field + ": " + message + ", rejected value: " + fieldError.getRejectedValue());
			}
		}
		return errorsByField;
	}

	protected String retrieveRequestorId(String requestorId) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		userId = StringUtils.trim(userDetails.getUserProfileId());
		adminRole = userDetails.isAdmin();
		String fptId = StringUtils.trim(userDetails.getFptId());
		return StringUtils.isBlank(requestorId) ? fptId : (adminRole ? requestorId : fptId);
	}

	protected void transformRequestAttachmentDTO(List requestAttachmentsDTOList) {
		MimeTypes allTypes = MimeTypes.getDefaultMimeTypes();
		DateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
		requestAttachmentsDTOList.forEach(ra -> {
			Map raDTO = (Map) ra;

			try {
				MimeType mimeType = allTypes.forName(raDTO.get("mimeType").toString());
				raDTO.put("fileType", mimeType.getExtension().substring(1).toUpperCase());
			} catch (Exception e) {
				raDTO.put("fileType", raDTO.get("mimeType").toString());
			}
			if (raDTO.get("lastUpdateDate") instanceof Double) {
				raDTO.put("modified", sdf.format(new Date(((Double) raDTO.get("lastUpdateDate")).longValue())));
			} else {
				raDTO.put("modified", sdf.format(new Date((Long) raDTO.get("lastUpdateDate"))));
			}
		});
	}

	@Autowired
	private MessageSource messageSource;

	protected String getResourceMessage(String code) {
		try {
			MessageSourceAccessor accessor = new MessageSourceAccessor(messageSource);
			return accessor.getMessage(code);
		} catch (Exception ex) {
			BaseController.log.error(
					getClass().getName() + "::getResourceMessage: Unable to get resource string for code: " + code);
			return null;
		}
	}

	protected ResponseEntity<String> handleException(Exception ex) {
		BaseController.log.error(getClass().getName() + "::handleException: ", ex);
		if (ex instanceof NumberFormatException) {
			return new ResponseEntity<String>(getResourceMessage("400"), HttpStatus.BAD_REQUEST);
		} else if (ex instanceof NoSuchElementException) {
			return new ResponseEntity<String>(getResourceMessage("404"), HttpStatus.NOT_FOUND);
		} else if (ex instanceof MaxUploadSizeExceededException) {
			return new ResponseEntity<String>(getResourceMessage("400"), HttpStatus.BAD_REQUEST);
		} else if (ex instanceof RestException) {
			RestException re = (RestException) ex;
			if ("400".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResponseBody(re), HttpStatus.BAD_REQUEST);
			} else if ("409".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResponseBody(re), HttpStatus.CONFLICT);
			} else if ("404".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResourceMessage("404"), HttpStatus.NOT_FOUND);
			}
		}
		return new ResponseEntity<String>(getResourceMessage("500"), HttpStatus.INTERNAL_SERVER_ERROR);
	}

	private String getResponseBody(RestException re) {
		StringBuilder sb = new StringBuilder();
		sb.append(getResourceMessage(re.getHttpStatus()));
		for (String error : re.getErrors()) {
			sb.append("\n  ");
			sb.append(getResourceMessage(error));
		}
		BaseController.log.error(getClass().getName() + "::handleException: " + sb.toString());
		return sb.toString();
	}

}
