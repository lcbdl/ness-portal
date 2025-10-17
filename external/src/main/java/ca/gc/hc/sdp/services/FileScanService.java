package ca.gc.hc.sdp.services;

import java.io.FileNotFoundException;
import java.util.ArrayList;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.ClamAvClient;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.common.util.CheckSumUtil;

@Service
public class FileScanService {

	private static final Logger logger = LoggerFactory.getLogger(FileScanService.class);

	private final ClamAvClient clamAvClient;

	public FileScanService(ClamAvClient clamAvClient) {
		this.clamAvClient = clamAvClient;
	}

	public ScanResponseDTO scanFiles(MultipartFile[] files) throws IllegalStateException {
		if (files.length == 0)
			return null;

		ScanResponseDTO response;
		try {
			response = clamAvClient.scanFiles(files);
		} catch (RuntimeException re) {
			// if the cause if FileNotFoundException, the file might have been deleted by
			// McAfee, we can consider this file is infected
			if (re.getCause() instanceof FileNotFoundException) {
				response = new ScanResponseDTO();
				response.setScanResults(new ArrayList<>());
				for (MultipartFile file : files) {
					ScanResultDTO scanResultDTO = new ScanResultDTO();
					response.getScanResults().add(scanResultDTO);
					scanResultDTO.setFilename(file.getOriginalFilename());
					scanResultDTO.setClean(false);
					scanResultDTO.setDetails("file was deleted");
					try {
						scanResultDTO.setSha256(CheckSumUtil.getSHA256FromBytes(file.getBytes()));
					} catch (Exception e) {
						// do nothing
					}
				}
			} else {
				throw re;
			}
		} catch (Exception ex) {
			logger.error("Unable to scan files: ", ex);
			return null;
		}
		logger.debug("Response from ClamAV: " + response);

		// logger.debug("Created Map of size: " + map.size());
		logger.debug("ScanResponse size: " + response.getScanResults().size());

		for (ScanResultDTO scanResultDTO : response.getScanResults()) {
			logger.debug("ScanResponse Result Entry => Filename: " + scanResultDTO.getFilename());
			logger.debug("ScanResponse Result Entry => Clean: " + scanResultDTO.getClean());
			logger.debug("ScanResponse Result Entry => Status: " + scanResultDTO.getStatus());
			logger.debug("ScanResponse Result Entry => SHA256: " + scanResultDTO.getSha256());
		}
		return response;
	}

}
