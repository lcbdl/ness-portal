package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;
import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;
import org.springframework.http.ResponseEntity;

public interface ICvDashboardKpisVService {

	CvDashboardKpisV findCvDashboardKpisByRequestorId(Long requestorId);

	ResponseEntity<?> getCvDashboardKpisResponse(CvDashboardKpisV cvDashboardKpisV, String language);

	DashboardKpisDTO convertEntityToCvDashboardKpissDTOs(CvDashboardKpisV cvDashboardKpisV, String language);
}
