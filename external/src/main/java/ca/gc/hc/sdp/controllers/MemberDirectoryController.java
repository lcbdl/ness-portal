package ca.gc.hc.sdp.controllers;

import java.util.List;
import java.util.Locale;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;
import ca.gc.hc.sdp.services.DashboardService;

@RestController
public class MemberDirectoryController {

	@Autowired
	private DashboardService dashboardService;

	@RequestMapping(method = RequestMethod.GET, value = "members", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody()
	public ResponseEntity<List<RequestorProfilesDTO>> getMembers(Locale locale) {
		List<RequestorProfilesDTO> list = dashboardService.getRequestorsProfiles(locale);
		return ResponseEntity.ok(list);
	}
}
