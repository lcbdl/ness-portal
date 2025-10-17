package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_PORTAL_MASTER_LIST_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvMasterListV implements Serializable {

	private static final long serialVersionUID = -6963806831864823714L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MASTER_LIST_ID", nullable = false, precision = 0)
	private Long masterListId;

	@ManyToOne
	@JoinColumn(name = "ASSET_TYPE_ID", referencedColumnName = "ASSET_TYPE_ID")
	private CvAssetTypes cvAssetTypes;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_CATEGORY_ID", referencedColumnName = "PRODUCT_CATEGORY_ID")
	private CvProductsCategories cvProductsCategories;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_SIZE_ID", referencedColumnName = "PRODUCT_SIZE_ID")
	private CvProductSizes cvProductSizes;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_QUALITY_ID", referencedColumnName = "PRODUCT_QUALITY_ID")
	private CvProductQualtities cvProductQualtities;

	@ManyToOne
	@JoinColumn(name = "SUPPLIER_ID", referencedColumnName = "SUPPLIER_ID")
	private CvSuppliers cvSuppliers;

	@ManyToOne
	@JoinColumn(name = "MANUFACTURER_ID", referencedColumnName = "MANUFACTURER_ID")
	private CvManufacturers cvManufacturers;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_MODEL_ID", referencedColumnName = "PRODUCT_MODEL_ID")
	private CvProductModels cvProductModels;

	@ManyToMany
	@JoinTable(name = "CV_MASTER_LIST_ATTRIBUTES_V", joinColumns = @JoinColumn(name = "MASTER_LIST_ID"), inverseJoinColumns = @JoinColumn(name = "PRODUCT_ATTRIBUTE_ID"))
	private Set<CvProductAttributes> cvProductAttributes;

	@Basic
	@Column(name = "MASTER_PRODUCT_NAME", nullable = true, length = 1000)
	private String masterProductName;

}
