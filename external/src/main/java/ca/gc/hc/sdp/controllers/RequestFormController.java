package ca.gc.hc.sdp.controllers;

import static ca.gc.hc.sdp.constants.Constants.DEFAULT_FLAG;

import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;

import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.MasterListDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;
import ca.gc.hc.sdp.forms.RequestForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.paging.FilterCriterion;
import ca.gc.hc.sdp.models.webflow.RfaSubmission;
import ca.gc.hc.sdp.services.DashboardService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class RequestFormController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(RequestFormController.class);

	@Autowired
	private DashboardService dashboardService;

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@RequestMapping(value = {"requestForm", "/en/requestForm", "/fr/requestForm"})
	public String requestForm(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "15") Integer pageSize,
			@RequestParam(defaultValue = "productType,desc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {
		logger.debug("== requestForm ==");

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/menu.js", "/js/rfaRequestForm.js", "/js/doajax.js",
				"/js/datatables/paginateSimple.js", "/js/datatables/sortSimple.js", "/js/datatables/filterSimple.js");

		setCurrentPage(Constants.VIEW_RFA_REQUEST_FORM);
		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);

		if (rfaSubmission == null) {
			rfaSubmission = createNewSubmission(session, locale);
		} else {
			rfaSubmission.setFormLanguage(locale.getLanguage());
		}

		RequestForm requestForm = populateRequestFormFromModel(rfaSubmission, locale);

		List<FilterCriterion> filterCriteria = createApiFilters(requestForm);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = getRequestorId(currentRequestorId);
		RequestFormController.logger.debug("current requestor id: [" + crid + "]");

		Map<String, String> productTypeMap = dashboardService.getRequestForAssistanceProductType(crid, locale);

		Map<String, String> productCategoryMap = new LinkedHashMap<String, String>();
		String productTypeId = requestForm.getProductTypeId();
		if (productTypeId.length() > 0)
			productCategoryMap = dashboardService.getRequestForAssistanceProductCategoryByProductTypeId(productTypeId,
					locale);

		Map<String, String> productManufacturerMap = dashboardService.getRequestForAssistanceProductManufacturer(crid,
				locale);

		Map<String, String> attributeMap = dashboardService.getRequestForAssistanceProductAttributes(crid, locale,
				requestForm.getProductTypeId(), requestForm.getProductCategoryId(), requestForm.getProductSizeId(),
				requestForm.getProductQualityId(), requestForm.getManufacturerId());

		Map<String, String> modelNumberMap = dashboardService.getRequestForAssistanceProductModels(crid, locale,
				requestForm.getProductTypeId(), requestForm.getProductCategoryId(), requestForm.getProductSizeId(),
				requestForm.getProductQualityId(), requestForm.getManufacturerId(),
				requestForm.getProductAttributeId());

		List masterListDTOs = new ArrayList<MasterListDTO>();
		Long totalElements = 0L;
		String globalFilterValue = requestForm.getGlobal_filter();
		boolean blankGlobalFilter = StringUtils.isBlank(globalFilterValue);
		if (!blankGlobalFilter)
			searchBy = globalFilterValue;
		boolean anyFilterSelected = filterCriteria.size() > 0 || !blankGlobalFilter;
		if (anyFilterSelected) {
			PageResultDTO pageResultDTO = dashboardService.getMasterList(crid, locale, pageNo, pageSize, sortBy,
					filterCriteria, createApiSearch(searchBy));
			masterListDTOs = pageResultDTO.getData();
			totalElements = pageResultDTO.getTotalElements();
		}

		boolean anyAssetSelected = false;
		if (requestForm.getSelectedAssets() != null && requestForm.getSelectedAssets().size() > 0)
			anyAssetSelected = true;
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.requestForAssistance", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.requestForAssistance.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("requestForm", requestForm);
		model.addAttribute("defaultRequestorFlag", DEFAULT_FLAG);

		model.addAttribute("productType", productTypeMap);
		model.addAttribute("productCategory", productCategoryMap);
		model.addAttribute("productManufacturer", productManufacturerMap);
		model.addAttribute("attribute", attributeMap);
		model.addAttribute("modelNumber", modelNumberMap);

		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("masterList", masterListDTOs);
		model.addAttribute("searchBy", searchBy);
		model.addAttribute("totalElements", totalElements);
		model.addAttribute("anyFilterSelected", anyFilterSelected);
		model.addAttribute("anyAssetSelected", anyAssetSelected);
		model.addAttribute("crid", crid);

		return "assistanceRequest/rfaRequestForm";
	}

	@RequestMapping("/requestFormSubmitPage")
	public String requestFormSubmit(Model model, HttpSession session, @ModelAttribute RequestForm requestForm,
			Locale locale) {

		RfaSubmission rfaSubmission = getRfaSubmissionFromSession(session);
		processRequestFormSubmitedForm(rfaSubmission, requestForm);

		return redirectTo("/" + UrlMapping.rfaReviewPage.getEngUrl());
	}

	private RequestForm populateRequestFormFromModel(RfaSubmission rfaSubmission, Locale locale) {
		RequestForm requestForm = new RequestForm();
		if (rfaSubmission != null) {
			requestForm.setAssistanceTypeCode(rfaSubmission.getAssistanceType());
			requestForm.setProductTypeId(rfaSubmission.getProductType());
			requestForm.setProductCategoryId(rfaSubmission.getProductCategory());

			requestForm.setProductSizeId(rfaSubmission.getProductSize());
			requestForm.setProductQualityId(rfaSubmission.getProductQuality());
			requestForm.setManufacturerId(rfaSubmission.getManufacturer());

			requestForm.setProductAttributeId(rfaSubmission.getProductAttribute());
			requestForm.setProductModelId(rfaSubmission.getProductModel());

			requestForm.setCurrentRequestorId(rfaSubmission.getRequestorId());
			requestForm.setGlobal_filter(rfaSubmission.getSearchBy());

			requestForm.setSelectedAssets(rfaSubmission.getAssetDTOs());
		}
		return requestForm;
	}

	private void processRequestFormSubmitedForm(RfaSubmission rfaSubmission, RequestForm requestForm) {
		RequestFormController.logger.debug("" + requestForm);
		rfaSubmission.setAssistanceType(requestForm.getAssistanceTypeCode());
		rfaSubmission.setProductType(requestForm.getProductTypeId());
		rfaSubmission.setProductCategory(requestForm.getProductCategoryId());

		rfaSubmission.setProductSize(requestForm.getProductSizeId());
		rfaSubmission.setProductQuality(requestForm.getProductQualityId());
		rfaSubmission.setManufacturer(requestForm.getManufacturerId());

		rfaSubmission.setProductAttribute(requestForm.getProductAttributeId());
		rfaSubmission.setProductModel(requestForm.getProductModelId());

		String crid = getRequestorId(requestForm.getCurrentRequestorId());
		RequestFormController.logger.debug("current requestor id: [" + crid + "]");

		rfaSubmission.setRequestorId(crid);
		rfaSubmission.setSearchBy(requestForm.getGlobal_filter());

		rfaSubmission.setAssetDTOs(requestForm.getSelectedAssets());
	}

	private List<FilterCriterion> createApiFilters(RequestForm requestForm) {
		List<FilterCriterion> filterCriteria = new ArrayList<FilterCriterion>();

		String productTypeId = requestForm.getProductTypeId();
		if (!StringUtils.isBlank(productTypeId))
			filterCriteria.add(new FilterCriterion("productTypeId", "=", productTypeId));

		String productCategoryId = requestForm.getProductCategoryId();
		if (!StringUtils.isBlank(productCategoryId))
			filterCriteria.add(new FilterCriterion("productCategoryId", "=", productCategoryId));

		String productSizeId = requestForm.getProductSizeId();
		if (!StringUtils.isBlank(productSizeId))
			filterCriteria.add(new FilterCriterion("productSizeId", "=", productSizeId));

		String productQualityId = requestForm.getProductQualityId();
		if (!StringUtils.isBlank(productQualityId))
			filterCriteria.add(new FilterCriterion("productQualityId", "=", productQualityId));

		String manufacturerId = requestForm.getManufacturerId();
		if (!StringUtils.isBlank(manufacturerId))
			filterCriteria.add(new FilterCriterion("manufacturerId", "=", manufacturerId));

		String productAttributeId = requestForm.getProductAttributeId();
		if (!StringUtils.isBlank(productAttributeId))
			filterCriteria.add(new FilterCriterion("productAttributeId", "=", productAttributeId));

		String productModelId = requestForm.getProductModelId();
		if (!StringUtils.isBlank(productModelId))
			filterCriteria.add(new FilterCriterion("productModelId", "=", productModelId));

		return filterCriteria;
	}

	private FilterCriterion createApiSearch(String keyword) {
		if (StringUtils.isBlank(keyword)) {
			return null;
		}
		return new FilterCriterion("searchBy", "=", keyword);
	}

}
