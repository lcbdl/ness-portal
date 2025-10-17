package ca.gc.hc.sdp.api.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;
import ca.gc.hc.sdp.api.service.CvDashboardKpisVService;
import ca.gc.hc.sdp.api.service.CvPortalActivitiesService;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.common.exception.RestException;

@RestController
public class PPEDashboardController extends BaseController {

	@Autowired
	private CvDashboardKpisVService cvDashboardKpisVService;

	@Autowired
	private CvPortalActivitiesService cvPortalActivitiesService;

	/**
	 * Retrieves dashboard KPIs for a given requestor.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param language
	 *            language preference
	 * @return response containing KPI data
	 */
	@GetMapping(value = "/dashboardKpis", params = "requestorId")
	public ResponseEntity<?> getDashboardKpis(@RequestParam String requestorId,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling DashboardKpis API: requestorid=" + requestorId);
			CvDashboardKpisV cvDashboardKpisV = cvDashboardKpisVService
					.findCvDashboardKpisByRequestorId(Long.parseLong(requestorId));
			if (cvDashboardKpisV != null) {
				return cvDashboardKpisVService.getCvDashboardKpisResponse(cvDashboardKpisV, language);
			} else {
				BaseController.log.error(getClass().getName() + "::getDashboardKpis: data errors ");
				throw new RestException("400", "Data errors, can't retrieve in DB");
			}

		} catch (Exception ex) {
			return handleException(ex);
		}

	}

	/**
	 * Saves a new portal activity record.
	 *
	 * @param portalActivitiesDTO
	 *            portal activity DTO
	 * @param language
	 *            language preference
	 * @return status of save
	 */
	@PostMapping(value = "/portalactivities", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> savePortalActivity(@RequestBody final PortalActivitiesDTO portalActivitiesDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {

		try {
			BaseController.log.debug("Calling savePortalActivity API:");
			cvPortalActivitiesService.save(portalActivitiesDTO);
			return new ResponseEntity<>(true, HttpStatus.OK);

		} catch (Exception ex) {
			return handleException(ex);
		}
	}

}
