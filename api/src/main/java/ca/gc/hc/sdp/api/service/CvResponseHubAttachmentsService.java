package ca.gc.hc.sdp.api.service;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

import org.apache.tika.mime.MimeType;
import org.apache.tika.mime.MimeTypes;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.util.StringUtils;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvDocFolders;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.api.repository.ICvDocFoldersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.api.repository.ICvResponseHubAttachmentsRepository;
import ca.gc.hc.sdp.api.tool.TreeSearch;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.FileDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderDetails;
import ca.gc.hc.sdp.common.dtos.FileFolderRootDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderStatDTO;
import ca.gc.hc.sdp.common.dtos.FileUploadResponse;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;

@Service
public class CvResponseHubAttachmentsService implements ICvResponseHubAttachmentsService {

	@Autowired
	private ICvResponseHubAttachmentsRepository iCvResponseHubAttachmentsRepository;
	@Autowired
	private ICvDocFoldersRepository iCvDocFoldersRepository;
	@Autowired
	private ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	MimeTypes allTypes = MimeTypes.getDefaultMimeTypes();

	@Transactional
	@Override
	public void saveAllAttachmentsByRequestorIdAndEventId(Long requestorId, Long requestorProfileId, Long eventId,
			List<ResponseHubAttachmentsDTO> files) throws IOException {
		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(requestorId);
		CvRequestorProfiles cvRequestorProfiles = new CvRequestorProfiles();
		cvRequestorProfiles.setRequestorProfileId(requestorProfileId);
		for (ResponseHubAttachmentsDTO file : files) {
			CvResponseHubAttachments cvResponseHubAttachments = new CvResponseHubAttachments();
			cvResponseHubAttachments.setCvRequestorProfiles(cvRequestorProfiles);
			cvResponseHubAttachments.setCvRequestors(cvRequestors);
			cvResponseHubAttachments.setEventId(eventId);
			cvResponseHubAttachments.setFileName(file.getFileName());
			cvResponseHubAttachments.setMimeType(file.getMimeType());
			cvResponseHubAttachments.setFileSize(file.getFileSize());
			cvResponseHubAttachments.setFileContent(Base64.getDecoder().decode(file.getFileContent()));
			iCvResponseHubAttachmentsRepository.save(cvResponseHubAttachments);
		}
	}

	@Transactional
	@Override
	public List<CvResponseHubAttachments> saveAllAttachmentsByRequestorIdAndEventId(Long requestorId,
			Long requestorProfileId, Long eventId, MultipartFile[] files) throws IOException {
		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(requestorId);
		CvRequestorProfiles cvRequestorProfiles = new CvRequestorProfiles();
		cvRequestorProfiles.setRequestorProfileId(requestorProfileId);
		List<CvResponseHubAttachments> list = new ArrayList<>();
		for (MultipartFile file : files) {
			String fileName = StringUtils.cleanPath(file.getOriginalFilename());
			CvResponseHubAttachments cvResponseHubAttachments = new CvResponseHubAttachments();
			cvResponseHubAttachments.setCvRequestorProfiles(cvRequestorProfiles);
			cvResponseHubAttachments.setCvRequestors(cvRequestors);
			cvResponseHubAttachments.setEventId(eventId);
			cvResponseHubAttachments.setFileName(fileName);
			cvResponseHubAttachments.setMimeType(file.getContentType());
			cvResponseHubAttachments.setFileSize(file.getSize());
			cvResponseHubAttachments.setFileContent(file.getBytes());
			cvResponseHubAttachments = iCvResponseHubAttachmentsRepository.save(cvResponseHubAttachments);
			list.add(cvResponseHubAttachments);
		}
		return list;
	}

	@Override
	public void deleteAttachmentById(Long attachmentId) {
		iCvResponseHubAttachmentsRepository.deleteById(attachmentId);
	}

	@Override
	public Optional<CvResponseHubAttachments> findAttachmentById(Long attachmentId) {
		return iCvResponseHubAttachmentsRepository.findById(attachmentId);
	}

	@Override
	public List<DocMgrFilesDTO> getSummaryFieldsForEventFolder() {
		return iCvResponseHubAttachmentsRepository.getSummaryFieldsForEventFolder();
	}

	@Override
	public List<DocMgrFilesDTO> getSummaryFieldForEventFolder(Long folderId) {
		return iCvResponseHubAttachmentsRepository.getSummaryFieldForEventFolder(folderId);
	}

