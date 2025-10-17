package ca.gc.hc.sdp.api.entity;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;

@Data
@Entity
@Table(name = "WMS_DELIVERY_SITES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class WmsDeliverySite {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DELIVERY_SITE_ID", nullable = false)
	private Long deliverySiteId;

	@ManyToOne
	@JoinColumn(name = "DEFAULT_REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	private CvRequestors requestor;

	@Basic
	@Column(name = "DELIVERY_SITE_NAME_ENG", nullable = false, length = 4000)
	private String deliverySiteNameEng;

	@Basic
	@Column(name = "DELIVERY_SITE_NAME_FRC", nullable = false, length = 4000)
	private String deliverySiteNameFrc;

	@Basic
	@Column(name = "ACTIVITY_END_DATE")
	private Date activityEndDate;

	@Basic
	@Column(name = "ULTRA_LOW_FLAG", length = 1)
	private String ultraLowFlag;

	@Basic
	@Column(name = "DEL_FACILITY_FLAG", length = 1)
	private String delFacilityFlag;

	@Basic
	@Column(name = "DEL_FACILITY_NUMBER", length = 100)
	private String delFacilityNumber;

	@Basic
	@Column(name = "ADDRESS", length = 4000)
	private String address;

	@Basic
	@Column(name = "ADDRESS2", length = 4000)
	private String address2;

	@Basic
	@Column(name = "CITY", length = 1000)
	private String city;

	@Basic
	@Column(name = "POSTAL_CODE", length = 20)
	private String postalCode;

	@ManyToOne
	@JoinColumn(name = "PROVINCE_ID", referencedColumnName = "PROVINCE_ID")
	private WmsProvinces province;

	@Basic
	@Column(name = "STATE", length = 1000)
	private String state;

	@Basic
	@Column(name = "COUNTRY", length = 200)
	private String country;

	@Basic
	@Column(name = "LATITUDE", precision = 20, scale = 10)
	private BigDecimal latitude;

	@Basic
	@Column(name = "LONGITUDE", precision = 20, scale = 10)
	private BigDecimal longitude;

	@Basic
	@Column(name = "DELIVERY_INSTRUCTIONS", length = 4000)
	private String deliveryInstructions;

	@Basic
	@Column(name = "LOADING_DOCK_EXISTS", length = 1)
	private String loadingDockExists;

	@Basic
	@Column(name = "ORG_ID")
	private Long orgId;

	@Basic
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@Basic
	@Column(name = "CREATED_BY", length = 200)
	private String createdBy;

	@Basic
	@Column(name = "LAST_UPDATE_DATE")
	private Date lastUpdateDate;

	@Basic
	@Column(name = "LAST_UPDATED_BY", length = 200)
	private String lastUpdatedBy;

	@Basic
	@Column(name = "STATUS", length = 1)
	private String status;

	@Basic
	@Column(name = "PALLET_RACKING_FLAG", length = 1)
	private String palletRackingFlag;

	@Basic
	@Column(name = "STANDARD_FREEZER_FLAG", length = 1)
	private String standardFreezerFlag;

	@Basic
	@Column(name = "HEATING_FLAG", length = 1)
	private String heatingFlag;

	@Basic
	@Column(name = "COOLING_FLAG", length = 1)
	private String coolingFlag;

	@Basic
	@Column(name = "SITE_NUMBER", length = 26)
	private String siteNumber;

	@OneToMany(mappedBy = "deliverySite", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<WmsDeliverySiteContact> contacts = new ArrayList<>();

	@OneToMany(mappedBy = "deliverySite", cascade = CascadeType.ALL, orphanRemoval = true)
	private List<WmsDeliverySiteAttachment> attachments = new ArrayList<>();
}
