package ca.gc.hc.sdp.controllers;

import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.audit.AuditHeader;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;
import ca.gc.hc.sdp.services.ClamAVService;
import ca.gc.hc.sdp.services.FileService;

@Auditable(enabled = true, auditRequest = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)), auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled = false)))
@RestController
public class RequestForAssistanceRestController {

	private static final Logger logger = LoggerFactory.getLogger(RequestForAssistanceRestController.class);
	@Autowired
	private ClamAVService clamAVService;
	@Autowired
	private FileService fileService;

	@PostMapping(value = "/{page}/scanFiles")
	@ResponseBody
	public ResponseEntity<ScanResponseDTO> scanFiles(@PathVariable("page") final String page,
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files, Locale locale) {
		RequestForAssistanceRestController.logger.debug("current page: [" + page + "]");
		ScanResponseDTO scanResponseDTO = clamAVService.scanFiles(files, locale);
		if (scanResponseDTO != null) {
			return new ResponseEntity(scanResponseDTO, HttpStatus.OK);
		} else {
			return new ResponseEntity(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping(value = "/{page}/deleteFile")
	@ResponseBody
	public ResponseEntity<String> deleteFile(@PathVariable("page") final String page,
			@RequestPart(required = true, value = "fileUUID") String uuid, Locale locale) {
		String[] foundUUIDs = new String[1];
		ScanResultDTO scanResultDTO = clamAVService.checkScanCache(fileService.getFileSHA256ByUUID(uuid));
		if (scanResultDTO != null) {
			foundUUIDs[0] = uuid;
			fileService.deleteFilesFromDisk(foundUUIDs);
			return new ResponseEntity<String>("File successfully deleted", HttpStatus.NO_CONTENT);
		} else {
			return new ResponseEntity<String>("File not found", HttpStatus.NOT_FOUND);
		}
	}

	@PostMapping(value = "/{page}/scanFile")
	@ResponseBody
	public ResponseEntity<ScanResponseDTO> scanFile(@PathVariable("page") final String page,
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files, Locale locale) {
		RequestForAssistanceRestController.logger.debug("current page: [" + page + "]");
		ScanResponseDTO scanResponseDTO = clamAVService.scanFiles(files, locale);
		if (scanResponseDTO != null && oneValue(scanResponseDTO.getScanResults())) {
			if (scanResponseDTO.getScanResults().get(0).getClean()) {
				List<FileDescriptor> fileDescriptors = null;
				try {
					fileDescriptors = fileService.writeFilesToDisk(files);
					if (oneValue(fileDescriptors))
						scanResponseDTO.getScanResults().get(0).setUuid(fileDescriptors.get(0).getUuid());
				} catch (Exception e) {
					RequestForAssistanceRestController.logger
							.debug("fail to writeFilesToDisk on current page: [" + e + "]");
				}
			}
			return new ResponseEntity(scanResponseDTO, HttpStatus.OK);
		} else {
			return new ResponseEntity(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	private <T> boolean oneValue(List<T> in) {
		return (in == null) ? false : new java.util.HashSet<T>(in).size() == 1;
	}
}