	@Override
	public Page<CvResponseHubAttachments> findAllAttachmentsByFolderId(int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language) {
		List<Sort.Order> orders = new ArrayList<Sort.Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			String field = sortArray[0];
			String direction = sortArray[1];

			if ("fileName".equalsIgnoreCase(field)) {
				Long folderId = Long.valueOf(requestParams.get(CommonConstants.FIELD_SUMMARY_FOLDER));
				if ("asc".equalsIgnoreCase(direction)) {
					return iCvResponseHubAttachmentsRepository.findByEventIdOrderByFileNameIgnoreCaseAsc(folderId,
							PageRequest.of(pageNo, pageSize));
				} else {
					return iCvResponseHubAttachmentsRepository.findByEventIdOrderByFileNameIgnoreCaseDesc(folderId,
							PageRequest.of(pageNo, pageSize));
				}
			} else {
				if (sortArray[0].contains(",")) {
					for (String sortOrder : sortArray) {
						String[] _sort = sortOrder.split(",");
						orders.add(getOrderForRequestAttachment(_sort[0], _sort[1]));
					}
				} else {
					orders.add(getOrderForRequestAttachment(sortArray[0], sortArray[1]));
				}
			}
		} else {
			orders.add(new Sort.Order(Sort.Direction.DESC, CommonConstants.FIELD_MODIFIED));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);

		CvResponseHubAttachments cvResponseHubAttachments = new CvResponseHubAttachments();
		String summaryFolderId = requestParams.get(CommonConstants.FIELD_SUMMARY_FOLDER);
		if (!StringUtils.isEmpty(summaryFolderId)) {
			cvResponseHubAttachments.setEventId(Long.valueOf(summaryFolderId));
		}
		Example<CvResponseHubAttachments> exCvResponseHubAttachments = Example.of(cvResponseHubAttachments);

