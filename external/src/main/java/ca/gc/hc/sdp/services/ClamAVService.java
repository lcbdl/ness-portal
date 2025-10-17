package ca.gc.hc.sdp.services;

import java.io.FileNotFoundException;
import java.util.ArrayList;
import java.util.Locale;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.client.ClamAvClient;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.common.dtos.ScanResponseDTO;
import ca.gc.hc.sdp.common.dtos.ScanResultDTO;
import ca.gc.hc.sdp.common.util.CheckSumUtil;
import ca.gc.hc.sdp.interceptor.UserInterceptorUtil;

@Service
public class ClamAVService {

	private static final Logger logger = LoggerFactory.getLogger(ClamAVService.class);

	@Value("${operation.clamAVURL}")
	protected String requestURL;

	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private DashboardService dashboardService;

	@Autowired
	private ClamAvClient clamAvClient;

	public Boolean isHealthy() {
		logger.debug("FC:: connecting to clamAV for health check using requestURL: " + requestURL);
		/*
		 * // Create Header HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.MULTIPART_FORM_DATA);
		 * 
		 * // Create Entity Body RestTemplate restTemplate = new RestTemplate();
		 * ResponseEntity<String> response = null; try { response =
		 * restTemplate.getForEntity(requestURL + "/health", String.class); } catch
		 * (Exception ex) { logger.error("Unable to get ClamAV Health: ", ex); return
		 * false; } return (response.getStatusCode() == HttpStatus.OK);
		 */

		try {
			String response = clamAvClient.isHealthy();
			logger.debug(response);
		} catch (Exception ex) {
			logger.error("Unable to get ClamAV Health: ", ex);
			return false;
		}
		return true;
	}

	public ScanResultDTO checkScanCache(String sha256) {
		logger.debug("FC:: connecting to clamAV to check cache using requestURL: " + requestURL);
		/*
		 * LinkedMultiValueMap<String, Object> map = new LinkedMultiValueMap<>();
		 * 
		 * // Create Header HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.MULTIPART_FORM_DATA);
		 * 
		 * // Create Entity Body HttpEntity<LinkedMultiValueMap<String, Object>> entity
		 * = new HttpEntity<>(map, headers); RestTemplate restTemplate = new
		 * RestTemplate(); ResponseEntity<ScanResultDTO> response = null;
		 * 
		 * try { // response = restTemplate.getForEntity(requestURL + "/scan/" + sha256,
		 * // ScanResponseDTO.class); response = restTemplate.exchange(requestURL +
		 * "/scan/" + sha256, HttpMethod.GET, entity, ScanResultDTO.class); } catch
		 * (Exception ex) { logger.error("Unable to get ClamAV Health: ", ex); return
		 * null; } return (response.getStatusCode() == HttpStatus.OK) ?
		 * response.getBody() : null;
		 */
		try {
			ScanResultDTO result = clamAvClient.checkScanCache(sha256);
			return result;
		} catch (Exception ex) {
			logger.error("Unable to get ClamAV: ", ex);
			return null;
		}
	}

	public ScanResponseDTO scanFiles(MultipartFile[] files, Locale locale) throws IllegalStateException {
		if (files.length == 0)
			return null;

		logger.debug("FC:: areFilesClean:");
		logger.debug("FC:: file count: {}", files.length);
		logger.debug("FC:: connecting to clamAV to scan file using requestURL: " + requestURL);
		/*
		 * Boolean result = true;
		 *
		 * // Prepare ClamAV API Request Object LinkedMultiValueMap<String, Object> map
		 * = new LinkedMultiValueMap<>(); for (MultipartFile file : files) { if
		 * (!file.isEmpty()) { try { map.add("multipleFiles", new
		 * ByteArrayResource(file.getBytes()) {
		 *
		 * @Override public String getFilename() { return file.getOriginalFilename(); }
		 * }); } catch (Exception ex) { logger.error("Unable to relay uploaded file! ",
		 * ex); } } }
		 *
		 * // Create Header HttpHeaders headers = new HttpHeaders();
		 * headers.setContentType(MediaType.MULTIPART_FORM_DATA);
		 *
		 * // Create Entity Body HttpEntity<LinkedMultiValueMap<String, Object>> entity
		 * = new HttpEntity<>(map, headers); try { SSLUtil.turnOffSslChecking(); } catch
		 * (NoSuchAlgorithmException e) { throw new RuntimeException(e); } catch
		 * (KeyManagementException e) { throw new RuntimeException(e); } RestTemplate
		 * restTemplate = new RestTemplate(); ResponseEntity<ScanResponseDTO> response =
		 * null; try { response = restTemplate.exchange(requestURL + "/scan",
		 * HttpMethod.POST, entity, ScanResponseDTO.class); } catch (Exception ex) {
		 * logger.error("Unable to scan files: ", ex); return null; }
		 */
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
			if (!scanResultDTO.getClean()) {
				PortalActivitiesDTO portalActivitiesDTO = createPortalActivitiesDTO(scanResultDTO);
				dashboardService.savePortalActivity(portalActivitiesDTO, locale);
			}
		}

		return response;
	}

	private PortalActivitiesDTO createPortalActivitiesDTO(ScanResultDTO scanResultDTO) {
		PortalActivitiesDTO portalActivitiesDTO = new PortalActivitiesDTO();
		portalActivitiesDTO.setRequestorProfileId(UserInterceptorUtil.requestorProfileId(userProfileBusinessService));
		portalActivitiesDTO.setIpAddress(UserInterceptorUtil.ipAddress());
		portalActivitiesDTO.setRequestUri(UserInterceptorUtil.requestUri());
		portalActivitiesDTO.setRequestUrl(UserInterceptorUtil.requestUrl());
		portalActivitiesDTO.setQueryString(UserInterceptorUtil.queryString());
		portalActivitiesDTO.setReferer(UserInterceptorUtil.referer());
		portalActivitiesDTO.setRequestMethod(UserInterceptorUtil.requestMethod());
		portalActivitiesDTO.setLoggedTime(UserInterceptorUtil.loggedTime());
		portalActivitiesDTO.setUserAgent(UserInterceptorUtil.userAgent());

		String[] browscaps = UserInterceptorUtil.browscaps();
		portalActivitiesDTO.setBrowser(browscaps[0]);
		portalActivitiesDTO.setBrowserType(browscaps[1]);
		portalActivitiesDTO.setBrowserMajorVersion(browscaps[2]);
		portalActivitiesDTO.setDeviceType(browscaps[3]);
		portalActivitiesDTO.setPlatform(browscaps[4]);
		portalActivitiesDTO.setPlatformVersion(browscaps[5]);

		portalActivitiesDTO.setLanguage(UserInterceptorUtil.language(userProfileBusinessService));

		portalActivitiesDTO.setFileName(UserInterceptorUtil.fileName(scanResultDTO));

		portalActivitiesDTO.setFileType(UserInterceptorUtil.fileType(scanResultDTO));
		return portalActivitiesDTO;
	}
}
