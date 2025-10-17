package ca.gc.hc.sdp.constants;

import java.util.Map;

public class Constants {

	// javascript
	public static final String JS_COMMON = "/js/common.js";
	public static final String JS_SSCART = "/js/sscart.js";
	public static final String JS_SSDATATABLE = "/js/ssdatatable.js";
	public static final String JS_SSGROUPING = "/js/ssgrouping.js";

	// CSS
	public static final String CSS_INCLUDES_FILE = "/css/custom.css";

	// Session attribute names
	public static final String SESSION_LOCALE = "sessionLocale";
	public static final String SESSION_SS_PRODUCT_SEARCH_RESULT = "stopShipmentProductSearchResult";
	public static final String SESSION_SS_CART = "stopShipmentCart";
	public static final String SESSION_DISCLAIMER_AGREED = "disclaimerAgreed";

	// Session attributes for Secure Gateway
	public static final String USER_ID = "sgAccountId";
	public static final String FIRST_NAME = "firstName";
	public static final String LAST_NAME = "lastName";
	public static final String EMAIL = "email";

	// Current page names
	public static final String CURRENT_PAGE = "currentPage";

	public static final String ROOT_URL_MAPPING = "/";
	public static final String REDIRECT = "redirect:";

	public static final String LOGOUT_URL = "/logout";
	// Request view pages
	public static final String DASHBOARD_FUTURE_EXPECTED = "dashboard/futureExpected";
	public static final String DASHBOARD_PRODUCTS_SHIPPED = "dashboard/productsShipped";
	public static final String DASHBOARD_TOTAL_SHIPPED = "dashboard/totalShipped";
	public static final String DASHBOARD_CURRENT_ALLOCATIONS = "dashboard/currentAllocations";
	public static final String DASHBOARD_STOP_SHIPMENTS = "dashboard/stopShipments";
	public static final String DASHBOARD_REQUEST_FOR_ASSISTANCE = "dashboard/requestForAssistance";
	public static final String DASHBOARD_RESPONSE_HUB = "dashboard/responseHub";
	public static final String DASHBOARD_FILE_UPLOAD_MANAGEMENT = "dashboard/fileUploadManagement";

	public static final String URL_ENG = "en";
	public static final String URL_FRA = "fr";

	public static final String VIEW_RFA_AUTHORIZATION = UrlMapping.rfaAuthorizationPage.toString();
	public static final String VIEW_RFA_CONTACT_INFORMATION = UrlMapping.rfaContactInformationPage.toString();
	public static final String VIEW_RFA_REQUEST_FORM = UrlMapping.rfaRequestFormPage.toString();
	public static final String VIEW_RFA_REVIEW = UrlMapping.rfaReviewPage.toString();

	public static final String RFA_FORM_VERSION = "1.0.0";
	public static final String RFA_MODEL = "rfaSubmission";

	public static final String SERVICE_SANITIZATION = "sanitizationService";

	public static final String HOME_VIEW = "dashboard/totalShipped";
	public static final String USER_PROFILE_VIEW = "userProfile";
	public static final String FAQ_VIEW = "faq";
	public static final String CONTACTUS_VIEW = "contactus";
	public static final String SS_CART_VIEW = "stopShipment/draftRequests";
	public static final String SS_HISTORY_VIEW = "stopShipment/requestsHistory";
	public static final String ERROR_VIEW = "error";
	public static final String ERROR_404_VIEW = "error404";
	public static final String ERROR_409_VIEW = "error409";
	public static final String ERROR_500_VIEW = "error500";

	public static final String ACCESS_ROLE_REQUIRED_VIEW = "accessRoleRequired";

	// Request mappings
	public static final String DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING = ROOT_URL_MAPPING + "product-shipped";
	public static final String DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING_FR = ROOT_URL_MAPPING + "produit-expedie";
	public static final String DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING = ROOT_URL_MAPPING + "current-allocations";
	public static final String DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR = ROOT_URL_MAPPING + "plan-dattribution";
	public static final String DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING = ROOT_URL_MAPPING
			+ "future-expected-shipments";
	public static final String DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING_FR = ROOT_URL_MAPPING
			+ "approvisionnement-du-gc";
	public static final String DASHBOARD_STOP_SHIPMENTS_URL_MAPPING = ROOT_URL_MAPPING + "stop-shipments";
	public static final String DASHBOARD_STOP_SHIPMENTS_URL_MAPPING_FR = ROOT_URL_MAPPING + "arrets-denvois-actifs";
	public static final String DASHBOARD_RESPONSE_HUB_URL_MAPPING = ROOT_URL_MAPPING + "responseHub";
	public static final String DASHBOARD_RESPONSE_HUB_URL_MAPPING_FR = ROOT_URL_MAPPING + "hub-de-reponse";

