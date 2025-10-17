package ca.gc.hc.sdp.api.controller;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import ca.gc.hc.sdp.api.entity.CvDocFolders;
import ca.gc.hc.sdp.api.service.CvEventTypesService;
import ca.gc.hc.sdp.api.service.ICvDocFolderService;
import ca.gc.hc.sdp.api.service.ICvResponseHubAttachmentsService;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;

@RestController
public class DocFolderController extends BaseController {

	@Autowired
	private ICvDocFolderService iCvDocFolderService;

	@Autowired
	private ICvResponseHubAttachmentsService iCvResponseHubAttachmentsService;

	@Autowired
	private CvEventTypesService cvEventTypesService;

	@PostMapping(value = "/eventFolder/requestors/{id}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> addEventByRequestor(@PathVariable(required = true) String id,
			@RequestBody DocMgrFoldersDTO docMgrFoldersDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling saveEventByRequestor API with requestorId [" + id + "]");
		try {
			CvDocFolders cvDocFolder = iCvDocFolderService.save(Long.parseLong(id), docMgrFoldersDTO);
			docMgrFoldersDTO.setFolderId(cvDocFolder.getDocmgrFolderId());
			return new ResponseEntity<>(docMgrFoldersDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@PostMapping(value = "/eventFolder/requestors/{id}/profile/{pid}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> addEventByRequestor(@PathVariable(required = true) String id,
			@PathVariable(required = true) String pid, @RequestBody DocMgrFoldersDTO docMgrFoldersDTO,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling saveEventByRequestor API with requestorId [" + id + "]");
		BaseController.log.debug("Calling saveEventByRequestor API with requestorProfileId [" + pid + "]");
		try {
			CvDocFolders cvDocFolder = iCvDocFolderService.save(Long.parseLong(id), Long.parseLong(pid),
					docMgrFoldersDTO);
			docMgrFoldersDTO.setFolderId(cvDocFolder.getDocmgrFolderId());
			return new ResponseEntity<>(docMgrFoldersDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/eventFolder/status/{id}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> getEventsByStatus(@PathVariable(required = true) String id,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling getEventsByStatus API with status [" + id + "]");
		try {
			int[] ids = Arrays.stream(id.split(",")).mapToInt(Integer::parseInt).toArray();
			List<DocMgrFoldersDTO> docMgrFoldersDTOs = iCvDocFolderService.getAllByStatus(ids);
			return new ResponseEntity<>(docMgrFoldersDTOs, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/eventFolder/summaryFields", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> getSummaryFields(@RequestParam final String language) {
		try {
			List<DocMgrFilesDTO> docMgrFilesDTOs = iCvResponseHubAttachmentsService.getSummaryFieldsForEventFolder();
			return new ResponseEntity<>(docMgrFilesDTOs, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/eventFolder/summaryField/{id}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> getSummaryField(
			@RequestHeader(value = "accept-language", required = false) final String language,
			@PathVariable(required = true) String id) {
		try {
			List<DocMgrFilesDTO> docMgrFilesDTOs = iCvResponseHubAttachmentsService
					.getSummaryFieldForEventFolder(Long.parseLong(id));
			return new ResponseEntity<>(docMgrFilesDTOs, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@GetMapping(value = "/eventTypes")
	public ResponseEntity<?> getEventTypes(@RequestParam Map<String, String> requestParams,
			@RequestHeader(value = "accept-language", required = false) String language) {
		try {
			BaseController.log.debug("Calling getEventTypes API:");
			return new ResponseEntity<List<EventTypesDTO>>(cvEventTypesService.getAllEventTypes(), HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@PutMapping(value = "/eventFolder/{id}/status/{sid}", produces = "application/json", consumes = "application/json")
	public ResponseEntity<?> updateEventsStatus(@PathVariable(required = true) String id,
			@PathVariable(required = true) String sid,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		BaseController.log.debug("Calling updateEventsStatus API with event [" + id + "]");
		BaseController.log.debug("Calling updateEventsStatus API with status [" + sid + "]");
		try {
			List<Long> ids = Arrays.stream(id.split(",")).map(Long::valueOf).collect(Collectors.toList());
			List<Integer> status = Arrays.stream(sid.split(",")).map(Integer::valueOf).collect(Collectors.toList());
			if (status.size() != 1) {
				return new ResponseEntity<>(Boolean.FALSE, HttpStatus.NO_CONTENT);
			}
			int numberOfUpdated = iCvDocFolderService.updateStatusByIds(status.get(0), ids);
			return new ResponseEntity<>((numberOfUpdated == ids.size()), HttpStatus.NO_CONTENT);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/fileFolders", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getFileFolders(
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {
			FileFolderRootDTO fileFolderRootDTO = iCvResponseHubAttachmentsService.getFileFolders();
			return new ResponseEntity<>(fileFolderRootDTO, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}

	@CrossOrigin(origins = "*")
	@GetMapping(value = "/fileFolder/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<?> getFileFolder(@PathVariable(name = "id") String folderId,
			@RequestHeader(value = "accept-language", required = false) final String language) {
		try {
			FileFolderDetails fileFolderDetails = iCvResponseHubAttachmentsService.getFileFolder(Long.valueOf(folderId),
					language);
			return new ResponseEntity<>(fileFolderDetails, HttpStatus.OK);
		} catch (Exception ex) {
			return handleException(ex);
		}
	}
}
