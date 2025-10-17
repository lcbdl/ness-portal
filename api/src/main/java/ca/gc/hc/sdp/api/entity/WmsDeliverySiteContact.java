package ca.gc.hc.sdp.api.entity;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.EqualsAndHashCode;
import lombok.NoArgsConstructor;

@Data
@Entity
@Table(name = "WMS_DELIVERY_SITE_CONTACTS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Builder
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class WmsDeliverySiteContact {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DELIVERY_SITE_CONTACT_ID", nullable = false)
	@EqualsAndHashCode.Include
	private Long deliverySiteContactId;

	@ManyToOne
	@JoinColumn(name = "DELIVERY_SITE_ID", referencedColumnName = "DELIVERY_SITE_ID")
	private WmsDeliverySite deliverySite;

	@Basic
	@EqualsAndHashCode.Include
	@Column(name = "CONTACT_NAME", length = 400)
	private String contactName;

	@Basic
	@Column(name = "PRIMARY_FLAG", length = 1)
	private String primaryFlag;

	@Basic
	@Column(name = "PHONE_NUMBER", length = 100)
	private String phoneNumber;

	@Basic
	@Column(name = "EMAIL_ADDRESS", length = 1000)
	@EqualsAndHashCode.Include
	private String emailAddress;

	@Basic
	@Column(name = "ACTIVITY_END_DATE")
	private Date activityEndDate;

	@Basic
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@Basic
	@Column(name = "CREATED_BY", length = 100)
	private String createdBy;

	@Basic
	@Column(name = "LAST_UPDATE_DATE")
	private Date lastUpdateDate;

	@Basic
	@Column(name = "LAST_UPDATED_BY", length = 100)
	private String lastUpdatedBy;

	@Basic
	@Column(name = "EXTENSION", length = 50)
	private String extension;
}
