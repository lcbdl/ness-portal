package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.Immutable;

@Data
@Entity
@Table(name = "CV_PRODUCT_SHIPMENTS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvProductShipmentsV implements Serializable {

	private static final long serialVersionUID = 2766318281712572041L;
	@Id
	// it is a view
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROWNUM_ID", nullable = false, precision = 0)
	private Long id;

	@Basic
	@Column(name = "pt_ogd_id", nullable = true, precision = 0)
	private Long ptOgdId;

	@Basic
	@Column(name = "PT_OGD_ENG", nullable = true, length = 250)
	private String ptOgdEng;
	@Basic
	@Column(name = "PT_OGD_FRC", nullable = true, length = 250)
	private String ptOgdFrc;

	@Basic
	@Column(name = "SOURCE_ID", nullable = true, precision = 0)
	private Long sourceId;

	@Basic
	@Column(name = "SOURCE_ENG", nullable = true, length = 50)
	private String sourceEng;
	@Basic
	@Column(name = "SOURCE_FRC", nullable = true, length = 50)
	private String sourceFrc;

	@Basic
	@Column(name = "PRODUCT_TYPE_ID", nullable = true, precision = 0)
	private Long productTypeId;

	@Basic
	@Column(name = "PRODUCT_TYPE_ENG", nullable = true, length = 250)
	private String productTypeEng;
	@Basic
	@Column(name = "PRODUCT_TYPE_FRC", nullable = true, length = 250)
	private String productTypeFrc;

	@Basic
	@Column(name = "PRODUCT_CATEGORY_ID", nullable = true, precision = 0)
	private Long productCategoryId;

	@Basic
	@Column(name = "PRODUCT_CATEGORY_ENG", nullable = true, length = 200)
	private String productCategoryEng;
	@Basic
	@Column(name = "PRODUCT_CATEGORY_FRC", nullable = true, length = 200)
	private String productCategoryFrc;

	@Basic
	@Column(name = "SIZE_ID", nullable = true, precision = 0)
	private Long sizeId;
	@Basic
	@Column(name = "SIZE_ENG", nullable = true, length = 100)
	private String sizeEng;
	@Basic
	@Column(name = "SIZE_FRC", nullable = true, length = 100)
	private String sizeFrc;

	@Basic
	@Column(name = "QUALITY_ID", nullable = true, precision = 0)
	private Long qualityId;
	@Basic
	@Column(name = "QUALITY_ENG", nullable = true, length = 100)
	private String qualityEng;
	@Basic
	@Column(name = "QUALITY_FRC", nullable = true, length = 100)
	private String qualityFrc;

	@Column(name = "EXPIRY_DATE")
	private Date expiryDate;

	@Basic
	@Column(name = "LOT_NUMBER", nullable = true, length = 250)
	private String lotNumber;

	@Basic
	@Column(name = "SKU", nullable = true, length = 250)
	private String sku;

	@Basic
	@Column(name = "MODEL_ID")
	private String modelId;
	@Basic
	@Column(name = "MODEL", nullable = true, length = 1000)
	private String model;

	@Basic
	@Column(name = "SUPPLIER_ID", nullable = true, precision = 0)
	private Long supplierId;
	@Basic
	@Column(name = "SUPPLIER_ENG", nullable = true, length = 500)
	private String supplierEng;
	@Basic
	@Column(name = "SUPPLIER_FRC", nullable = true, length = 500)
	private String supplierFrc;

	@Basic
	@Column(name = "MANUFACTURER_ID", nullable = true, precision = 0)
	private Long manufacturerId;
	@Basic
	@Column(name = "MANUFACTURER_ENG", nullable = true, length = 500)
	private String manufacturerEng;
	@Basic
	@Column(name = "MANUFACTURER_FRC", nullable = true, length = 500)
	private String manufacturerFrc;

	@Basic
	@Column(name = "CARRIER_NAME", nullable = true)
	private String carrierName;

	@Column(name = "SHIPPED_DATE")
	private Date shippedDate;

	@Basic
	@Column(name = "SHIPPED_UNITS", nullable = true, precision = 0)
	private Long shippedUnits;

	@Basic
	@Column(name = "TRACKING_IDENTIFIER", nullable = true, length = 1000)
	private String trackingIdentifier;

	@Basic
	@Column(name = "UNITS_PER_PACKAGE", nullable = true, precision = 0)
	private Long unitsPerPackage;

	@Formula(value = "SOURCE_ENG || PRODUCT_TYPE_ENG || PRODUCT_CATEGORY_ENG || SIZE_ENG || QUALITY_ENG || SUPPLIER_ENG || SHIPPED_DATE || SHIPPED_UNITS || UNITS_PER_PACKAGE || PT_OGD_ENG || MANUFACTURER_ENG || MODEL || SKU || LOT_NUMBER || EXPIRY_DATE || CARRIER_NAME || TRACKING_IDENTIFIER")
	private String searchStringEng;

	@Formula(value = "SOURCE_FRC || PRODUCT_TYPE_FRC || PRODUCT_CATEGORY_FRC || SIZE_FRC || QUALITY_FRC || SUPPLIER_FRC || SHIPPED_DATE || SHIPPED_UNITS || UNITS_PER_PACKAGE || PT_OGD_FRC || MANUFACTURER_FRC || MODEL || SKU || LOT_NUMBER || EXPIRY_DATE || CARRIER_NAME || TRACKING_IDENTIFIER")
	private String searchStringFrc;
}
