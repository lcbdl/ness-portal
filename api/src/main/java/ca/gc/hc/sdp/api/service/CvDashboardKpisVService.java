package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CVPortalAnnouncements;
import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;
import ca.gc.hc.sdp.api.repository.ICVPortalAnnouncementsRepository;
import ca.gc.hc.sdp.api.repository.ICvDashboardKpisVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;
import ca.gc.hc.sdp.common.dtos.PortalAnnouncementsDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CvDashboardKpisVService implements ICvDashboardKpisVService {

	@Autowired
	private ICvDashboardKpisVRepository iCvDashboardKpisVRepository;

	@Autowired
	ICVPortalAnnouncementsRepository iCVPortalAnnouncementsRepository;

	@Override
	public CvDashboardKpisV findCvDashboardKpisByRequestorId(Long requestorId) {
		return iCvDashboardKpisVRepository.findCvDashboardKpisByRequestorId(requestorId);
	}

	@Override
	public ResponseEntity<?> getCvDashboardKpisResponse(CvDashboardKpisV cvDashboardKpisV, String language) {
		return new ResponseEntity<>(convertEntityToCvDashboardKpissDTOs(cvDashboardKpisV, language), HttpStatus.OK);
	}

	@Override
	public DashboardKpisDTO convertEntityToCvDashboardKpissDTOs(CvDashboardKpisV cvDashboardKpisV, String language) {
		DashboardKpisDTO dashboardKpisDTO = new DashboardKpisDTO();
		if (language == null) {
			language = CommonConstants.ENGLISH;
		}
		Locale locale = new Locale(language, "CA");
		if (cvDashboardKpisV.getActiveStopShipments() != null) {
			dashboardKpisDTO.setActiveStopShipments(
					BaseService.formatNumber(locale, cvDashboardKpisV.getActiveStopShipments()));
		}
		if (cvDashboardKpisV.getTotalProductShipped() != null) {
			dashboardKpisDTO
					.setProductsShipped(BaseService.formatNumber(locale, cvDashboardKpisV.getTotalProductShipped()));
		}
		if (cvDashboardKpisV.getShipmentsInLast30Days() != null) {
			dashboardKpisDTO.setShipmentsInLast30Days(
					BaseService.formatNumber(locale, cvDashboardKpisV.getShipmentsInLast30Days()));
		}
		if (cvDashboardKpisV.getUpcomingAllocations() != null) {
			dashboardKpisDTO.setUpcomingAllocations(
					BaseService.formatNumber(locale, cvDashboardKpisV.getUpcomingAllocations()));
		}
		List<CVPortalAnnouncements> cVPortalAnnouncementsList = iCVPortalAnnouncementsRepository
				.findAllByRequestorIdWithNull(cvDashboardKpisV.getRequestorId());
		if (cVPortalAnnouncementsList != null && cVPortalAnnouncementsList.size() > 0) {
			List<PortalAnnouncementsDTO> announcements = new ArrayList<PortalAnnouncementsDTO>();
			for (CVPortalAnnouncements cVPortalAnnouncements : cVPortalAnnouncementsList) {
				PortalAnnouncementsDTO portalAnnouncementsDTO = new PortalAnnouncementsDTO();
				if (CommonConstants.FRENCH.equals(language)) {
					portalAnnouncementsDTO.setAnnouncementTitle(cVPortalAnnouncements.getTitleFrc());
					portalAnnouncementsDTO.setAnnouncementText(cVPortalAnnouncements.getAnnouncementTextFrc());
				} else {
					portalAnnouncementsDTO.setAnnouncementTitle(cVPortalAnnouncements.getTitleEng());
					portalAnnouncementsDTO.setAnnouncementText(cVPortalAnnouncements.getAnnouncementTextEng());
				}
				announcements.add(portalAnnouncementsDTO);
			}
			dashboardKpisDTO.setAnnouncements(announcements);
		}
		return dashboardKpisDTO;
	}
}
