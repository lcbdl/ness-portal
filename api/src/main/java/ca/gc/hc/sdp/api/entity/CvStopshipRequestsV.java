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
@Table(name = "CV_STOPSHIP_REQUESTS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvStopshipRequestsV implements Serializable {

	private static final long serialVersionUID = 4835197294919173714L;

	@Id
	// it is a view
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROWNUM_ID", nullable = false, precision = 0)
	private Long id;

	@Basic
	@Column(name = "REQUESTOR_ID", nullable = true, precision = 0)
	private Long requestorId;

	@Basic
	@Column(name = "REQUESTOR_ENG", nullable = true, length = 250)
	private String requestorEng;
	@Basic
	@Column(name = "REQUESTOR_FRC", nullable = true, length = 250)
	private String requestorFrc;

	@Basic
	@Column(name = "REQUEST_STATUS_ID", nullable = true, precision = 0)
	private Long requestStatusId;

	@Basic
	@Column(name = "REQUEST_STATUS_ENG", nullable = true, length = 250)
	private String requestStatusEng;
	@Basic
	@Column(name = "REQUEST_STATUS_FRC", nullable = true, length = 250)
	private String requestStatusFrc;

	@Basic
	@Column(name = "SUBMISSION_NUMBER", nullable = true, length = 100)
	private String submissionNumber;

	@Basic
	@Column(name = "PRODUCT_TYPE_ID", nullable = true, precision = 0)
	private Long prductTypeId;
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
	@Column(name = "PRODUCT_SIZE_ID", nullable = true, precision = 0)
	private Long sizeId;
	@Basic
	@Column(name = "SIZE_ENG", nullable = true, length = 100)
	private String sizeEng;
	@Basic
	@Column(name = "SIZE_FRC", nullable = true, length = 100)
	private String sizeFrc;

	@Basic
	@Column(name = "PRODUCT_QUALITY_ID", nullable = true, precision = 0)
	private Long qualityId;
	@Basic
	@Column(name = "QUALITY_ENG", nullable = true, length = 100)
	private String qualityEng;
	@Basic
	@Column(name = "QUALITY_FRC", nullable = true, length = 100)
	private String qualityFrc;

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
	@Column(name = "MODEL_ID", nullable = true, precision = 0)
	private Long modelId;
	@Basic
	@Column(name = "MODEL", nullable = true, length = 1000)
	private String model;

	@Basic
	@Column(name = "PRODUCT_ATTRIBUTE_ID", nullable = true, precision = 0)
	private Long productAttributeId;
	@Basic
	@Column(name = "PRODUCT_ATTRIBUTE_ENG", nullable = true, length = 500)
	private String productAttributeEng;
	@Basic
	@Column(name = "PRODUCT_ATTRIBUTE_FRC", nullable = true, length = 500)
	private String productAttributeFrc;

	@Column(name = "SUBMISSION_DATE")
	private Date submissionDate;

	@Basic
	@Column(name = "SUBMITTED_BY", nullable = true, length = 100)
	private String submittedBy;

	@Column(name = "CANCELLATION_DATE")
	private Date cancellationDate;

	@Formula(value = "REQUEST_STATUS_ENG || PRODUCT_TYPE_ENG || PRODUCT_CATEGORY_ENG || SIZE_ENG || QUALITY_ENG || SUPPLIER_ENG || MANUFACTURER_ENG || MODEL || REQUESTOR_ENG || PRODUCT_ATTRIBUTE_ENG || SUBMISSION_DATE || SUBMITTED_BY || CANCELLATION_DATE")
	private String searchStringEng;

	@Formula(value = "REQUEST_STATUS_FRC || PRODUCT_TYPE_FRC || PRODUCT_CATEGORY_FRC || SIZE_FRC || QUALITY_FRC || SUPPLIER_FRC || MANUFACTURER_FRC || MODEL || REQUESTOR_FRC || PRODUCT_ATTRIBUTE_FRC || SUBMISSION_DATE || SUBMITTED_BY || CANCELLATION_DATE")
	private String searchStringFrc;

}
