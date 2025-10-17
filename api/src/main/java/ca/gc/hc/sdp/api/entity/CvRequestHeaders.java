package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;
import java.util.Set;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.OneToMany;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.validation.constraints.Pattern;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_REQUEST_HEADERS")
@Audited
@AuditTable(value = "CV_REQUEST_HEADERS_AUD")
public class CvRequestHeaders implements Serializable {

	private static final String EMAIL_PATTERN = "^(?=.{1,50}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-](\\S+)$";
	private static final String POSTAL_PATTERN = "^([ABCEGHJKLMNPRSTVXY]\\d[ABCEGHJKLMNPRSTVWXYZ]) ?(\\d[ABCEGHJKLMNPRSTVWXYZ]\\d)$";
	private static final String NUMBER_PATTERN = "^([0-9]\\d{0,49})$";
	private static final String PHONE_PATTERN = "^\\(?([0-9]{3})\\)?[- ]?([0-9]{3})[- ]?([0-9]{4})$";
	private static final long serialVersionUID = -7153936013336219068L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_REQUEST_HEADERS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_REQUEST_HEADERS_S", sequenceName = "CV_REQUEST_HEADERS_S")
	@Column(name = "REQUEST_HEADER_ID", nullable = false, precision = 0)
	private Long requestHeaderId;

	@Basic
	@Column(name = "REQUEST_NUMBER", nullable = true, length = 250)
	private String requestNumber;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestors cvRequestors;

	@Basic
	@Column(name = "CONTACT_NAME", length = 250)
	// @NotNull
	private String contactName;

	@Basic
	@Column(name = "CONTACT_EMAIL", length = 250)
	// @NotNull
	@Pattern(regexp = EMAIL_PATTERN)
	private String contactEmail;

	@Basic
	@Column(name = "CONTACT_PHONE_NUMBER", length = 50)
	@Pattern(regexp = PHONE_PATTERN)
	// @NotNull
	private String contactPhoneNumber;

	@Basic
	@Column(name = "RECEIVER_NAME", length = 250)
	// @NotNull
	private String receiverName;

	@Basic
	@Column(name = "RECEIVER_PHONE_NUMBER", length = 50)
	// @NotNull
	@Pattern(regexp = PHONE_PATTERN)
	private String receiverPhoneNumber;

	@Basic
	@Column(name = "STREET_NUMBER", length = 50)
	// @NotNull
	private String streetNumber;

	@Basic
	@Column(name = "STREET_NAME", length = 300)
	// @NotNull
	private String streetName;

	@Basic
	@Column(name = "CITY", length = 250)
	// @NotNull
	private String city;

	@Basic
	@Column(name = "PROVINCE_ID", precision = 0)
	// @NotNull
	private Long provinceId;

	@Basic
	@Column(name = "CONTACT_AUTHORITY", length = 300)
	private String contactAuthority;

	@Basic
	@Column(name = "POSTAL_CODE", length = 250)
	// @NotNull
	@Pattern(regexp = POSTAL_PATTERN, message = "error.msg.rfa.contactinfo.request.postal_code.regex")
	private String postalCode;

	@Column(name = "NEED_DATE")
	private Date needDate;

	@OneToMany(mappedBy = "cvRequestHeaders")
	@NotAudited
	private Set<CvRequests> cvRequests;

}
