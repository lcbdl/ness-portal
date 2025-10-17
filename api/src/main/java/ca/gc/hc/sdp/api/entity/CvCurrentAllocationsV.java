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
@Table(name = "CV_CURRENT_ALLOCATIONS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvCurrentAllocationsV implements Serializable {

	private static final long serialVersionUID = 5806185214139729590L;
	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROWNUM_ID", nullable = false, precision = 0)
	private Long id;

	@Basic
	@Column(name = "MASTER_LIST_ID", nullable = true, precision = 0)
	private Long masterListId;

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
	@Column(name = "HIGH_PRIORITY_ITEM", nullable = true, length = 1)
	private String highPriorityItem;

	@Basic
	@Column(name = "PRODUCT_DESCRIPTION", nullable = true, length = 1000)
	private String productDescriptionEng;

	@Basic
	@Column(name = "PRODUCT_DESCRIPTION_FRC", nullable = true, length = 1000)
	private String productDescriptionFrc;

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
	@Column(name = "PRODUCT_MODEL_ID", nullable = true, precision = 0)
	private Long modelId;
	@Basic
	@Column(name = "MODEL", nullable = true, length = 500)
	private String model;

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
	@Column(name = "EXPECTED_PRODUCT_QUALITY_ID", nullable = true, precision = 0)
	private Long qualityId;
	@Basic
	@Column(name = "EXPECTED_PRODUCT_QUALITY_ENG", nullable = true, length = 100)
	private String qualityEng;
	@Basic
	@Column(name = "EXPECTED_PRODUCT_QUALITY_FRC", nullable = true, length = 100)
	private String qualityFrc;

	@Basic
	@Column(name = "ATTRIBUTES_ENG", nullable = true, length = 4000)
	private String attributesEng;
	@Basic
	@Column(name = "ATTRIBUTES_FRC", nullable = true, length = 4000)
	private String attributesFrc;

	@Basic
	@Column(name = "MANUFACTURER_SPEC_FLAG", nullable = true, length = 1)
	private String manufacturerSpecFlag;

	@Basic
	@Column(name = "MANUFACTURER_SPEC_LINK", nullable = true, length = 4000)
	private String manufacturerSpecLink;

	@Basic
	@Column(name = "PHAC_PRODUCT_SHEET_FLAG", nullable = true, length = 1)
	private String phacProductSheetFlag;

	@Basic
	@Column(name = "IN_PHAC_POSSESSION_FLAG", nullable = true, length = 1)
	private String inPhacPossession;

	@Basic
	@Column(name = "VACCINE_SUPPLY_FLAG", nullable = true, length = 1)
	private String vaccineSupplies;

	@Basic
	@Column(name = "UPLOADED_BY", nullable = true, length = 100)
	private String uploadedBy;

	@Column(name = "UPLOADED_DATE")
	private Date uploadedDate;

	@Basic
	@Column(name = "STATUS", nullable = true, length = 30)
	private String statusEng;

	@Basic
	@Column(name = " STATUS_FRC", nullable = true, length = 50)
	private String statusFrc;

	@Column(name = "STATUS_UPDATE_DATE")
	private Date statusUpdateDate;

	@Formula(value = "STATUS || PRODUCT_CATEGORY_ENG || HIGH_PRIORITY_ITEM || PRODUCT_DESCRIPTION || SUPPLIER_ENG || MODEL || SIZE_ENG || EXPECTED_PRODUCT_QUALITY_ENG || ATTRIBUTES_ENG || MANUFACTURER_SPEC_FLAG || MANUFACTURER_SPEC_LINK || PHAC_PRODUCT_SHEET_FLAG || IN_PHAC_POSSESSION_FLAG || VACCINE_SUPPLY_FLAG")
	private String searchStringEng;

	@Formula(value = "STATUS_FRC || PRODUCT_CATEGORY_FRC || HIGH_PRIORITY_ITEM || PRODUCT_DESCRIPTION_FRC || SUPPLIER_FRC || MODEL || SIZE_FRC || EXPECTED_PRODUCT_QUALITY_FRC || ATTRIBUTES_FRC || MANUFACTURER_SPEC_FLAG || MANUFACTURER_SPEC_LINK || PHAC_PRODUCT_SHEET_FLAG || IN_PHAC_POSSESSION_FLAG || VACCINE_SUPPLY_FLAG")
	private String searchStringFrc;

}
