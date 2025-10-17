package ca.gc.hc.sdp.common.constants;

import java.text.SimpleDateFormat;
import java.time.format.DateTimeFormatter;

public class CommonConstants {

	// Special http connection response code
	public static final Integer HTTP_CREATED_WITH_ERROR = 2000;

	public static final String ENGLISH = "en";
	public static final String FRENCH = "fr";

	public static final String DASH = "-";
	public static final String ID_DELIMITER = "~";
	public static final String MODEL_ID_PREFIX = "pm";
	public static final String MANUFACTURER_ID_PREFIX = "man";
	public static final String ATTRIBUTE_ID_PREFIX = "pa";
	public static final String QUALITY_ID_PREFIX = "pq";
	public static final String SIZE_ID_PREFIX = "ps";
	public static final String PRODUCT_CATEGORY_ID_PREFIX = "pc";
	public static final String ASSET_TYPE_ID_PREFIX = "at";

	public static final String STATUS_DRAFT = "1";
	public static final String STATUS_ACTIVE = "2";
	public static final String STATUS_CANCELLED = "3";

	public static final String FIELD_PRODUCT_TYPE = "productType";
	public static final String FIELD_PRODUCT_TYPE_ID = "productTypeId";
	public static final String FIELD_PRODUCT_TYPE_FRC = "productTypeFrc";
	public static final String FIELD_PRODUCT_TYPE_ENG = "productTypeEng";
	public static final String FIELD_BP = "bp";

	public static final String ISO8601 = "yyyy-MM-dd";

	public static final String FIELD_SHIPPED_DATE = "shippedDate";
	public static final String FIELD_PT_OGD = "ptOgd";
	public static final String FIELD_PT_OGD_ID = "ptOgdId";
	public static final String FIELD_PT_OGD_ENG = "ptOgdEng";
	public static final String FIELD_PT_OGD_FRC = "ptOgdFrc";
	public static final String FIELD_SOURCE = "source";
	public static final String FIELD_SOURCE_ENG = "sourceEng";
	public static final String FIELD_SOURCE_FRC = "sourceFrc";
	public static final String FIELD_PRODUCT_CATEGORY = "category";
	public static final String FIELD_PRODUCT_CATEGORY_ENG = "productCategoryEng";
	public static final String FIELD_PRODUCT_CATEGORY_FRC = "productCategoryFrc";
	public static final String FIELD_SIZE = "size";
	public static final String FIELD_SIZE_ENG = "sizeEng";
	public static final String FIELD_SIZE_FRC = "sizeFrc";
	public static final String FIELD_QUALITY = "quality";
	public static final String FIELD_QUALITY_ENG = "qualityEng";
	public static final String FIELD_QUALITY_FRC = "qualityFrc";
	public static final String FIELD_SUPPLIER = "supplier";
	public static final String FIELD_SUPPLIER_ENG = "supplierEng";
	public static final String FIELD_SUPPLIER_FRC = "supplierFrc";
	public static final String FIELD_MANUFACTURER = "manufacturer";
	public static final String FIELD_MANUFACTURER_ENG = "manufacturerEng";
	public static final String FIELD_MANUFACTURER_FRC = "manufacturerFrc";
	public static final String FIELD_STATUS = "status";
	public static final String FIELD_STATUS_ENG = "statusEng";
	public static final String FIELD_STATUS__FRC = "statusFrc";
	public static final String FIELD_HIGH_PRIORITY_ITEM = "highPriorityItem";
	public static final String FIELD_PRODUCT_DESCRIPTION = "productDescription";
	public static final String FIELD_PRODUCT_DESCRIPTION_ENG = "productDescriptionEng";
	public static final String FIELD_PRODUCT_DESCRIPTION_FRC = "productDescriptionFrc";
	public static final String FIELD_MODEL = "model";
	public static final String FIELD_SEARCH_STRING_ENG = "searchStringEng";
	public static final String FIELD_SEARCH_STRING_FRC = "searchStringFrc";
	public static final String FIELD_WEEK_OF_EXPECTED_SHIP_DATE = "shippedDate";
	public static final String FIELD_SHIPMENT_STATUS = "status";
	public static final String FIELD_SHIPMENT_STATUS_ENG = "shipmentStatusEng";
	public static final String FIELD_SHIPMENT_STATUS_FRC = "shipmentStatusFrc";
	public static final String FIELD_REQUEST_STATUS = "status";
	public static final String FIELD_REQUEST_STATUS_ENG = "requestStatusEng";
	public static final String FIELD_REQUEST_STATUS_FRC = "requestStatusFrc";
	public static final String FIELD_PRODUCT_ATTRIBUTE = "productAttribute";
	public static final String FIELD_PRODUCT_ATTRIBUTE_ENG = "productAttributeEng";
	public static final String FIELD_PRODUCT_ATTRIBUTE_FRC = "productAttributeFrc";
	public static final String FIELD_SUBMISSION_DATE = "submissionDate";
	public static final String FIELD_REQUESTOR_ID = "requestorId";

	public static final String SEARCH_BY = "searchBy";

	public static final SimpleDateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd");

	public static final String DEFAULT_DATE_FORMAT = "yyyy-MM-dd";
	public static final String TRIM_DATE_FORMAT = "yy-MM-dd";
	public static final String DATE_TIME_PATTERN_LOG = "yyyy-MM-dd HH:mm:ss.SSSSSSSSS";
	public static final DateTimeFormatter FORMATTER_LOG = DateTimeFormatter.ofPattern(DATE_TIME_PATTERN_LOG);

	public static final String FIELD_PRODUCT_CATEGORY_ID = "productCategoryId";
	public static final String FIELD_PRODUCT_SIZE_ID = "productSizeId";
	public static final String FIELD_PRODUCT_QUALITY_ID = "productQualityId";
	public static final String FIELD_PRODUCT_ATTRIBUTE_ID = "productAttributeId";
	public static final String FIELD_MANUFACTURER_ID = "manufacturerId";
	public static final String FIELD_PRODUCT_MODEL_ID = "productModelId";

	public static final String SORT_BY = "sortBy";
	public static final String FIELD_ATTRIBUTE = "attribute";

	public static final String FIELD_ASSET_TYPE_ID = "assetTypeId";

	public static final String FIELD_FILE_NAME = "fileName";
	public static final String FIELD_FILE_TYPE = "mimeType";
	public static final String FIELD_OWNER = "owner";
	public static final String FIELD_MODIFIED = "lastUpdateDate";
	public static final String FIELD_SUMMARY_FOLDER = "eventId";
}
