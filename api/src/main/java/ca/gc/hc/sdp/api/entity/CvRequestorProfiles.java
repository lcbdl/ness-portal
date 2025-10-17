package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.HashSet;
import java.util.Set;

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

import org.hibernate.envers.NotAudited;

import lombok.Data;
import lombok.EqualsAndHashCode;

@EqualsAndHashCode(callSuper = true)
@Data
@Entity
@Table(name = "CV_REQUESTOR_PROFILES")
public class CvRequestorProfiles extends RequestorProfiles implements Serializable {

	private static final long serialVersionUID = -3909180977248897558L;
	@Id
	// CV_REQUESTOR_PROFILES_S invisible sequence
	// @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =
	// "CV_REQUESTOR_PROFILES_S")
	// @SequenceGenerator(allocationSize = 1, name = "CV_REQUESTOR_PROFILES_S",
	// sequenceName = "CV_REQUESTOR_PROFILES_S")
	@Column(name = "REQUESTOR_PROFILE_ID", nullable = false, precision = 0)
	private long requestorProfileId;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	private CvRequestors cvRequestors;

	@ManyToMany(cascade = CascadeType.ALL, fetch = FetchType.EAGER)
	@JoinTable(name = "CV_PORTAL_USER_ROLES", joinColumns = @JoinColumn(name = "REQUESTOR_PROFILE_ID"), inverseJoinColumns = @JoinColumn(name = "ROLE_ID"))
	@NotAudited
	private Set<CvPortalRoles> roles = new HashSet<>();
}