	public static final String DASHBOARD_TOTAL_SHIPPED_URL_MAPPING = ROOT_URL_MAPPING + "total-shipped";
	public static final String DASHBOARD_REQUEST_FOR_ASSISTANCE_URL_MAPPING = ROOT_URL_MAPPING
			+ "request-for-assistance";
	public static final String DASHBOARD_FILE_UPLOAD_MANAGEMENT_URL_MAPPING = ROOT_URL_MAPPING + "fileUploadManagement";
	public static final String DASHBOARD_RFA_POC_URL_MAPPING = ROOT_URL_MAPPING + "requestForAssistance";
	public static final String DASHBOARD_RFA_URL_MAPPING = ROOT_URL_MAPPING + "requestForm";
	public static final String HOME_URL_MAPPING = ROOT_URL_MAPPING + HOME_VIEW;
	public static final String USER_PROFILE_URL_MAPPING = ROOT_URL_MAPPING + USER_PROFILE_VIEW;
	public static final String FAQ_URL_MAPPING = ROOT_URL_MAPPING + FAQ_VIEW;
	public static final String CONTACTUS_URL_MAPPING = ROOT_URL_MAPPING + CONTACTUS_VIEW;
	public static final String ERROR_URL_MAPPING = ROOT_URL_MAPPING + ERROR_VIEW;
	public static final String UP_1_LEVEL_URL_MAPPING = "../";
	public static final String SS_CART_URL_MAPPING = ROOT_URL_MAPPING + "unsubmitted-stop-shipment";
	public static final String SS_HISTORY_URL_MAPPING = ROOT_URL_MAPPING + "stop-shipment-history";

	// Model attribute names
	public static final String JS_INCLUDES = "jsIncludes";
	public static final String JS_MODULES = "jsModules";
	public static final String CSS_INCLUDES = "cssIncludes";
	public static final String PAGE_TITLE = "pageTitle";
	public static final String CONTENT_TITLE = "contentTitle";

	// Cookies
	public static final String LANGUAGE_COOKIE = "lang";
	public static final String ENGLISH = "eng";
	public static final String FRENCH = "fra";

	// Switch Language
	public static final String FRENCH_TWO_CHARS = "fr";

	// model/flash attribute names
	public static final String IS_SS_REQUEST_SUBMITTED = "isSSReqSubmitted";

	// LocaleInterceptor Query Param
	public static final String LOCALE_INTERCEPTOR_PARAM = "lang";

	// TODO update the values based on the database values
	public static final String SYSTEM_MESSAGE_IMPORTANT_NOTICE = "1";
	public static final String SYSTEM_MESSAGE_OUTAGE_INFO = "2";

	// this constant is also used on html page
	public static final String PRODUCT_GROUP_ALL_VALUE = "all";

	// profile names
	public static final String PROFILE_NO_GATEWAY = "noGateway";
	public static final String PROFILE_DEV = "dev";

	// User roles
	public static final String ADMIN_ROLE = "NESS ADMIN";

	public static final String[] REQUESTOR_IDS = {"3", "4", "5", "6", "7", "8", "9", "10", "11", "12", "13", "14", "15",
			"30"};
	public static final String DEFAULT_FLAG = "img/flag_default.svg";
	public static final String[] FILTER_URLS = {".css", ".js", ".svg", ".ico", ".json", ".map"};
	public static final String[] IP_HEADER_CANDIDATES = {"X-Forwarded-For", "Proxy-Client-IP", "WL-Proxy-Client-IP",
			"HTTP_X_FORWARDED_FOR", "HTTP_X_FORWARDED", "HTTP_X_CLUSTER_CLIENT_IP", "HTTP_CLIENT_IP",
			"HTTP_FORWARDED_FOR", "HTTP_FORWARDED", "HTTP_VIA", "REMOTE_ADDR"};

	public static final String UNKNOWN = "unknown";
	public static final String COMMA = ",";
	public static final String REFERER = "Referer";
	public static final String USER_AGENT = "User-Agent";

	public static final String[] ASSISTANCE_TYPE_CODES = {"GENERAL", "MANUFACTURER", "MODEL_NUMBER"};

	public static final String ACTIVE_EVENT_STATUS_IDS = "1";
	public static final String ARCHIVED_EVENT_STATUS_IDS = "2";

	public static final String CALENDAR_EVENT_DATE_TIME_FORMAT = "MM/dd/yyyy H:mm";

	public static final Map<String, String> UNILINGUAL_URL_MAPPINGS = Map.of(DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING,
			DASHBOARD_CURRENT_ALLOCATIONS_URL_MAPPING_FR, DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING,
			DASHBOARD_FUTURE_EXPECTED_SHIPMENTS_URL_MAPPING_FR, DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING,
			DASHBOARD_PRODUCTS_SHIPPED_URL_MAPPING_FR, DASHBOARD_STOP_SHIPMENTS_URL_MAPPING,
			DASHBOARD_STOP_SHIPMENTS_URL_MAPPING_FR, DASHBOARD_RESPONSE_HUB_URL_MAPPING,
			DASHBOARD_RESPONSE_HUB_URL_MAPPING_FR);

}
