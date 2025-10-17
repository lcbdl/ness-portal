package ca.gc.hc.sdp.controllers;

import java.util.List;
import java.util.Locale;

import javax.servlet.http.HttpSession;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.mvc.support.RedirectAttributes;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.StopShipmentRequestByProductGroupForm;
import ca.gc.hc.sdp.forms.StopShipmentRequestByProductItemForm;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.StopShipmentRequestService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class StopShipmentProductController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(StopShipmentProductController.class);

	@Autowired
	private StopShipmentRequestService stopShipmentRequestService;
	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;

	@Value("${operation.ppeProductGroupsURL}")
	protected String ppeProductGroupsURL;

	@RequestMapping("/stop-shipment-search-options")
	public String displaySearchOptionPage(Model model, HttpSession session, Locale locale) {
		addCustomCssToModel(model);

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.stopShipment.searchOption.pageTitle", locale));

		return "stopShipment/searchOptions";
	}

	@RequestMapping("/stop-shipment-by-item")
	public String displayRequestByProductItemPage(Model model, HttpSession session, Locale locale) {
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, Constants.JS_SSDATATABLE);

		StopShipmentRequestByProductItemForm productListForm = new StopShipmentRequestByProductItemForm();

		List<ProductDTO> productDTOs = stopShipmentRequestService.getProductMasterList(locale);
		if (productDTOs == null) {
			logger.error("displayRequestByProductItemPage: productDTOs is null ");
			return getError500View(model, locale);
		}

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.stopShipment.byItem.pageTitle", locale));
		model.addAttribute("productListForm", productListForm);
		model.addAttribute("productList", productDTOs);

		return "stopShipment/requestByProductItem";
	}

	@RequestMapping("/stop-shipment-by-grouping")
	public String displayRequestByProductGroupPage(Model model, HttpSession session, Locale locale) {

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, Constants.JS_SSGROUPING);

		StopShipmentRequestByProductGroupForm requestByProductGroupForm = new StopShipmentRequestByProductGroupForm();

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.stopShipment.byGrouping.pageTitle", locale));
		model.addAttribute("requestByProductGroupForm", requestByProductGroupForm);
		model.addAttribute("ppeProductURL", ppeProductGroupsURL);

		return "stopShipment/requestByProductGroup";
	}

	@RequestMapping("/saveItemRequestToCart")
	public ModelAndView saveItemRequestToCart(Model model,
			@ModelAttribute("productListForm") StopShipmentRequestByProductItemForm productListForm,
			HttpSession session, Locale locale, RedirectAttributes redirectAttributes) {

		logger.debug("==saveItemRequestToCart==" + productListForm.toString());
		// TODO unique the shopping cart records??, do it in which MVC layer?
		RequestHeaderDTO requestHeaderDTO = stopShipmentRequestService.convertProductItemFormToDTO(productListForm,
				session, locale);

		if (stopShipmentRequestService.postRequests(requestHeaderDTO, locale)) {
			return redirect(Constants.SS_CART_URL_MAPPING);
		} else {
			logger.error("saveItemRequestToCart: error occured ");
			return redirect(Constants.ERROR_500_VIEW);
		}
	}

	@RequestMapping("/saveGroupingRequestToCart")
	public ModelAndView saveGroupingRequestToCart(Model model,
			@ModelAttribute("requestByProductGroupForm") StopShipmentRequestByProductGroupForm productGroupForm,
			HttpSession session, Locale locale) {

		logger.debug("==saveGroupingRequestToCart==" + productGroupForm.toString());

		RequestHeaderDTO requestHeaderDTO = stopShipmentRequestService.convertProductGroupFormToDTO(productGroupForm,
				session, locale);

		if (stopShipmentRequestService.postRequests(requestHeaderDTO, locale)) {
			return redirect(Constants.SS_CART_URL_MAPPING);
		} else {
			logger.error("saveGroupingRequestToCart: error occured ");
			return redirect(Constants.ERROR_500_VIEW);
		}
	}

}
