package ca.gc.hc.sdp.controllers;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;
import ca.gc.hc.sdp.services.FileScanService;
import ca.gc.hc.sdp.services.FileService;

@RestController
@RequestMapping("/api/file")
public class FileUploadRestController {

	private static final Logger logger = LoggerFactory.getLogger(FileUploadRestController.class);

	@Autowired
	private FileService fileService;

	@Autowired
	private FileScanService fileScanService;

	private <T> boolean oneValue(List<T> in) {
		return (in == null) ? false : new java.util.HashSet<T>(in).size() == 1;
	}

	@PostMapping("/scanFile")
	@ResponseBody
	public ResponseEntity<ScanResponseDTO> scanFiles(
			@RequestPart(required = true, value = "multipleFiles") MultipartFile[] files) {

		ScanResponseDTO scanResponseDTO = fileScanService.scanFiles(files);
		if (scanResponseDTO != null && oneValue(scanResponseDTO.getScanResults())) {
			if (scanResponseDTO.getScanResults().get(0).getClean()) {
				List<FileDescriptor> fileDescriptors = null;
				try {
					fileDescriptors = fileService.writeFilesToDisk(files);
					if (oneValue(fileDescriptors))
						scanResponseDTO.getScanResults().get(0).setUuid(fileDescriptors.get(0).getUuid());
				} catch (Exception e) {
					FileUploadRestController.logger.debug("fail to writeFilesToDisk on current page: [" + e + "]");
				}
			}
			return new ResponseEntity<>(scanResponseDTO, HttpStatus.OK);
		} else {
			return new ResponseEntity<>(null, HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@DeleteMapping("/{uuid}")
	public ResponseEntity<String> deleteFile(@PathVariable String uuid) {
		// Check if file exists on disk before deletion
		String fileName = fileService.getFilenameByUUID(uuid);
		if (fileName != null) {
			try {
				fileService.deleteFilesFromDisk(new String[]{uuid});
				return new ResponseEntity<>("File successfully deleted", HttpStatus.NO_CONTENT);
			} catch (Exception e) {
				logger.error("Failed to delete file with UUID: {}", uuid, e);
				return new ResponseEntity<>("Error deleting file", HttpStatus.INTERNAL_SERVER_ERROR);
			}
		} else {
			return new ResponseEntity<>("File not found", HttpStatus.NOT_FOUND);
		}
	}

	@GetMapping("/{id}")
	public HttpEntity<byte[]> getScannedFileById(Locale locale, @PathVariable("id") final String id) {
		logger.debug("======== getScannedFileById [GET]========");

		String fileName = fileService.getFilenameByUUID(id);
		MultipartFile[] files = fileService.readFilesFromDisk("multipleFiles", new String[]{id});
		byte[] documentBody = new byte[0];
		HttpHeaders header = null;

		for (MultipartFile file : files) {
			try {
				documentBody = file.getBytes();
			} catch (Exception e) {
				logger.info("======== fail to convert file to binary array ========", e);
			}
			header = generateHttpHeaders(documentBody, fileName, file);
		}

		return new HttpEntity<>(documentBody, header);
	}

	/**
	 * Generate http headers by binary content
	 */
	private HttpHeaders generateHttpHeaders(byte[] content, String fileName, MultipartFile file) {
		HttpHeaders httpHeaders = new HttpHeaders();

		// Always quote filename
		httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + fileName + "\"");

		// Detect MIME type
		String contentType = file.getContentType();
		if (contentType == null || contentType.isBlank()) {
			try {
				// Try to guess from filename
				Path path = Paths.get(fileName);
				contentType = Files.probeContentType(path);
			} catch (IOException e) {
				contentType = "application/octet-stream"; // fallback
			}
		}

		httpHeaders.setContentType(MediaType.parseMediaType(contentType));
		httpHeaders.setContentLength(content.length);

		return httpHeaders;
	}
}