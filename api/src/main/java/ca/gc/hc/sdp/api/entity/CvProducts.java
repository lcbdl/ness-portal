package ca.gc.hc.sdp.api.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
// table invisible?
@Table(name = "CV_PRODUCTS")
public class CvProducts implements Serializable {

	private static final long serialVersionUID = -5116390165272956085L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_PRODUCTS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_PRODUCTS_S", sequenceName = "CV_PRODUCTS_S")
	@Column(name = "PRODUCT_ID", nullable = false, precision = 0)
	private long productId;
	@Basic
	@Column(name = "PRODUCT_NAME_ENG", nullable = false, length = 500)
	private String productNameEng;
	@Basic
	@Column(name = "PRODUCT_NAME_FRC", nullable = true, length = 500)
	private String productNameFrc;
	@Basic
	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 2000)
	private String descriptionEng;
	@Basic
	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 2000)
	private String descriptionFrc;
	@Basic
	@Column(name = "CATALOG_NUMBER", nullable = true, length = 100)
	private String catalogNumber;
	@Basic
	@Column(name = "SAP_NUMBER", nullable = true, length = 20)
	private String sapNumber;
	@Basic
	@Column(name = "MODEL", nullable = true, length = 100)
	private String model;
	@Basic
	@Column(name = "SKU", nullable = true, length = 250)
	private String sku;
	@Basic
	@Column(name = "SHIPMENT_STATUS", nullable = true, precision = 0)
	private Long shipmentStatus;
	@Basic
	@Column(name = "REPORTING_UNIT_MULTIPLIER", nullable = true, precision = 0)
	private Long reportingUnitMultiplier;
	@Basic
	@Column(name = "VACCINE_PACKAGE_QUANTITY", nullable = true, precision = 0)
	private Long vaccinePackageQuantity;
	@Basic
	@Column(name = "MANUFACTURER_ITEM_NUMBER", nullable = true, length = 100)
	private String manufacturerItemNumber;
	@ManyToOne
	@JoinColumn(name = "PRODUCT_CATEGORY_ID", referencedColumnName = "PRODUCT_CATEGORY_ID")
	private CvProductsCategories cvProductsCategories;
	@ManyToOne
	@JoinColumn(name = "PRODUCT_SIZE_ID", referencedColumnName = "PRODUCT_SIZE_ID")
	private CvProductSizes cvProductSizes;
	@ManyToOne
	@JoinColumn(name = "PRODUCT_QUALITY_ID", referencedColumnName = "PRODUCT_QUALITY_ID")
	private CvProductQualtities cvProductQualtities;

}
