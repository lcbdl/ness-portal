package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.time.LocalDate;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;

@Data
@Entity
@Table(name = "WMS_PROVINCES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class WmsProvinces implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PROVINCE_ID", nullable = false, precision = 0)
	private Long provinceId;

	@Basic
	@Column(name = "PROVINCE_SHORT_NAME_ENG", nullable = false, length = 10)
	private String provinceShortNameEng;

	@Basic
	@Column(name = "PROVINCE_SHORT_NAME_FRC", length = 10)
	private String provinceShortNameFrc;

	@Basic
	@Column(name = "PROVINCE_NAME_ENG", length = 250)
	private String provinceNameEng;

	@Basic
	@Column(name = "PROVINCE_NAME_FRC", length = 250)
	private String provinceNameFrc;

	@Basic
	@Column(name = "COUNTRY_ENG", length = 250)
	private String countryEng;

	@Basic
	@Column(name = "COUNTRY_FRC", length = 250)
	private String countryFrc;

	@Basic
	@Column(name = "CREATION_DATE")
	private LocalDate creationDate;

	@Basic
	@Column(name = "CREATED_BY", length = 250)
	private String createdBy;

	@Basic
	@Column(name = "LAST_UPDATE_DATE")
	private LocalDate lastUpdateDate;

	@Basic
	@Column(name = "LAST_UPDATED_BY", length = 250)
	private String lastUpdatedBy;

}
