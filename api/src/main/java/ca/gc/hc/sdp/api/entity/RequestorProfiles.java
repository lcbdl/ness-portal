package ca.gc.hc.sdp.api.entity;

import java.util.Date;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.MappedSuperclass;

import lombok.Data;
import org.hibernate.annotations.Type;

@MappedSuperclass
@Data
public class RequestorProfiles {

	@Basic
	@Column(name = "PROFILE_NUMBER", nullable = true, length = 50)
	private String profileNumber;
	@Basic
	@Column(name = "FIRST_NAME", nullable = true, length = 250)
	private String firstName;
	@Basic
	@Column(name = "LAST_NAME", nullable = true, length = 250)
	private String lastName;
	@Basic
	@Column(name = "CONTACT_AUTHORITY", nullable = true, length = 500)
	private String contactAuthority;
	@Basic
	@Column(name = "CONTACT_EMAIL", nullable = true, length = 250)
	private String contactEmail;
	@Basic
	@Column(name = "CONTACT_PHONE_NUMBER", nullable = true, length = 50)
	private String contactPhoneNumber;
	@Basic
	@Column(name = "RECEIVER_NAME", nullable = true, length = 250)
	private String receiverName;
	@Basic
	@Column(name = "RECEIVER_PHONE_NUMBER", nullable = true, length = 50)
	private String receiverPhoneNumber;
	@Basic
	@Column(name = "STREET_NUMBER", nullable = true, length = 50)
	private String streetNumber;
	@Basic
	@Column(name = "STREET_NAME", nullable = true, length = 300)
	private String streetName;
	@Basic
	@Column(name = "CITY", nullable = true, length = 250)
	private String city;
	@Basic
	@Column(name = "POSTAL_CODE", nullable = true, length = 10)
	private String postalCode;
	@ManyToOne
	@JoinColumn(name = "PROVINCE_ID", referencedColumnName = "PROVINCE_ID")
	private CvProvinces cvProvinces;
	@Basic
	@Column(name = "PORTAL_USER_ID", nullable = true, length = 100)
	private String userId;
	@Basic
	@Column(name = "PORTAL_USER_NAME", nullable = true, length = 100)
	private String protalUserName;
	@Basic
	@Column(name = "CONTACT_PHONE_EXTENSION", nullable = true, length = 50)
	private String contactPhoneExtension;
	@Basic
	@Column(name = "COUNTRY_CODE", nullable = true, length = 100)
	private String contryCode;
	@Basic
	@Column(name = "PREFERRED_LANGUAGE", nullable = true, length = 100)
	private String preferredLanguage;
	@Column(name = "EXPIRY_DATE")
	private Date expiryDate;
	@Basic
	@Column(name = "METHOD_CODE", nullable = true, length = 100)
	private String methodCode;
	@Basic
	@Column(name = "DISPLAY_INFO", nullable = true, length = 4000)
	private String displayInfo;
	@Basic
	@Column(name = "DISPLAY_MEMBER_DIRECTORY_FLAG", nullable = false)
	@Type(type = "yes_no")
	private Boolean displayMemberFlag;
}
