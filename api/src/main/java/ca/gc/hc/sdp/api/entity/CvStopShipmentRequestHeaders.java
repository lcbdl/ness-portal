package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Set;
import javax.persistence.Cacheable;
import javax.persistence.CascadeType;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

@Data
@Entity
@Table(name = "CV_STOPSHIP_REQUEST_HEADERS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Audited
@AuditTable(value = "CV_STOPSHIP_REQUEST_HEADERS_AUD")
public class CvStopShipmentRequestHeaders implements Serializable {

	private static final long serialVersionUID = 2628827611278365172L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_STOPSHIP_REQUEST_HEADERS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_STOPSHIP_REQUEST_HEADERS_S", sequenceName = "CV_STOPSHIP_REQUEST_HEADERS_S")
	@Column(name = "REQUEST_HEADER_ID", nullable = false, precision = 0)
	private long requestHeaderId;

	@Column(name = "REQUEST_HEADER_NUMBER", nullable = true, length = 100)
	private String requestHeaderNumber;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestors cvRequestors;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_PROFILE_ID", referencedColumnName = "REQUESTOR_PROFILE_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestorProfiles cvRequestorProfiles;

	@OneToMany(fetch = FetchType.EAGER, cascade = {CascadeType.ALL})
	@JoinColumn(name = "REQUEST_HEADER_ID", referencedColumnName = "REQUEST_HEADER_ID")
	// @JoinColumn(name = "REQUEST_HEADER_ID", referencedColumnName =
	// "REQUEST_HEADER_ID")
	@NotAudited
	public Set<CvStopshipRequestDetails> cvStopshipRequestDetails;

}
