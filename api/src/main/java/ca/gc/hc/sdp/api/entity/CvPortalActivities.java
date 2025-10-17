package ca.gc.hc.sdp.api.entity;

import java.time.LocalDateTime;

import javax.persistence.*;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_PORTAL_ACTIVITIES")
public class CvPortalActivities {

	@Id
	@Column(name = "PORTAL_ACTIVITY_ID", nullable = false, precision = 0)
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	Long portalActivityId;

	@Basic
	@Column(name = "REQUESTOR_PROFILE_ID", nullable = true, precision = 0)
	private Long requestorProfileId;

	@Basic
	@Column(name = "IP_ADDRESS", nullable = true, length = 50)
	private String ipAddress;

	@Basic
	@Column(name = "REQUEST_URI", nullable = true, length = 4000)
	private String requestUri;

	@Basic
	@Column(name = "REQUEST_URL", nullable = true, length = 4000)
	private String requestUrl;

	@Basic
	@Column(name = "QUERY_STRING", nullable = true, length = 4000)
	private String queryString;

	@Basic
	@Column(name = "REFERER", nullable = true, length = 4000)
	private String referer;

	@Basic
	@Column(name = "REQUEST_METHOD", nullable = true, length = 50)
	private String requestMethod;

	@Column(name = "LOGGED_TIME", nullable = true, length = 50)
	private LocalDateTime loggedTime;

	@Basic
	@Column(name = "USER_AGENT", nullable = true, length = 4000)
	private String userAgent;

	@Basic
	@Column(name = "BROWSER", nullable = true, length = 50)
	private String browser;

	@Basic
	@Column(name = "BROWSER_TYPE", nullable = true, length = 50)
	private String browserType;

	@Basic
	@Column(name = "BROWSER_MAJOR_VERSION", nullable = true, length = 50)
	private String browserMajorVersion;

	@Basic
	@Column(name = "DEVICE_TYPE", nullable = true, length = 50)
	private String deviceType;

	@Basic
	@Column(name = "PLATFORM", nullable = true, length = 50)
	private String platform;

	@Basic
	@Column(name = "PLATFORM_VERSION", nullable = true, length = 50)
	private String platformVersion;

	@Basic
	@Column(name = "LANGUAGE", nullable = true, length = 50)
	private String language;

	// @Basic
	// @Column(name = "FILE_NAME", nullable = true, length = 2000)
	@Transient
	private String fileName;

	// @Basic
	// @Column(name = "FILE_TYPE", nullable = true, length = 250)
	@Transient
	private String fileType;

}
