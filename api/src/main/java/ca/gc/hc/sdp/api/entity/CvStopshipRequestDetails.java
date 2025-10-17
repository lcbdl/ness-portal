package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.JoinTable;
import javax.persistence.ManyToMany;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;
import lombok.ToString;

@Data
@Entity
@Table(name = "CV_STOPSHIP_REQUEST_DETAILS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvStopshipRequestDetails implements Serializable {

	private static final long serialVersionUID = 6134858474567122016L;

	@Id
	// CV_STOPSHIP_REQUEST_DETAILS_S invisble sequence
	// @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =
	// "CV_STOPSHIP_REQUEST_DETAILS_S")
	// @SequenceGenerator(allocationSize = 1, name =
	// "CV_STOPSHIP_REQUEST_DETAILS_S", sequenceName =
	// "CV_STOPSHIP_REQUEST_DETAILS_S")
	@Column(name = "REQUEST_DETAIL_ID", nullable = false, precision = 0)
	private long requestDetailId;

	@ToString.Exclude
	@ManyToOne
	@JoinColumn(name = "REQUEST_HEADER_ID", referencedColumnName = "REQUEST_HEADER_ID")
	private CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders;

	@ManyToOne
	@JoinColumn(name = "REQUEST_STATUS_ID", referencedColumnName = "REQUEST_STATUS_ID")
	private CvStopshipRequestStatuses cvStopshipRequestStatuses;

	@Column(name = "REQUEST_NUMBER", nullable = true, length = 100)
	private String requestNumber;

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
	@JoinColumn(name = "MANUFACTURER_ID", referencedColumnName = "MANUFACTURER_ID")
	private CvManufacturers cvManufacturers;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_MODEL_ID", referencedColumnName = "PRODUCT_MODEL_ID")
	private CvProductModels cvProductModels;

	@ManyToOne
	@JoinColumn(name = "PRODUCT_ATTRIBUTE_ID", referencedColumnName = "PRODUCT_ATTRIBUTE_ID")
	private CvProductAttributes cvProductAttributes;

	@ManyToMany(cascade = {CascadeType.ALL}, fetch = FetchType.EAGER)
	@JoinTable(name = "CV_STOPSHIP_STATUS_LOG", joinColumns = @JoinColumn(name = "REQUEST_DETAIL_ID"), inverseJoinColumns = @JoinColumn(name = "REQUEST_STATUS_ID"))
	private Set<CvStopshipRequestStatuses> statuses = new HashSet<>();

}