		return iCvResponseHubAttachmentsRepository.findAll(exCvResponseHubAttachments, pageable);
	}

	private Sort.Order getOrderForRequestAttachment(String field, String direction) {
		String sortField = field;
		if (field.equals(CommonConstants.FIELD_OWNER)) {
			sortField = "cvRequestorProfiles.firstName";
		}
		return new Sort.Order(BaseService.getSortDirection(direction), sortField);
	}

	@Override
	public List<ResponseHubAttachmentsDTO> convertEntityToRequestAttachmentDTOs(
			List<CvResponseHubAttachments> cvRequestAttachmentsList, final String lang) {
		List<ResponseHubAttachmentsDTO> requestAttachmentsDTOS = new ArrayList<>();
		cvRequestAttachmentsList.forEach(cv -> {
			ResponseHubAttachmentsDTO requestAttachmentsDTO = new ResponseHubAttachmentsDTO();
			requestAttachmentsDTO.setAttachmentId(cv.getAttachmentId());
			requestAttachmentsDTO.setFileName(cv.getFileName());
			requestAttachmentsDTO.setMimeType(cv.getMimeType());
			requestAttachmentsDTO.setEventId(cv.getEventId());
			requestAttachmentsDTO.setLastUpdateDate(cv.getLastUpdateDate().getTime());
			String jurisdiction;
			if ("en".equals(lang)) {
				jurisdiction = cv.getCvRequestors().getRequestorNameEng();
			} else {
				jurisdiction = cv.getCvRequestors().getRequestorNameFrc();
			}
			requestAttachmentsDTO.setRequestorProfileName(String.format("%s (%s %s)", jurisdiction,
					cv.getCvRequestorProfiles().getFirstName(), cv.getCvRequestorProfiles().getLastName()));
			requestAttachmentsDTO.setRequestorId(cv.getCvRequestors().getRequestorId());
			requestAttachmentsDTO.setRequestorProfileId(cv.getCvRequestorProfiles().getRequestorProfileId());
			requestAttachmentsDTOS.add(requestAttachmentsDTO);
		});
		return requestAttachmentsDTOS;
	}

	@Override
	public List<ResponseHubAttachmentsDTO> findAllResponseHubAttachments() {
		List<CvResponseHubAttachments> cvRequestAttachmentsList = iCvResponseHubAttachmentsRepository
				.findAllResponseHubAttachments();
		List<ResponseHubAttachmentsDTO> requestAttachmentsDTOList = cvRequestAttachmentsList.stream()
				.map(cvRequestAttachments -> {
					ResponseHubAttachmentsDTO requestAttachmentsDTO = new ResponseHubAttachmentsDTO();
					requestAttachmentsDTO.setAttachmentId(cvRequestAttachments.getAttachmentId());
					requestAttachmentsDTO.setEventId(cvRequestAttachments.getEventId());
					String fileName = cvRequestAttachments.getFileName();
					if (fileName != null && fileName.indexOf(".") > 0) {
						requestAttachmentsDTO.setFileName(fileName.substring(0, fileName.lastIndexOf(".")));
					} else {
						requestAttachmentsDTO.setFileName(fileName);
					}
					requestAttachmentsDTO.setMimeType(cvRequestAttachments.getMimeType());
					requestAttachmentsDTO.setLastUpdateDate(cvRequestAttachments.getLastUpdateDate().getTime());
					try {
						MimeType mimeType = allTypes.forName(cvRequestAttachments.getMimeType());
						requestAttachmentsDTO.setFileType(mimeType.getExtension().substring(1));
					} catch (Exception e) {
						requestAttachmentsDTO.setFileType(cvRequestAttachments.getMimeType());
					}

					return requestAttachmentsDTO;
				}).collect(Collectors.toList());

		return requestAttachmentsDTOList;
	}

	@Override
	public long countAll() {
		return iCvResponseHubAttachmentsRepository.count();
	}

	@Override
	public List<DocMgrFilesDTO> getEventFolderById(Long folderId) {
		return iCvResponseHubAttachmentsRepository.getEventFolder(folderId);
	}

	@Override
	public FileFolderRootDTO getFileFolders() {
		List<FileFolderStatDTO> folderSummary = iCvResponseHubAttachmentsRepository.getSummaryForEventFolder();
		List<CvDocFolders> folders = iCvDocFoldersRepository.findAllByOrderByDocmgrFolderIdAsc();
		FileFolderRootDTO root = new FileFolderRootDTO();
		root.setChildFolders(new ArrayList<>());
		folders.stream().filter(f -> f.getParentFolderId() == null && !isUnderRoot(root, f.getDocmgrFolderId()))
				.forEach(f -> {
					root.getChildFolders().add(createFolder(f, folderSummary));
					f.setProcessed(true);
				});
		folders.stream().filter(f -> f.getParentFolderId() != null && !f.isProcessed()).forEach(f -> {
			FileFolderDTO parent = null;
			for (FileFolderDTO folder : root.getChildFolders()) {
				parent = findParentInHierachy(folder, f.getParentFolderId());
				if (parent != null)
					break;
			}
			if (parent != null) {
				parent.getChildFolders().add(createFolder(f, folderSummary));
				f.setProcessed(true);
			}
		});
		folders.stream().filter(f -> f.getParentFolderId() != null && !f.isProcessed()).forEach(f -> {
			FileFolderDTO parent = null;
			for (FileFolderDTO folder : root.getChildFolders()) {
				parent = findParentInHierachy(folder, f.getParentFolderId());
				if (parent != null)
					break;
			}
			if (parent != null) {
				FileFolderDTO folder = createFolder(f, folderSummary);
				folder.setLeaf(true);
				parent.getChildFolders().add(folder);
				f.setProcessed(true);
			}
		});

		return root;
	}

	private boolean isUnderRoot(FileFolderRootDTO root, Long folderId) {
		return root.getChildFolders().stream().anyMatch(c -> c.getFolderId().equals(folderId));
	}

	private FileFolderDTO findParentInHierachy(FileFolderDTO fileFolderDTO, Long parentFolderId) {
		if (fileFolderDTO.getFolderId().equals(parentFolderId)) {
			return fileFolderDTO;
		} else {
			TreeSearch search = new TreeSearch(fileFolderDTO, parentFolderId);
			if (search.isFound()) {
				return search.getFolder();
			} else {
				return null;
			}
		}
	}

	private FileFolderDTO createFolder(CvDocFolders f, List<FileFolderStatDTO> folderSummary) {
		List<FileFolderStatDTO> result = folderSummary.stream()
				.filter(fs -> f.getDocmgrFolderId().equals(fs.getFolderId())).collect(Collectors.toList());
		FileFolderDTO folder = new FileFolderDTO();
		if (result.size() > 0) {
			folder.setFileNumber(result.get(0).getFileNumber());
		} else {
			folder.setFileNumber(0);
		}
		folder.setChildFolders(new ArrayList<>());
		folder.setFolderId(f.getDocmgrFolderId());
		folder.setFolderNameEn(f.getDocmgrFolderNameEng());
		folder.setFolderNameFr(f.getDocmgrFolderNameFrc());
		folder.setLastUpdateDate(f.getLastUpdateDate());
		folder.setEventTypeId(f.getCvEventTypes().getEventTypeId());
		folder.setParentFolderId(f.getParentFolderId());
		// folder.setRequestorId(f.getCvRequestors().getRequestorId());
		// folder.setRequestorProfileId(f.getCvRequestorProfiles().getRequestorProfileId());
		folder.setStatus(f.getStatus());
		return folder;
	}

	public FileFolderDetails getFileFolder(Long folderId, String lang) {

		Optional<CvDocFolders> folder = iCvDocFoldersRepository.findById(folderId);
		FileFolderDetails fileFolderDetails = new FileFolderDetails();
		if (folder.isPresent()) {
			fileFolderDetails.setEventTypeId(folder.get().getCvEventTypes().getEventTypeId());
			fileFolderDetails.setFiles(new ArrayList<>());
			fileFolderDetails.setFolderId(folderId);
			fileFolderDetails.setFolderNameEn(folder.get().getDocmgrFolderNameEng());
			fileFolderDetails.setFolderNameFr(folder.get().getDocmgrFolderNameFrc());
			fileFolderDetails.setLastUpdateDate(folder.get().getLastUpdateDate());
			fileFolderDetails.setParentFolderId(folder.get().getParentFolderId());
			fileFolderDetails.setStatus(folder.get().getStatus());
			List<CvResponseHubAttachments> files = iCvResponseHubAttachmentsRepository.findByEventId(folderId);
			files.forEach(f -> {
				FileDetails fileDetails = new FileDetails();
				fileDetails.setFileId(f.getAttachmentId());
				fileDetails.setFileName(f.getFileName());
				String jurisdiction;
				if ("en".equals(lang)) {
					jurisdiction = f.getCvRequestors().getRequestorNameEng();
				} else {
					jurisdiction = f.getCvRequestors().getRequestorNameFrc();
				}
				fileDetails.setOwner(String.format("%s (%s %s)", jurisdiction,
						f.getCvRequestorProfiles().getFirstName(), f.getCvRequestorProfiles().getLastName()));
				fileFolderDetails.getFiles().add(fileDetails);
			});
		}
		return fileFolderDetails;
	}

	@Transactional
	@Override
	public FileUploadResponse saveFile(Long folderId, Long requestorId, Long requestorProfileId, MultipartFile file)
			throws IOException {
		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(requestorId);
		String fileName = StringUtils.cleanPath(file.getOriginalFilename());
		CvResponseHubAttachments cvResponseHubAttachments = new CvResponseHubAttachments();

		cvResponseHubAttachments.setCvRequestors(cvRequestors);
		cvResponseHubAttachments.setEventId(folderId);
		cvResponseHubAttachments.setFileName(fileName);
		cvResponseHubAttachments.setMimeType(file.getContentType());
		cvResponseHubAttachments.setFileSize(file.getSize());
		cvResponseHubAttachments.setFileContent(file.getBytes());
		CvRequestorProfiles cvRequestorProfile = iCvRequestorProfilesRepository.findById(requestorProfileId)
				.orElse(null);
		cvResponseHubAttachments.setCvRequestorProfiles(cvRequestorProfile);
		cvResponseHubAttachments = iCvResponseHubAttachmentsRepository.save(cvResponseHubAttachments);
		return FileUploadResponse.builder().id(cvResponseHubAttachments.getAttachmentId())
				.fileName(cvResponseHubAttachments.getFileName()).saved(true)
				.requestorEn(cvResponseHubAttachments.getCvRequestors().getRequestorNameEng())
				.requestorFr(cvResponseHubAttachments.getCvRequestors().getRequestorNameFrc()).build();
	}

	@Override
	public Optional<CvResponseHubAttachments> findRequestorFileById(Long requestorFileId) {
		return iCvResponseHubAttachmentsRepository.findById(requestorFileId);
	}
}
