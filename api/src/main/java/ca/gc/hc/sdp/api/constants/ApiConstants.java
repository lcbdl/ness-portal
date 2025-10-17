package ca.gc.hc.sdp.api.constants;

public class ApiConstants {

	public static final String STANDARD_QUERY_CACHE_REGION = "org.hibernate.cacheable";
	public static final String FIND_DISTINCT_FIELDS_ENG_BY_REQUESTOR_ID_QUERY = "select distinct PRODUCT_TYPE_ENG as productType, null as productCategory, null as supplier, null as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, PRODUCT_CATEGORY_ENG as productCategory, null as supplier, null as size_, \n"
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, SUPPLIER_ENG as supplier, null as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, null as supplier, SIZE_ENG as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, null as supplier, null as size_, "
			+ "QUALITY_ENG as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1";
	public static final String FIND_DISTINCT_FIELDS_FRC_BY_REQUESTOR_ID_QUERY = "select distinct PRODUCT_TYPE_FRC as productType, null as productCategory, null as supplier, null as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, PRODUCT_CATEGORY_FRC as productCategory, null as supplier, null as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, SUPPLIER_FRC as supplier, null as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, null as supplier, SIZE_FRC as size_, "
			+ "null as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1 " + "Union "
			+ "select distinct null as productType, null as productCategory, null as supplier, null as size_, "
			+ "QUALITY_FRC as quality from CV_PRODUCT_SHIPMENTS_V where CV_PRODUCT_SHIPMENTS_V.pt_ogd_id = ?1";

}
