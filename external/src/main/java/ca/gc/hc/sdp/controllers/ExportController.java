package ca.gc.hc.sdp.controllers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.services.LocalTestDataBusinessService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@Controller
public class ExportController extends BaseController {

	private static final Logger log = LoggerFactory.getLogger(ExportController.class);

	// TOTO replace with apiService
	@Autowired
	private LocalTestDataBusinessService mockDataService;

	// @Autowired
	// private ExportBusinessService exportService;

	// @RequestMapping("/export")
	// public void exportToCSV(HttpServletResponse response, Locale locale,
	// @RequestParam(value = "refNumber", required = true) String refNumber) throws
	// IOException {
	//
	// log.debug("==>locale is {}", locale.getLanguage());
	//
	// response.setContentType("text/csv");
	// DateFormat dateFormatter = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss");
	// String currentDateTime = dateFormatter.format(new Date());
	// // TODO bilingual
	// String fileName = "stop_shipment_request_" + refNumber + ".csv";
	//
	// String headerKey = "Content-Disposition";
	// String headerValue = "attachment; filename=" + fileName;
	// response.setHeader(headerKey, headerValue);
	//
	// List<StopShipmentHistoryDTO> dtoList =
	// mockDataService.getSelectApplicantListTestData();
	// exportService.writeObjectToCSV(response.getWriter(), dtoList);
	// }

}
