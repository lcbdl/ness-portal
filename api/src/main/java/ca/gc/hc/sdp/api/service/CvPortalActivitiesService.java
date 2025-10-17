package ca.gc.hc.sdp.api.service;

import java.time.LocalDateTime;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvPortalActivities;
import ca.gc.hc.sdp.api.repository.ICvPortalActivitiesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;

@Service
public class CvPortalActivitiesService extends BaseService implements ICvPortalActivitiesService {
	@Autowired
	ICvPortalActivitiesRepository iCvPortalActivitiesRepository;

	@Override
	public void save(PortalActivitiesDTO portalActivitiesDTO) {
		CvPortalActivities cvPortalActivities = new CvPortalActivities();
		cvPortalActivities.setBrowser(portalActivitiesDTO.getBrowser());
		cvPortalActivities.setBrowserMajorVersion(portalActivitiesDTO.getBrowserMajorVersion());
		cvPortalActivities.setBrowserType(portalActivitiesDTO.getBrowserType());
		cvPortalActivities.setDeviceType(portalActivitiesDTO.getDeviceType());
		cvPortalActivities.setIpAddress(portalActivitiesDTO.getIpAddress());
		cvPortalActivities
				.setLoggedTime(LocalDateTime.parse(portalActivitiesDTO.getLoggedTime(), CommonConstants.FORMATTER_LOG));
		cvPortalActivities.setPlatform(portalActivitiesDTO.getPlatform());
		cvPortalActivities.setPlatformVersion(portalActivitiesDTO.getPlatformVersion());
		cvPortalActivities.setQueryString(portalActivitiesDTO.getQueryString());
		cvPortalActivities.setReferer(portalActivitiesDTO.getReferer());
		cvPortalActivities.setRequestMethod(portalActivitiesDTO.getRequestMethod());
		cvPortalActivities.setRequestorProfileId(portalActivitiesDTO.getRequestorProfileId());
		cvPortalActivities.setRequestUri(portalActivitiesDTO.getRequestUri());
		cvPortalActivities.setRequestUrl(portalActivitiesDTO.getRequestUrl());
		cvPortalActivities.setUserAgent(portalActivitiesDTO.getUserAgent());
		cvPortalActivities.setLanguage(portalActivitiesDTO.getLanguage());
		cvPortalActivities.setFileName(portalActivitiesDTO.getFileName());
		cvPortalActivities.setFileType(portalActivitiesDTO.getFileType());
		iCvPortalActivitiesRepository.save(cvPortalActivities);
	}

}
