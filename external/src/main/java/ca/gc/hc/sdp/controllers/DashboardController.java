package ca.gc.hc.sdp.controllers;

import java.beans.Introspector;
import java.beans.PropertyDescriptor;
import java.io.IOException;
import java.time.LocalDate;
import java.time.Year;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.Base64;
import java.util.HashMap;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Properties;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import java.util.stream.IntStream;
import java.util.stream.Stream;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.MediaType;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.HandlerMapping;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsDTO;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedDTO;
import ca.gc.hc.sdp.common.util.BinaryArrayGsonUtil;
import ca.gc.hc.sdp.config.MimeConfig;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.forms.CalendarEventForm;
import ca.gc.hc.sdp.forms.DocMgrFolderForm;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.models.MasterListFilters;
import ca.gc.hc.sdp.models.paging.Column;
import ca.gc.hc.sdp.models.paging.Direction;
import ca.gc.hc.sdp.models.paging.FilterCriterion;
import ca.gc.hc.sdp.models.paging.Order;
import ca.gc.hc.sdp.models.paging.Page;
import ca.gc.hc.sdp.models.paging.PagingRequest;
import ca.gc.hc.sdp.models.paging.Search;
import ca.gc.hc.sdp.services.DashboardService;
import ca.gc.hc.sdp.services.DocStorageService;
import ca.gc.hc.sdp.services.EventFolderService;
import ca.gc.hc.sdp.services.EventTypesService;
import ca.gc.hc.sdp.services.FileService;
import ca.gc.hc.sdp.services.ResponseHubService;
import ca.gc.hc.sdp.services.ScreenDetailBusinessService;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class DashboardController extends BaseController {

	private static final Logger logger = LoggerFactory.getLogger(DashboardController.class);

	private static final int DOWNLOAD_MAX = 100000;

	private static final Map<String, String> TABLE_FILTER = initMap();
	@Autowired
	private DashboardService dashboardService;
	@Autowired
	private ScreenDetailBusinessService screenDetailBusinessService;
	@Autowired
	private UserProfileBusinessService userProfileBusinessService;
	@Autowired
	private FileService fileService;
	@Autowired
	private DocStorageService docStorageService;
	@Autowired
	private ResponseHubService responseHubService;
	// @Value("${operation.dashboard.ppeRequestors}")
	// protected String dashboardPPERequestorsURL;
	@Autowired
	private MimeConfig mimeConfig;
	@Autowired
	private EventFolderService eventFolderService;
	@Autowired
	private EventTypesService eventTypesService;
	@Value("${operation.dashboard.defaultEventFolderId}")
	protected Long defaultEventFolderId;

	private static Map<String, String> initMap() {
		Map<String, String> map = new HashMap<>();
		map.put("productTypes", "productType");
		map.put("productCategories", "category");
		map.put("suppliers", "supplier");
		map.put("sizes", "size");
		map.put("qualities", "quality");

		map.put("statuses", "status");
		map.put("models", "model");

		map.put("assetType", "productTypeId");
		map.put("productCategory", "productCategoryId");
		map.put("productSize", "productSizeId");
		map.put("productQuality", "productQualityId");
		map.put("manufacturer", "manufacturerId");
		map.put("productAttribute", "productAttributeId");
		map.put("productModel", "productModelId");

		return map;
	}

	@RequestMapping(value = {Constants.DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING,
			Constants.DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING_FR})
	public String displayFutureExpectedShipmentsPage(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "25") Integer pageSize,
			@RequestParam(defaultValue = "shippedDate,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("==displayFutureExpectedShipmentsPage==");
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "js/futureExpected.js", "/js/menu.js", "js/doajax.js",
				"js/datatables/paginateSimple.js", "js/datatables/sortSimple.js", "js/datatables/filterSimple.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		DashboardController.logger.debug("filters: [" + filters + "]");

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		PageResultDTO pageResultDTO = dashboardService.getFutureExpectedShipments(crid, locale, pageNo, pageSize,
				sortBy, createApiFilters(filters, model), createApiSearch(searchBy));
		List futureExpectedShippmentDTOs = pageResultDTO.getData();
		FutureExpectedShippmentFieldsDTO futureExpectedShippmentFieldsDTO = dashboardService
				.getFutureExpectedShippmentFields(crid, locale);
		/*
		 * Integer totalPages = dashboardService.getTotalPages(); Long totalElements =
		 * dashboardService.getTotalElements(); Long totalFilteredElements =
		 * dashboardService.getTotalFilteredElements();
		 */
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.futureExpectedShipments", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.procurement.title", locale));

		model.addAttribute("currentYear", Year.now().getValue());
		model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("mode", null);
		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("totalPages", pageResultDTO.getTotalPages());
		model.addAttribute("totalElements", pageResultDTO.getTotalElements());
		model.addAttribute("totalFilteredElements", pageResultDTO.getTotalFilteredElements());
		model.addAttribute("futureExpectedShippments", futureExpectedShippmentDTOs);
		model.addAttribute("searchBy", searchBy);
		model.addAttribute("filters", futureExpectedShippmentFieldsDTO);

		return Constants.DASHBOARD_FUTURE_EXPECTED;
	}

	@RequestMapping(value = {Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING,
			Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING_FR})
	public String displayProductShippedPage(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "25") Integer pageSize,
			@RequestParam(defaultValue = "shippedDate,desc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("==displayProductsShippedPage==");
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "js/doajax.js", "/js/menu.js", "js/productsShipped.js",
				"js/datatables/paginateSimple.js", "js/datatables/sortSimple.js", "js/datatables/filterSimple.js",
				"js/dateFilter.js", "/js/datepicker/datepicker.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		DashboardController.logger.debug("filters: [" + filters + "]");

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		PageResultDTO pageResultDTO = dashboardService.getProductsShipped(crid, locale, pageNo, pageSize, sortBy, true,
				createApiFilters(filters, model), createApiSearch(searchBy));
		List prodShippedDTOs = pageResultDTO.getData();
		ProductShipmentFieldsDTO productShipmentFieldsDTO = dashboardService.getProductsShippedFields(crid, locale);
		/*
		 * Integer totalPages = dashboardService.getTotalPages();
		 * 
		 * Long totalElements = dashboardService.getTotalElements(); Long
		 * totalFilteredElements = dashboardService.getTotalFilteredElements();
		 */
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.productShipped", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.productshipped.title", locale));

		model.addAttribute("currentYear", Year.now().getValue());
		model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("mode", "/full");
		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("totalPages", pageResultDTO.getTotalPages());
		model.addAttribute("totalElements", pageResultDTO.getTotalElements());
		model.addAttribute("totalFilteredElements", pageResultDTO.getTotalFilteredElements());
		model.addAttribute("prodShipped", prodShippedDTOs);
		model.addAttribute("searchBy", searchBy);
		model.addAttribute("filters", productShipmentFieldsDTO);

		return Constants.DASHBOARD_PRODUCTS_SHIPPED;
	}

	@RequestMapping(value = {Constants.ROOT_URL_MAPPING, Constants.HOME_URL_MAPPING,
			Constants.DASHBOARD_TOTAL_SHIPPED_URL_MAPPING})
	public String displayTotalShippedPage(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {

		DashboardController.logger.debug("==displayTotalShippedPage==");

		// Set user language preference
		Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, Constants.JS_SSDATATABLE, "/js/menu.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		TotalShippedDTO totalShippedDTOS = dashboardService.getTotalShipped(crid, locale);

		DashboardKpisDTO dashboardKpisDTO = dashboardService.getDashboardKpis(crid, locale);

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.totalShipped", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.home.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("ptOgd", totalShippedDTOS.getFtpDescription());
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("totalShipped", totalShippedDTOS.getTotalShippedTableDTOList());
		model.addAttribute("dashboardKpis", dashboardKpisDTO);
		model.addAttribute("mode", null);
		return Constants.DASHBOARD_TOTAL_SHIPPED;
	}

	@RequestMapping(value = {Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING,
			Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR})
	public String displayCurrentAllocationsPage(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "25") Integer pageSize,
			@RequestParam(defaultValue = "status,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("==displayCurrentAllocationsPage==");
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "js/doajax.js", "js/menu.js", "js/currentAllocations.js",
				"js/datatables/paginateSimple.js", "js/datatables/sortSimple.js", "js/datatables/filterSimple.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		DashboardController.logger.debug("filters: [" + filters + "]");

		PageResultDTO pageResultDTO = dashboardService.getCurrentAllocations("", locale, pageNo, pageSize, sortBy,
				createApiFilters(filters, model), createApiSearch(searchBy));
		List<CurrentAllocationsDTO> currentAllocationDTOs = (List<CurrentAllocationsDTO>) pageResultDTO.getData();
		CurrentAllocationsFieldsDTO currentAllocationsFieldsDTO = dashboardService.getCurrentAllocationsFields("",
				locale);
		/*
		 * Integer totalPages = dashboardService.getTotalPages();
		 * 
		 * Long totalElements = dashboardService.getTotalElements();
		 * 
		 * Long totalFilteredElements = dashboardService.getTotalFilteredElements();
		 */
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.currentAllocations", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.allocationplan.title", locale));

		model.addAttribute("currentYear", Year.now().getValue());
		model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("mode", null);
		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("totalPages", pageResultDTO.getTotalPages());
		model.addAttribute("totalElements", pageResultDTO.getTotalElements());
		model.addAttribute("totalFilteredElements", pageResultDTO.getTotalFilteredElements());
		model.addAttribute("currentAllocations", currentAllocationDTOs);
		model.addAttribute("searchBy", searchBy);
		model.addAttribute("filters", currentAllocationsFieldsDTO);

		return Constants.DASHBOARD_CURRENT_ALLOCATIONS;
	}

	@RequestMapping(value = {Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING,
			Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING_FR})
	public String displayStopShipmentsPage(Model model, HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "25") Integer pageSize,
			@RequestParam(defaultValue = "status,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("==displayStopShipmentsPage==");
		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "js/stopShipments.js", "/js/menu.js", "js/doajax.js",
				"js/datatables/paginateSimple.js", "js/datatables/sortSimple.js", "js/datatables/filterSimple.js",
				"js/dateFilter.js", "/js/datepicker/datepicker.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		PageResultDTO pageResultDTO = dashboardService.getStopShipments(crid, locale, pageNo, pageSize, sortBy, true,
				createApiFilters(filters, model), createApiSearch(searchBy));
		List<StopShipRequestsDTO> stopShipmentDTOs = (List<StopShipRequestsDTO>) pageResultDTO.getData();
		StopShipmentsFieldsDTO stopShipmentsFieldsDTO = dashboardService.getStopShipmentsFields(crid, locale);
		/*
		 * Integer totalPages = dashboardService.getTotalPages();
		 * 
		 * Long totalElements = dashboardService.getTotalElements(); Long
		 * totalFilteredElements = dashboardService.getTotalFilteredElements();
		 */
		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.stopShipments", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.stopshipments.title", locale));

		model.addAttribute("currentYear", Year.now().getValue());
		model.addAttribute("currentDate", LocalDate.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd")));
		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("mode", "/full");
		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("stopShipments", stopShipmentDTOs);
		model.addAttribute("searchBy", searchBy);
		model.addAttribute("totalPages", pageResultDTO.getTotalPages());
		model.addAttribute("totalElements", pageResultDTO.getTotalElements());
		model.addAttribute("totalFilteredElements", pageResultDTO.getTotalFilteredElements());
		model.addAttribute("filters", stopShipmentsFieldsDTO);

		return Constants.DASHBOARD_STOP_SHIPMENTS;
	}

	@RequestMapping(value = {Constants.DASHBOARD_REQUEST_FOR_ASSISTANCE_URL_MAPPING})
	public String displayRequestForAssistancePage(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {

		DashboardController.logger.debug("==displayRequestForAssistancePage==");

		// Set user language preference
		Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/fileupload.js", "js/requestForAssistance.js", "/js/menu.js",
				Constants.JS_SSDATATABLE);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		String userName = userDetails.getUsername();
		String nameArray[] = userName.split(" ");
		String firstName = nameArray[0];
		String lastName = nameArray[nameArray.length - 1];

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.productShipped", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.productshipped.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("firstName", firstName);
		model.addAttribute("lastName", lastName);
		model.addAttribute("userEmail", userDetails.getEmail());

		return Constants.DASHBOARD_REQUEST_FOR_ASSISTANCE;
	}

	@RequestMapping(value = {Constants.DASHBOARD_RESPONSE_HUB_URL_MAPPING,
			Constants.DASHBOARD_RESPONSE_HUB_URL_MAPPING_FR})
	public String displayResponseHubPage(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "15") Integer pageSize,
			@RequestParam(defaultValue = "lastUpdateDate,desc") String sortBy) {

		DashboardController.logger.debug("==displayResponseHubPage==");

		// Set user language preference
		Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}

		addCustomCssToModel(model);

		addCustomJsToModel(model, Constants.JS_COMMON, "/js/fileupload.js", "js/responseHub.js", "/js/menu.js",
				"/js/fullCalendar/main.min.js", "/js/doajax.js", "/js/nationalDocumentRepository.js",
				"/js/responseHubCalendar.js", "/js/hover-box/hover-box.js", "/js/moment-with-locales.min.js",
				Constants.JS_SSDATATABLE, "js/datatables/paginateSimple.js", "/js/datepicker/datepicker.js",
				"js/datatables/sortSimple.js", "js/datatables/filterSimple.js");

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		DashboardController.logger.debug("current requestor profile id: [" + userDetails.getUserProfileId() + "]");

		String userName = userDetails.getUsername();
		String nameArray[] = userName.split(" ");
		String firstName = nameArray[0];
		String lastName = nameArray[nameArray.length - 1];

		List<DocMgrFoldersDTO> docMgrFoldersDTOList = eventFolderService
				.getEventsByStatus(Constants.ACTIVE_EVENT_STATUS_IDS, locale);
		model.addAttribute("docMgrFolders", docMgrFoldersDTOList);
		model.addAttribute("defaultEventFolderId", defaultEventFolderId);

		List<String> timeOptions = IntStream.range(0, 24).boxed().map(h -> {
			String hour = String.format("%02d", h);
			return Stream.of("00", "15", "30", "45").map(min -> hour + ":" + min).collect(Collectors.toList());
		}).flatMap(List::stream).collect(Collectors.toList());

		model.addAttribute("timeOptions", timeOptions);

		/*
		 * List<CalendarEventsDTO> calendarEventsDTOList =
		 * calendarEventService.getCalendarEventsByStatus(Constants.
		 * ACTIVE_CALENDAR_EVENT_STATUS_IDS); model.addAttribute("calendarEvents",
		 * calendarEventsDTOList); DateTimeFormatter startDateTimeFormatter =
		 * DateTimeFormatter.ofPattern(Constants.CALENDAR_EVENT_START_DATE_TIME_FORMAT);
		 * DateTimeFormatter endDateTimeFormatter =
		 * DateTimeFormatter.ofPattern(Constants.CALENDAR_EVENT_END_DATE_TIME_FORMAT);
		 * model.addAttribute("startDateTimeFormatter", startDateTimeFormatter);
		 * model.addAttribute("endDateTimeFormatter", endDateTimeFormatter);
		 */
		CalendarEventForm calendarEventForm = new CalendarEventForm();
		calendarEventForm.setEventStartTime("00:00");
		calendarEventForm.setEventEndTime("00:00");
		model.addAttribute("calendarEventForm", calendarEventForm);

		if (userDetails.isAdmin()) {
			DocMgrFolderForm docMgrFolderForm = new DocMgrFolderForm();
			model.addAttribute("docMgrFolderForm", docMgrFolderForm);

			List<EventTypesDTO> eventTypesDTO = eventTypesService.getEventTypes(locale);
			model.addAttribute("eventTypesList", eventTypesDTO);
		}

		List<RequestorProfilesDTO> memberDirectoryList = dashboardService.getRequestorsProfiles(locale);
		model.addAttribute("memberDirectoryList", memberDirectoryList);

		// List<RequestAttachmentsDTO> requestAttachmentsDTOList1 =
		// docStorageService.getFiles(locale);
		List<FilterCriterion> filterCriteria = new ArrayList<FilterCriterion>();
		FilterCriterion filterCriterion = new FilterCriterion("eventId", "=", "1");
		filterCriteria.add(filterCriterion);
		// List requestAttachmentsDTOList =
		// dashboardService.getResponseHubAttachments(locale, pageNo, pageSize, sortBy,
		// filterCriteria);
		PageResultDTO pageResultDTO = dashboardService.getResponseHubAttachments(locale, pageNo, pageSize, sortBy,
				filterCriteria);
		transformRequestAttachmentDTO(pageResultDTO.getData());
		model.addAttribute("requestAttachments", pageResultDTO.getData());
		model.addAttribute("mimeConfig", mimeConfig);

		Properties prop = new Properties();
		try {
			// get the mime properties for use in response hub page
			prop.load(DashboardController.class.getClassLoader().getResourceAsStream("mime.properties"));
		} catch (IOException ex) {
			ex.printStackTrace();
		}
		model.addAttribute("mimeProperties", prop);

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.nationalDocumentRepository", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.nationalDocumentRepository.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("firstName", firstName);
		model.addAttribute("lastName", lastName);
		model.addAttribute("userEmail", userDetails.getEmail());
		model.addAttribute("userLocale", locale);
		/*
		 * Integer totalPages = dashboardService.getTotalPages(); Long totalElements =
		 * dashboardService.getTotalElements(); Long totalFilteredElements =
		 * dashboardService.getTotalFilteredElements();
		 */
		model.addAttribute("mode", null);
		model.addAttribute("pageNo", pageNo);
		model.addAttribute("pageSize", pageSize);
		model.addAttribute("sortBy", sortBy);
		model.addAttribute("totalPages", pageResultDTO.getTotalPages());
		model.addAttribute("totalElements", pageResultDTO.getTotalElements());
		model.addAttribute("totalFilteredElements", pageResultDTO.getTotalFilteredElements());
		return Constants.DASHBOARD_RESPONSE_HUB;
	}

	@RequestMapping(value = {Constants.DASHBOARD_FILE_UPLOAD_MANAGEMENT_URL_MAPPING})
	public String displayFileUploadManagementPage(HttpServletRequest request, HttpServletResponse response, Model model,
			HttpSession session, Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {

		DashboardController.logger.debug("==displayFileUploadManagementPage==");

		// Set user language preference
		Locale sessionLocale = (Locale) session.getAttribute(Constants.SESSION_LOCALE);
		if (sessionLocale == null) {
			// if we don't have a locale in the session, then take the one from secure
			// gateway.
			// otherwise, use the one from the parameter.
			locale = userProfileBusinessService.getSgLanguagePreference(request, response);
			userProfileBusinessService.setUserLanguagePreference(request, response, locale);
			userProfileBusinessService.setUserLocaleToSession(session, locale);
		}

		addCustomCssToModel(model);
		addCustomJsToModel(model, Constants.JS_COMMON, "/js/fileupload.js", "js/fileUploadManagement.js", "/js/menu.js",
				Constants.JS_SSDATATABLE);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");

		String userName = userDetails.getUsername();
		String nameArray[] = userName.split(" ");
		String firstName = nameArray[0];
		String lastName = nameArray[nameArray.length - 1];

		model.addAttribute(Constants.PAGE_TITLE,
				screenDetailBusinessService.getPageTitle("label.menu.dashboard.fileUploadManagement", locale));
		model.addAttribute(Constants.CONTENT_TITLE,
				screenDetailBusinessService.getResourceMessage("application.fileUploadManagement.title", locale));

		model.addAttribute("ptOgdId", userDetails.getFptId());
		model.addAttribute("crid", crid);
		model.addAttribute("userName", userDetails.getUsername());
		model.addAttribute("firstName", firstName);
		model.addAttribute("lastName", lastName);
		model.addAttribute("userEmail", userDetails.getEmail());

		return Constants.DASHBOARD_FILE_UPLOAD_MANAGEMENT;
	}

	@RequestMapping(method = RequestMethod.GET, value = "/**/productAttributes")
	public @ResponseBody Map<String, String> getProductAttributes(Locale locale, HttpServletRequest request) {
		Map<String, String> productAttributes = new HashMap<>();

		String[] filters = generateFilterNameValuePairs(
				(String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE));

		String productTypeId = null;
		String productCategoryId = null;
		String productSizeId = null;
		String productQualityId = null;
		String manufacturerId = null;

		for (int i = 0; i < filters.length; i++) {
			switch (filters[i]) {
				case "productTypeId" :
					productTypeId = filters[i + 1];
					break;
				case "productCategoryId" :
					productCategoryId = filters[i + 1];
					break;
				case "productSizeId" :
					productSizeId = filters[i + 1];
					break;
				case "productQualityId" :
					productQualityId = filters[i + 1];
					break;
				case "manufacturerId" :
					manufacturerId = filters[i + 1];
					break;
				default :
					DashboardController.logger.debug("Filter value: [" + filters[i] + "]");
			}
		}
		productAttributes = dashboardService.getRequestForAssistanceProductAttributes("", locale, productTypeId,
				productCategoryId, productSizeId, productQualityId, manufacturerId);

		return productAttributes;
	}

	@RequestMapping(method = RequestMethod.GET, value = "/**/productModels")
	public @ResponseBody Map<String, String> getProductModels(Locale locale, HttpServletRequest request) {
		Map<String, String> productModels = new HashMap<>();

		String[] filters = generateFilterNameValuePairs(
				(String) request.getAttribute(HandlerMapping.PATH_WITHIN_HANDLER_MAPPING_ATTRIBUTE));

		String productTypeId = null;
		String productCategoryId = null;
		String productSizeId = null;
		String productQualityId = null;
		String manufacturerId = null;
		String productAttributeId = null;

		for (int i = 0; i < filters.length; i++) {
			switch (filters[i]) {
				case "productTypeId" :
					productTypeId = filters[i + 1];
					break;
				case "productCategoryId" :
					productCategoryId = filters[i + 1];
					break;
				case "productSizeId" :
					productSizeId = filters[i + 1];
					break;
				case "productQualityId" :
					productQualityId = filters[i + 1];
					break;
				case "manufacturerId" :
					manufacturerId = filters[i + 1];
					break;
				case "productAttributeId" :
					productAttributeId = filters[i + 1];
					break;
				default :
					DashboardController.logger.debug("Filter value: [" + filters[i] + "]");
			}
		}
		productModels = dashboardService.getRequestForAssistanceProductModels("", locale, productTypeId,
				productCategoryId, productSizeId, productQualityId, manufacturerId, productAttributeId);

		return productModels;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/productTypes",
			"/en/{filter}/{id}/productTypes", "/fr/{filter}/{id}/productTypes"})
	public @ResponseBody Map<String, String> getProductTypes(Locale locale, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id) {
		Map<String, String> productTypes = dashboardService.getRequestForAssistanceProductTypeByManufacturerId(id,
				locale);
		return productTypes;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/productTypes", "/en/productTypes", "/fr/productTypes"})
	public @ResponseBody Map<String, String> getProductTypes(Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productTypes = dashboardService.getRequestForAssistanceProductType(crid, locale);
		return productTypes;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/requestors/{crid}/{filter}/{id}/productCategories",
			"/en/requestors/{crid}/{filter}/{id}/productCategories",
			"/fr/requestors/{crid}/{filter}/{id}/productCategories"})
	public @ResponseBody Map<String, String> getProductCategories(Locale locale,
			@PathVariable("crid") final String currentRequestorId, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productCategories = dashboardService
				.getRequestForAssistanceProductCategoryByProductTypeId(id, locale);
		return productCategories;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/productCategories",
			"/en/{filter}/{id}/productCategories", "/fr/{filter}/{id}/productCategories"})
	public @ResponseBody Map<String, String> getProductCategories(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id) {

		Map<String, String> productCategories;

		if (filter.equals("productTypeId")) {
			productCategories = dashboardService.getRequestForAssistanceProductCategoryByProductTypeId(id, locale);
		} else {
			productCategories = dashboardService.getRequestForAssistanceProductCategoryByManufacturerId(id, locale);
		}

		return productCategories;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			"/productTypeId/{productTypeId}/manufacturerId/{manufacturerId}/productCategories",
			"/en/productTypeId/{productTypeId}/manufacturerId/{manufacturerId}/productCategories",
			"/fr/productTypeId/{productTypeId}/manufacturerId/{manufacturerId}/productCategories"})
	public @ResponseBody Map<String, String> getProductCategoriesByProductTypeAndManufacturer(Locale locale,
			@PathVariable("productTypeId") final String productTypeId,
			@PathVariable("manufacturerId") final String manufacturerId) {

		Map<String, String> productCategories = dashboardService
				.getRequestForAssistanceProductCategoryByProductTypeIdAndManufacturerId(productTypeId, manufacturerId,
						locale);

		return productCategories;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/productCategories", "/en/productCategories",
			"/fr/productCategories"})
	public @ResponseBody Map<String, String> getProductCategories(Locale locale,
			@RequestParam(value = "crid", required = false) String currentRequestorId) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productCategories = dashboardService.getRequestForAssistanceProductCategory(crid, locale);
		return productCategories;
	}

	@RequestMapping(method = RequestMethod.GET, value = "/requestors/{crid}/{filter}/{id}/productSizes")
	public @ResponseBody Map<String, String> getProductSizes(Locale locale,
			@PathVariable("crid") final String currentRequestorId, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productSizes = dashboardService.getRequestForAssistanceProductSizes(filter, id, null, null,
				locale);
		return productSizes;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/productSizes",
			"/en/{filter}/{id}/productSizes", "/fr/{filter}/{id}/productSizes"})
	public @ResponseBody Map<String, String> getProductSizes(Locale locale, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id) {
		Map<String, String> productSizes = dashboardService.getRequestForAssistanceProductSizes(filter, id, null, null,
				locale);
		return productSizes;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter1}/{id1}/{filter2}/{id2}/productSizes",
			"/en/{filter1}/{id1}/{filter2}/{id2}/productSizes", "/fr/{filter1}/{id1}/{filter2}/{id2}/productSizes"})
	public @ResponseBody Map<String, String> getProductSizes(Locale locale,
			@PathVariable("filter1") final String filter1, @PathVariable("id1") final String id1,
			@PathVariable("filter2") final String filter2, @PathVariable("id2") final String id2) {
		Map<String, String> productSizes = dashboardService.getRequestForAssistanceProductSizes(filter1, id1, filter2,
				id2, locale);
		return productSizes;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/requestors/{crid}/{filter}/{id}/productQuality",
			"/en/requestors/{crid}/{filter}/{id}/productQuality", "/fr/requestors/{crid}/{filter}/{id}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualities(Locale locale,
			@PathVariable("crid") final String currentRequestorId, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productQualities = dashboardService.getRequestForAssistanceProductQuality(filter, id, null,
				locale);
		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/productQuality",
			"/en/{filter}/{id}/productQuality", "/fr/{filter}/{id}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualities(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id) {
		Map<String, String> productQualities = dashboardService.getRequestForAssistanceProductQuality(filter, id, null,
				locale);
		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			"/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQuality",
			"/en/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQuality",
			"/fr/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualitiesBySizes(Locale locale,
			@PathVariable("crid") final String currentRequestorId, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id, @PathVariable("sizes") final String sizes) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productQualities = dashboardService.getRequestForAssistanceProductQuality(filter, id, sizes,
				locale);
		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/productSizes/{sizes}/productQuality",
			"/en/{filter}/{id}/productSizes/{sizes}/productQuality",
			"/fr/{filter}/{id}/productSizes/{sizes}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualitiesBySizes(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id,
			@PathVariable("sizes") final String sizes) {
		Map<String, String> productQualities = dashboardService.getRequestForAssistanceProductQuality(filter, id, sizes,
				locale);
		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{filter}/{id}/manufacturerId/{mId}/productQuality",
			"/en/{filter}/{id}/manufacturerId/{mId}/productQuality",
			"/fr/{filter}/{id}/manufacturerId/{mId}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualitiesByManufacturer(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id,
			@PathVariable("mId") final String mId) {
		Map<String, String> productQualities;

		if (filter.equals("productSizes")) {
			productQualities = dashboardService.getRequestForAssistanceProductQualityByManufacturer(null, null, id, mId,
					locale);
		} else {
			productQualities = dashboardService.getRequestForAssistanceProductQualityByManufacturer(filter, id, null,
					mId, locale);
		}

		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			"/{filter}/{id}/productSizes/{sizes}/manufacturerId/{mId}/productQuality",
			"/en/{filter}/{id}/productSizes/{sizes}/manufacturerId/{mId}/productQuality",
			"/fr/{filter}/{id}/productSizes/{sizes}/manufacturerId/{mId}/productQuality"})
	public @ResponseBody Map<String, String> getProductQualitiesByManufacturer(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id,
			@PathVariable("sizes") final String sizes, @PathVariable("mId") final String mId) {
		Map<String, String> productQualities = dashboardService
				.getRequestForAssistanceProductQualityByManufacturer(filter, id, sizes, mId, locale);
		return productQualities;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			"/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer",
			"/en/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer",
			"/fr/requestors/{crid}/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer"})
	public @ResponseBody Map<String, String> getProductManufacturers(Locale locale,
			@PathVariable("crid") final String currentRequestorId, @PathVariable("filter") final String filter,
			@PathVariable("id") final String id, @PathVariable("sizes") final String sizes,
			@PathVariable("qualities") final String qualities) {
		String crid = retrieveRequestorId(currentRequestorId);
		DashboardController.logger.debug("current requestor id: [" + crid + "]");
		Map<String, String> productManufacturers = dashboardService.getRequestForAssistanceProductManufacturers(filter,
				id, sizes, qualities, locale);
		return productManufacturers;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			"/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer",
			"/en/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer",
			"/fr/{filter}/{id}/productSizes/{sizes}/productQualities/{qualities}/productManufacturer"})
	public @ResponseBody Map<String, String> getProductManufacturers(Locale locale,
			@PathVariable("filter") final String filter, @PathVariable("id") final String id,
			@PathVariable("sizes") final String sizes, @PathVariable("qualities") final String qualities) {
		Map<String, String> productManufacturers = dashboardService.getRequestForAssistanceProductManufacturers(filter,
				id, sizes, qualities, locale);
		return productManufacturers;
	}

	@RequestMapping(method = RequestMethod.GET, value = {
			Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING + "/mssl/{attachmentId}",
			Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR + "/mssl/{attachmentId}"})
	public HttpEntity<byte[]> getManufacturerSpecSheetByAttachmentId(Locale locale,
			@PathVariable("attachmentId") final String attachmentId) {

		DashboardController.logger.debug("======== getManufacturerSpecSheetByAttachmentId [GET]========");
		MasterListAttachmentsDTO masterListAttachmentsDTO = dashboardService.getAttachmentById(attachmentId, locale);
		byte[] documentBody = BinaryArrayGsonUtil.gson.fromJson(masterListAttachmentsDTO.getAttachmentFile(),
				byte[].class);
		HttpHeaders header = generateHttpHeaders(documentBody, masterListAttachmentsDTO);
		return new HttpEntity<byte[]>(documentBody, header);
	}

	@RequestMapping(method = RequestMethod.GET, value = "/requestors/{requestorId}/{page}/{mode}/download")
	public @ResponseBody Page<?> requestorDownloadGET(Locale locale,
			@PathVariable("requestorId") final String requestorId, @PathVariable("page") final String page,
			@PathVariable("mode") final String mode, @RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy,
			@RequestParam(defaultValue = "shippedDate,asc") String sortBy) {

		DashboardController.logger.debug("======== dashboard [GET]========");

		PagingRequest pagingRequest = initPageRequest(0, DOWNLOAD_MAX, 1, sortBy, searchBy, filters);

		pagingRequest.setDownloadMode(mode);
		return downloadPage("/" + page, locale, pagingRequest, requestorId);
	}

	@RequestMapping(method = RequestMethod.GET, value = "/{page}/{mode}/download")
	public @ResponseBody Page<?> downloadGET(Locale locale, @PathVariable("page") final String page,
			@PathVariable("mode") final String mode, @RequestParam(defaultValue = "shippedDate,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("======== download [GET]========");

		DashboardController.logger.debug("======== searchBy ========" + searchBy);

		DashboardController.logger.debug("======== filter ========" + filters);

		PagingRequest pagingRequest = initPageRequest(0, DOWNLOAD_MAX, 1, sortBy, searchBy, filters);
		pagingRequest.setDownloadMode(mode);

		return downloadPage("/" + page, locale, pagingRequest, null);
	}

	@RequestMapping(method = RequestMethod.POST, value = "{page}/download")
	public @ResponseBody Page<?> downloadPOST(Locale locale, @PathVariable("page") final String page,
			@RequestBody PagingRequest pagingRequest) {

		DashboardController.logger.debug("==dashboard [POST]==");
		pagingRequest.setLength(DOWNLOAD_MAX);
		return downloadPage("/" + page, locale, pagingRequest, null);

	}

	@RequestMapping(method = RequestMethod.GET, value = "/requestors/{requestorId}/{page}/dashboard")
	public @ResponseBody Page<?> requestorDashboarGET(Locale locale,
			@PathVariable("requestorId") final String requestorId, @PathVariable("page") final String page,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "2") Integer pageSize,
			@RequestParam(defaultValue = "shippedDate,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("======== requestor dashboard [GET]========");

		DashboardController.logger.debug("======== requestor ========" + requestorId);

		DashboardController.logger.debug("======== filter ========" + filters);

		PagingRequest pagingRequest = initPageRequest(pageNo, pageSize, 1, sortBy, searchBy, filters);

		return createPage("/" + page, locale, pagingRequest, requestorId);
	}

	@RequestMapping(method = RequestMethod.GET, value = "/requestors/{requestorId}/{page}/{mode}/dashboard")
	public @ResponseBody Page<?> requestorDashboarGET(Locale locale,
			@PathVariable("requestorId") final String requestorId, @PathVariable("page") final String page,
			@PathVariable(value = "mode", required = false) String mode,
			@RequestParam(defaultValue = "0") Integer pageNo, @RequestParam(defaultValue = "2") Integer pageSize,
			@RequestParam(defaultValue = "shippedDate,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("======== requestor dashboard [GET]========");

		DashboardController.logger.debug("======== requestor ========" + requestorId);

		DashboardController.logger.debug("======== filter ========" + filters);

		PagingRequest pagingRequest = initPageRequest(pageNo, pageSize, 1, sortBy, searchBy, filters);

		if (mode != null)
			pagingRequest.setDownloadMode(mode);
		return createPage("/" + page, locale, pagingRequest, requestorId);
	}

	@RequestMapping(method = RequestMethod.GET, value = {"/{page}/{mode}/dashboard", "/en/{page}/{mode}/dashboard",
			"/fr/{page}/{mode}/dashboard"})
	public @ResponseBody Page<?> dashboarGET(Locale locale, @PathVariable("page") final String page,
			@PathVariable(required = false) final String mode, @RequestParam(defaultValue = "0") Integer pageNo,
			@RequestParam(defaultValue = "2") Integer pageSize,
			@RequestParam(defaultValue = "shippedDate,asc") String sortBy,
			@RequestParam(value = "filters", required = false) String filters,
			@RequestParam(value = "searchBy", required = false) String searchBy) {

		DashboardController.logger.debug("======== dashboard [GET]========");

		DashboardController.logger.debug("======== filter ========" + filters);

		DashboardController.logger.debug("======== mode ========" + mode);

		PagingRequest pagingRequest = initPageRequest(pageNo, pageSize, 1, sortBy, searchBy, filters);
		if (mode != null)
			pagingRequest.setDownloadMode(mode);

		return createPage("/" + page, locale, pagingRequest, null);
	}

	@RequestMapping(method = RequestMethod.POST, value = "{page}/dashboard")
	public @ResponseBody Page<?> dashboardPOST(Locale locale, @PathVariable("page") final String page,
			@RequestBody PagingRequest pagingRequest) {

		DashboardController.logger.debug("==dashboard [POST]==");

		return createPage("/" + page, locale, pagingRequest, null);

	}

	@RequestMapping(method = RequestMethod.GET, value = "/{page}/attachment/{attachmentId}/download")
	public HttpEntity<byte[]> downloadAttachment(@PathVariable("page") final String page, Locale locale,
			@PathVariable("attachmentId") final String attachmentId) {
		DashboardController.logger.debug("======== downloadAttachment [GET]========");
		RequestAttachmentsDTO requestAttachmentsDTO = dashboardService.getRequestAttachmentsDTOById(attachmentId,
				locale);
		byte[] documentBody = Base64.getDecoder().decode(requestAttachmentsDTO.getRequestAttachment());
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + requestAttachmentsDTO.getFileName());
		httpHeaders.setContentType(MediaType.parseMediaType(requestAttachmentsDTO.getMimeType()));
		httpHeaders.setContentLength(documentBody.length);
		return new HttpEntity<byte[]>(documentBody, httpHeaders);
	}

	private String[] generateFilterNameValuePairs(String uri) {
		DashboardController.logger.debug("==Filter Name Value Pairs ==");
		DashboardController.logger.debug("uri: [" + uri + "]");
		return StringUtils.split(uri, "/");
	}

	/**
	 * generate http headers by binary content
	 *
	 * @param content
	 *            byte[] binary content
	 * @return HttpHeaders
	 */
	private HttpHeaders generateHttpHeaders(byte[] content, MasterListAttachmentsDTO masterListAttachmentsDTO) {
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION,
				"attachment; filename=" + masterListAttachmentsDTO.getFileName());
		httpHeaders.setContentType(MediaType.parseMediaType(masterListAttachmentsDTO.getMimeType()));
		httpHeaders.setContentLength(content.length);
		return httpHeaders;
	}

	private Page<?> downloadPage(String page, Locale locale, PagingRequest pagingRequest, String requestorId) {
		Page<?> paging = null;
		switch (page) {
			case Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING :
			case Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING_FR :
				paging = downloadProductShippedPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING :
			case Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR :
				paging = downloadCurrentAllocationsPage(locale, pagingRequest);
				break;
			case Constants.DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING :
			case Constants.DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING_FR :
				paging = downloadFutureExpectedShipmentsPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING :
			case Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING_FR :
				paging = downloadStopShipmentsPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			default :
				DashboardController.logger.debug("==no page to get/post for [" + page + "]==");
		}
		return paging;
	}

	private Page<?> downloadProductShippedPage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<ProductShipmentDTO> prodShippedDTOs = new ArrayList<>();
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		String mode = pagingRequest.getDownloadMode();
		if (StringUtils.equals("full", mode))
			prodShippedDTOs = dashboardService.getProductsShipped(byRequestorId, locale);
		else {
			PageResultDTO pageResultDTO = dashboardService.getProductsShipped(byRequestorId, locale,
					pagingRequest.getStart(), pagingRequest.getLength(),
					pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), true,
					filters, createApiSearch(search.getValue()));
			prodShippedDTOs = (List<ProductShipmentDTO>) pageResultDTO.getData();
		}
		return createPage(prodShippedDTOs, pagingRequest);
	}

	private Page<?> downloadCurrentAllocationsPage(Locale locale, PagingRequest pagingRequest) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		List<CurrentAllocationsDTO> currentAllocationsDTO;
		if (pagingRequest.getDownloadMode().equals("full")) {
			currentAllocationsDTO = dashboardService.getCurrentAllocations("", locale);
		} else {
			PageResultDTO pageResultDTO = dashboardService.getCurrentAllocations("", locale, pagingRequest.getStart(),
					pagingRequest.getLength(),
					pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(),
					createApiFilters(pagingRequest.getFilters(), null),
					createApiSearch(pagingRequest.getSearch().getValue()));
			currentAllocationsDTO = (List<CurrentAllocationsDTO>) pageResultDTO.getData();
		}
		return createPage(currentAllocationsDTO, pagingRequest);
	}

	private Page<?> downloadFutureExpectedShipmentsPage(Locale locale, PagingRequest pagingRequest,
			String byRequestorId) {
		List<FutureExpectedShippmentDTO> futureExpectedShippmentDTO;
		if (pagingRequest.getDownloadMode().equals("full")) {
			futureExpectedShippmentDTO = dashboardService.getFutureExpectedShipments(byRequestorId, locale);
		} else {
			PageResultDTO pageResultDTO = dashboardService.getFutureExpectedShipments(byRequestorId, locale,
					pagingRequest.getStart(), pagingRequest.getLength(),
					pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(),
					createApiFilters(pagingRequest.getFilters(), null),
					createApiSearch(pagingRequest.getSearch().getValue()));
			futureExpectedShippmentDTO = (List<FutureExpectedShippmentDTO>) pageResultDTO.getData();
		}
		return createPage(futureExpectedShippmentDTO, pagingRequest);
	}

	private Page<?> downloadStopShipmentsPage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<StopShipRequestsDTO> stopShipRequestsDTO;
		if (pagingRequest.getDownloadMode().equals("full")) {
			stopShipRequestsDTO = dashboardService.getStopShipments(byRequestorId, locale);
		} else {
			String mode = pagingRequest.getDownloadMode();
			PageResultDTO pageResultDTO = dashboardService.getStopShipments(byRequestorId, locale,
					pagingRequest.getStart(), pagingRequest.getLength(),
					pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), true,
					createApiFilters(pagingRequest.getFilters(), null),
					createApiSearch(pagingRequest.getSearch().getValue()));
			stopShipRequestsDTO = (List<StopShipRequestsDTO>) pageResultDTO.getData();
		}
		return createPage(stopShipRequestsDTO, pagingRequest);
	}

	private Page<?> createPage(List<?> list, PagingRequest pagingRequest) {
		Page<?> paging = createPage(list, null, pagingRequest, null);
		paging.setTotalPages(1);
		paging.setRecordsTotal(list.size());
		return paging;
	}

	private Page<?> createPage(List<?> list, PageResultDTO pageResultDTO, PagingRequest pagingRequest,
			Object filterDTO) {
		Page<?> paging = new Page<>(list);

		int totalPages = pageResultDTO == null ? 0 : pageResultDTO.getTotalPages();

		long recordsTotal = pageResultDTO == null ? 0 : pageResultDTO.getTotalElements();

		long recordsFiltered = pageResultDTO == null ? 0 : pageResultDTO.getTotalFilteredElements();

		paging.setDraw(pagingRequest.getDraw());
		paging.setSearch(pagingRequest.getSearch());

		paging.setFilters(new ArrayList<FilterCriterion>());
		paging.setTableFilters(createTableFilterMap(filterDTO));

		paging.setTotalPages(totalPages);
		paging.setRecordsTotal(recordsTotal);
		paging.setRecordsFiltered(recordsFiltered);

		return paging;
	}

	private Page<?> createPage(String page, Locale locale, PagingRequest pagingRequest, String requestorId) {
		Page<?> paging = null;
		switch (page) {
			case Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING :
			case Constants.DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING_FR :
				paging = createProductShippedPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_RFA_POC_URL_MAPPING :
			case Constants.DASHBOARD_RFA_URL_MAPPING :
				paging = createRequestForAssistancePage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING :
			case Constants.DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR :
				paging = createCurrentAllocationsPage(locale, pagingRequest);
				break;
			case Constants.DASHBOARD_TOTAL_SHIPPED_URL_MAPPING :
				paging = createTotalShippedPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING :
				paging = createFutureExpectedShipmentsPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING :
			case Constants.DASHBOARD_STOP_SHIPMENTS_URL_MAPPING_FR :
				paging = createStopShipmentsPage(locale, pagingRequest, retrieveRequestorId(requestorId));
				break;
			case Constants.DASHBOARD_RESPONSE_HUB_URL_MAPPING :
			case Constants.DASHBOARD_RESPONSE_HUB_URL_MAPPING_FR :
				paging = createResponseHubAttachmentPage(locale, pagingRequest);
				break;
			default :
				DashboardController.logger.debug("==no page to get/post for [" + page + "]==");
		}
		return paging;
	}

	private Page<?> createProductShippedPage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		String mode = pagingRequest.getDownloadMode();
		PageResultDTO pageResultDTO = dashboardService.getProductsShipped(byRequestorId, locale,
				pagingRequest.getStart(), pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(),
				StringUtils.equals("full", mode), filters, createApiSearch(search.getValue()));
		List prodShippedDTOs = pageResultDTO.getData();
		ProductShipmentFieldsDTO productShipmentFieldsDTO = dashboardService.getProductsShippedFields(byRequestorId,
				locale, filters);

		return createPage(prodShippedDTOs, pageResultDTO, pagingRequest, productShipmentFieldsDTO);
	}

	private Page<?> createRequestForAssistancePage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		PageResultDTO pageResultDTO = dashboardService.getMasterList(byRequestorId, locale, pagingRequest.getStart(),
				pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), filters,
				createApiSearch(search.getValue()));
		List masterListDTOs = pageResultDTO.getData();
		Page<?> paging = createPage(masterListDTOs, pageResultDTO, pagingRequest, new MasterListFilters());
		paging.setTableFilters(new HashMap<String, Object>());
		return paging;
	}

	private Page<?> createCurrentAllocationsPage(Locale locale, PagingRequest pagingRequest) {
		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		PageResultDTO pageResultDTO = dashboardService.getCurrentAllocations("", locale, pagingRequest.getStart(),
				pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), filters,
				createApiSearch(search.getValue()));
		List currentAllocationDTOs = pageResultDTO.getData();
		CurrentAllocationsFieldsDTO currentAllocationsFieldsDTO = dashboardService.getCurrentAllocationsFields("",
				locale, filters);

		return createPage(currentAllocationDTOs, pageResultDTO, pagingRequest, currentAllocationsFieldsDTO);
	}

	private Page<?> createTotalShippedPage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		PageResultDTO pageResultDTO = dashboardService.getTotalShipped(byRequestorId, locale, pagingRequest.getStart(),
				pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), filters);
		List pageResultDTOs = pageResultDTO.getData();
		return createPage(pageResultDTOs, pageResultDTO, pagingRequest, null);
	}

	private Page<?> createFutureExpectedShipmentsPage(Locale locale, PagingRequest pagingRequest,
			String byRequestorId) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		PageResultDTO pageResultDTO = dashboardService.getFutureExpectedShipments(byRequestorId, locale,
				pagingRequest.getStart(), pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), filters,
				createApiSearch(search.getValue()));
		List futureExpectedShipments = pageResultDTO.getData();
		FutureExpectedShippmentFieldsDTO futureExpectedShippmentFieldsDTO = dashboardService
				.getFutureExpectedShippmentFields(byRequestorId, locale, filters);

		return createPage(futureExpectedShipments, pageResultDTO, pagingRequest, futureExpectedShippmentFieldsDTO);
	}

	private Page<?> createStopShipmentsPage(Locale locale, PagingRequest pagingRequest, String byRequestorId) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		String mode = pagingRequest.getDownloadMode();
		PageResultDTO pageResultDTO = dashboardService.getStopShipments(byRequestorId, locale, pagingRequest.getStart(),
				pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(),
				StringUtils.equals("full", mode), filters, createApiSearch(search.getValue()));
		List stopShipments = pageResultDTO.getData();
		StopShipmentsFieldsDTO stopShipmentsFieldsDTO = dashboardService.getStopShipmentsFields(byRequestorId, locale,
				filters);

		return createPage(stopShipments, pageResultDTO, pagingRequest, stopShipmentsFieldsDTO);
	}

	private Map<String, Object> createTableFilterMap(Object dto) {
		Map<String, Object> tableFilterMap = new HashMap<String, Object>();
		if (dto == null) {
			return tableFilterMap;
		}
		try {
			DashboardController.logger.debug("==creating table filters==");
			for (PropertyDescriptor propertyDescriptor : Introspector.getBeanInfo(dto.getClass())
					.getPropertyDescriptors()) {
				String displayName = propertyDescriptor.getDisplayName();
				if (!"class".equals(displayName)) {
					String name = TABLE_FILTER.get(displayName);
					Object value = propertyDescriptor.getReadMethod().invoke(dto);
					DashboardController.logger.debug(name + "[" + value + "]");
					tableFilterMap.put(name, value);
				}
			}
			DashboardController.logger.debug("==========================");
		} catch (Exception e) {
			DashboardController.logger.debug("==fail to create table filter==");
		}
		return tableFilterMap;
	}

	private PagingRequest initPageRequest(int start, int length, int draw, String sortBy, String searchValue,
			String filters) {
		PagingRequest pagingRequest = new PagingRequest();

		pagingRequest.setStart(start);
		pagingRequest.setLength(length);
		pagingRequest.setDraw(draw);

		String[] sortArray = sortBy.split(",");
		Order order = new Order();
		order.setColumn(sortArray[0]);
		order.setDir(Direction.desc);
		if ("asc".equals(sortArray[1])) {
			order.setDir(Direction.asc);
		}
		List orders = new ArrayList<Order>();
		orders.add(order);
		pagingRequest.setOrder(orders);
		pagingRequest.setFilters(filters);
		pagingRequest.setColumns(createPagingRequestColumns(filters));

		Search search = new Search();
		search.setValue(searchValue);
		search.setRegexp("false");

		pagingRequest.setSearch(search);

		return pagingRequest;
	}

	private FilterCriterion createApiSearch(String keyword) {
		if (StringUtils.isBlank(keyword)) {
			return null;
		}
		return new FilterCriterion("searchBy", "=", keyword);

	}

	private Matcher createFilterMatcher(String filters) {
		Pattern pattern = Pattern.compile("(?!^=)([^=,]+)=([^\0]+?)(?=,[^,]+=|$)", Pattern.UNICODE_CHARACTER_CLASS);
		return pattern.matcher(filters + " ");
	}

	private List<FilterCriterion> createApiFilters(String filters, Model model) {
		List<FilterCriterion> filterCriteria = new ArrayList<FilterCriterion>();
		Matcher matcher = createFilterMatcher(filters);
		while (matcher.find()) {
			String key = matcher.group(1);
			String value = StringUtils.trim(matcher.group(2));
			DashboardController.logger.debug(key + ":[" + value + "]");
			if (!StringUtils.isBlank(value)) {
				FilterCriterion filterCriterion = new FilterCriterion(key, "=", value);
				filterCriteria.add(filterCriterion);
			}
			if (model != null) {
				model.addAttribute(key, value);
				model.addAttribute("anyFilterSelected", filterCriteria.size() > 0);
			}
		}

		return filterCriteria;
	}

	private List<Column> createPagingRequestColumns(String filters) {
		List<Column> columns = new ArrayList<Column>();
		Matcher matcher = createFilterMatcher(filters);
		while (matcher.find()) {
			String key = matcher.group(1);
			String value = StringUtils.trim(matcher.group(2));
			DashboardController.logger.debug(key + ":[" + value + "]");
			if (!StringUtils.isBlank(value)) {
				Column column = new Column(key);
				column.setName(key);
				Search search = new Search();
				search.setValue(value);
				column.setSearch(search);
				columns.add(column);
			}
		}

		return columns;
	}

	private List<FilterCriterion> createApiFilters(PagingRequest pagingRequest) {
		List<FilterCriterion> filterCriteria = new ArrayList<FilterCriterion>();
		for (Column column : pagingRequest.getColumns()) {
			String key = column.getName();
			String value = column.getSearch().getValue();
			if (!StringUtils.isBlank(value)) {
				DashboardController.logger.debug(key + ":[" + value + "]");
				FilterCriterion filterCriterion = new FilterCriterion(key, "=", value);
				filterCriteria.add(filterCriterion);
			}
		}
		return filterCriteria;
	}

	private Page<?> createResponseHubAttachmentPage(Locale locale, PagingRequest pagingRequest) {
		List<FilterCriterion> filters = createApiFilters(pagingRequest);
		Search search = pagingRequest.getSearch();
		PageResultDTO pageResultDTO = dashboardService.getResponseHubAttachments(locale, pagingRequest.getStart(),
				pagingRequest.getLength(),
				pagingRequest.getOrder().get(0).getColumn() + "," + pagingRequest.getOrder().get(0).getDir(), filters);
		List requestAttachmentsDTOS = pageResultDTO.getData();
		transformRequestAttachmentDTO(requestAttachmentsDTOS);
		return createPage(requestAttachmentsDTOS, pageResultDTO, pagingRequest, null);
	}

}
