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

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;

@Data
@Entity
@Table(name = "WMS_ORGANIZATIONS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class WmsOrganizations implements Serializable {

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ORG_ID", nullable = false, precision = 0)
	private Long orgId;

	@Basic
	@Column(name = "ORG_SHORT_NAME_ENG", length = 10)
	private String orgShortNameEng;

	@Basic
	@Column(name = "ORG_SHORT_NAME_FRC", length = 10)
	private String orgShortNameFrc;

	@Basic
	@Column(name = "ORG_NAME_ENG", length = 250)
	private String orgNameEng;

	@Basic
	@Column(name = "ORG_NAME_FRC", length = 250)
	private String orgNameFrc;

	@Basic
	@Column(name = "ORG_ROLE_PREFIX", length = 3)
	private String orgRolePrefix;

	@Basic
	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@Basic
	@Column(name = "CREATED_BY", length = 250)
	private String createdBy;

	@Basic
	@Column(name = "LAST_UPDATE_DATE")
	private Date lastUpdateDate;

	@Basic
	@Column(name = "LAST_UPDATED_BY", length = 250)
	private String lastUpdatedBy;

}
