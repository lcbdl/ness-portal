package ca.gc.hc.sdp.common.dtos;

import lombok.Data;
@Data
public class PortalActivitiesDTO {

	private Long requestorProfileId;

	private String ipAddress;

	private String requestUri;

	private String requestUrl;

	private String queryString;

	private String referer;

	private String requestMethod;

	private String loggedTime;

	private String userAgent;

	private String browser;

	private String browserType;

	private String browserMajorVersion;

	private String deviceType;

	private String platform;

	private String platformVersion;

	private String language;

	private String fileName;

	private String fileType;

}
