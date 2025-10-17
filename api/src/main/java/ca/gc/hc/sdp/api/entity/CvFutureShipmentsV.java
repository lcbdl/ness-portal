package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Formula;
import org.hibernate.annotations.Immutable;

@Data
@Entity
@Table(name = "CV_FUTURE_SHIPMENTS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvFutureShipmentsV implements Serializable {

	private static final long serialVersionUID = -6590348156678281070L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROWNUM_ID", nullable = false, precision = 0)
	private Long id;

	@Basic
	@Column(name = "REQUESTOR_ID", nullable = true, precision = 0)
	private Long requestorId;

	@Basic
	@Column(name = "REQUESTOR_NAME_ENG", nullable = true, length = 250)
	private String requestorEng;
	@Basic
	@Column(name = "REQUESTOR_NAME_FRC", nullable = true, length = 250)
	private String requestorFrc;

	@Basic
	@Column(name = "ROW_UID", nullable = true, precision = 0)
	private String rowUid;

	@Basic
	@Column(name = "PRODUCT_TYPE_ENG", nullable = true, length = 4000)
	private String productTypeEng;
	@Basic
	@Column(name = "PRODUCT_TYPE_FRC", nullable = true, length = 4000)
	private String productTypeFrc;

	@Basic
	@Column(name = "PRODUCT_CATEGORY_ENG", nullable = true, length = 200)
	private String productCategoryEng;
	@Basic
	@Column(name = "PRODUCT_CATEGORY_FRC", nullable = true, length = 200)
	private String productCategoryFrc;

	@Basic
	@Column(name = "SIZE_ENG", nullable = true, length = 500)
	private String sizeEng;
	@Basic
	@Column(name = "SIZE_FRC", nullable = true, length = 500)
	private String sizeFrc;

	@Basic
	@Column(name = "QUALITY_ENG", nullable = true, length = 500)
	private String qualityEng;
	@Basic
	@Column(name = "QUALITY_FRC", nullable = true, length = 500)
	private String qualityFrc;

	@Basic
	@Column(name = "SUPPLIER_ENG", nullable = true, length = 1000)
	private String supplierEng;
	@Basic
	@Column(name = "SUPPLIER_FRC", nullable = true, length = 1000)
	private String supplierFrc;

	@Basic
	@Column(name = "SHIPMENT_STATUS_ENG", nullable = true, length = 30)
	private String shipmentStatusEng;

	@Basic
	@Column(name = "SHIPMENT_STATUS_FRC", nullable = true, length = 30)
	private String shipmentStatusFrc;

	@Basic
	@Column(name = "MODEL", nullable = true, length = 1000)
	private String model;

	@Column(name = "WEEK_OF_EXPECTED_SHIP_DATE")
	private Date shippedDate;

	@Basic
	@Column(name = "EXPECTED_UNITS", nullable = true, precision = 0)
	private Long expectedUnits;

	@Basic
	@Column(name = "EXPECTED_PALLETS", nullable = true, precision = 0)
	private Long expectedPallets;

	@Formula(value = "PRODUCT_CATEGORY_ENG || SIZE_ENG || QUALITY_ENG || SUPPLIER_ENG || SHIPMENT_STATUS_ENG || MODEL || WEEK_OF_EXPECTED_SHIP_DATE || EXPECTED_UNITS || EXPECTED_PALLETS || REQUESTOR_NAME_ENG || PRODUCT_TYPE_ENG || ROW_UID")
	private String searchStringEng;

	@Formula(value = "PRODUCT_CATEGORY_FRC || SIZE_FRC || QUALITY_FRC || SUPPLIER_FRC || SHIPMENT_STATUS_FRC || MODEL || WEEK_OF_EXPECTED_SHIP_DATE || EXPECTED_UNITS || EXPECTED_PALLETS || REQUESTOR_NAME_FRC || PRODUCT_TYPE_FRC || ROW_UID")
	private String searchStringFrc;

}
