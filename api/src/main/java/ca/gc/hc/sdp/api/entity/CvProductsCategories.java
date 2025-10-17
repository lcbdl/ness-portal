package ca.gc.hc.sdp.api.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;

@Data
@Entity
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "CV_PRODUCT_CATEGORIES")
public class CvProductsCategories implements Serializable {

	private static final long serialVersionUID = -2741736958697463461L;
	@Id
	// cv_product_categories_s
	// @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =
	// "CV_PRODUCT_CATEGORIES")
	// @SequenceGenerator(allocationSize = 1, name = "CV_PRODUCT_CATEGORIES",
	// sequenceName = "CV_PRODUCT_CATEGORIES")
	@Column(name = "PRODUCT_CATEGORY_ID", nullable = false, precision = 0)
	private long productCategoryId;
	@Basic
	@Column(name = "PRODUCT_CATEGORY_ENG", nullable = false, length = 200)
	private String productCategoryNameEng;
	@Basic
	@Column(name = "PRODUCT_CATEGORY_FRC", nullable = true, length = 200)
	private String productCategoryNameFrc;
	@ManyToOne
	@JoinColumn(name = "ASSET_TYPE_ID", referencedColumnName = "ASSET_TYPE_ID")
	private CvAssetTypes cvAssetTypes;
	@Basic
	@Column(name = "SIZE_REQUIRED_FLAG", nullable = true, length = 1)
	private String sizeRequiredFlag;
	@Basic
	@Column(name = "QUALITY_REQUIRED_FLAG", nullable = true, length = 1)
	private String qualityRequiredFlag;
	// @ManyToOne
	// @JoinColumn(name = "UNIT_ID", referencedColumnName = "UNIT_ID")
	// private CvUnits cvUnits;
	@Basic
	@Column(name = "USE_SIZE_FLAG", nullable = true, length = 1)
	private String useSizeFlag;
}
