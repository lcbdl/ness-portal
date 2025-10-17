package ca.gc.hc.sdp.controllers;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.util.Arrays;
import java.util.Base64;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;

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
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderForm;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;
import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.RequestorFileDTO;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.EventFolderService;
import ca.gc.hc.sdp.services.EventTypesService;
import ca.gc.hc.sdp.services.RequestorFileService;
import ca.gc.hc.sdp.services.ResponseHubService;

@RestController
public class FileFolderController extends BaseController {

	@Autowired
	private ResponseHubService responseHubService;
	@Autowired
	private EventTypesService eventTypesService;
	@Autowired
	private EventFolderService eventFolderService;
	@Autowired
	private RequestorFileService requestorFileService;

	@RequestMapping(method = RequestMethod.GET, value = "fileFolders", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody()
	public ResponseEntity<FileFolderRootDTO> getFileFolders(Locale locale) {
		FileFolderRootDTO result = responseHubService.getFileFolders(locale);
		return ResponseEntity.ok(result);
	}

	@RequestMapping(method = RequestMethod.GET, value = "fileFolder/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody()
	public ResponseEntity<FileFolderDetails> getFileFolder(@PathVariable("id") String folderId, Locale locale) {
		FileFolderDetails result = responseHubService.getFileFolder(folderId, locale);
		return ResponseEntity.ok(result);
	}

	@RequestMapping(method = RequestMethod.GET, value = "folderTypes", produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody()
	public ResponseEntity<List<EventTypesDTO>> getFolderTypes(Locale locale) {
		List<EventTypesDTO> result = eventTypesService.getEventTypes(locale);
		return ResponseEntity.ok(result);
	}

	@RequestMapping(method = RequestMethod.POST, value = "newfolder", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	@ResponseBody
	public ResponseEntity<FileFolderForm> createNewFolder(

			Locale locale, @RequestBody FileFolderForm fileFolderForm) {
		String crid = retrieveRequestorId("");
		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderNameEng(fileFolderForm.getFolderNameEn());
		docMgrFoldersDTO.setFolderNameFrc(fileFolderForm.getFolderNameFr());
		docMgrFoldersDTO.setStatus(fileFolderForm.getStatus());
		docMgrFoldersDTO.setEventType(fileFolderForm.getEventTypeId());
		docMgrFoldersDTO.setLocale(locale.getLanguage());
		docMgrFoldersDTO.setCreationDate(new Date());
		docMgrFoldersDTO.setParentFolderId(fileFolderForm.getParentFolderId());
		docMgrFoldersDTO = eventFolderService.saveEvent(docMgrFoldersDTO, crid, userId, locale);
		Long newFolderId = null;
		if (docMgrFoldersDTO != null)
			newFolderId = docMgrFoldersDTO.getFolderId();
		fileFolderForm.setFolderId(newFolderId);
		return ResponseEntity.ok(fileFolderForm);
	}

	@DeleteMapping("/requestorFile/{fileId}")
	public ResponseEntity<?> deleteRequestorFile(Locale locale, @PathVariable String fileId) {
		responseHubService.deleteAttachmentById(fileId, null);
		return ResponseEntity.ok(true);
	}

	@PostMapping("/uploadRequestorFile")
	public ResponseEntity<?> requestorFileUploadSubmit(@RequestParam("files") MultipartFile[] files,
			@RequestParam("fileFolderId") String fileFolderId, Locale locale) {

		try {
			CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

			List<FileUploadResponse> fileUploadResponses = Arrays.stream(files).map(file -> {
				try {
					return requestorFileService.saveFile(file, fileFolderId, locale, userDetails);
				} catch (IOException e) {
					throw new UncheckedIOException(e);
				}
			}).collect(Collectors.toList());

			return new ResponseEntity<>(fileUploadResponses, HttpStatus.OK);
		} catch (UncheckedIOException e) {
			return new ResponseEntity<>(e.getMessage(), HttpStatus.INTERNAL_SERVER_ERROR);
		}
	}

	@GetMapping("/downloadRequestorFile/{requestorFileId}")
	public HttpEntity<byte[]> downloadRequestorFile(@PathVariable("requestorFileId") final String requestorFileId,
			Locale locale) {

		RequestorFileDTO requestorFileDTO = requestorFileService.findFile(locale, requestorFileId);

		byte[] documentBody = Base64.getDecoder().decode(requestorFileDTO.getFileContent());
		HttpHeaders httpHeaders = new HttpHeaders();
		httpHeaders.set(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=" + requestorFileDTO.getFileName());
		httpHeaders.setContentType(MediaType.parseMediaType(requestorFileDTO.getMimeType()));
		httpHeaders.setContentLength(documentBody.length);
		return new HttpEntity<byte[]>(documentBody, httpHeaders);
	}
}
