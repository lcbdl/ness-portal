package ca.gc.hc.sdp.api.service;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import ca.gc.hc.sdp.api.entity.CvDocFolders;
import ca.gc.hc.sdp.api.entity.CvEventTypes;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvDocFoldersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;

@Service
public class CvDocFolderService extends BaseService implements ICvDocFolderService {

	@Autowired
	ICvDocFoldersRepository iCvDocFoldersRepository;

	@Autowired
	ICvRequestorsRepository iCvRequestorsRepository;

	@Autowired
	ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	@Override
	@Transactional
	public CvDocFolders save(Long requestorId, DocMgrFoldersDTO docMgrFoldersDTO) throws ParseException {
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		CvDocFolders cvDocFolder = new CvDocFolders();
		cvDocFolder.setParentFolderId(docMgrFoldersDTO.getParentFolderId());
		cvDocFolder.setDocmgrFolderNameEng(docMgrFoldersDTO.getFolderNameEng());
		cvDocFolder.setDocmgrFolderNameFrc(docMgrFoldersDTO.getFolderNameFrc());
		cvDocFolder.setStatus(docMgrFoldersDTO.getStatus());
		cvDocFolder.setCvRequestors(cvRequestors);
		cvDocFolder = iCvDocFoldersRepository.save(cvDocFolder);
		return cvDocFolder;
	}

	@Override
	@Transactional
	public CvDocFolders save(Long requestorId, Long requestorProfileId, DocMgrFoldersDTO docMgrFoldersDTO)
			throws ParseException {
		CvDocFolders cvDocFolder = new CvDocFolders();
		CvEventTypes eventType = new CvEventTypes(docMgrFoldersDTO.getEventType());
		cvDocFolder.setDocmgrFolderNameEng(docMgrFoldersDTO.getFolderNameEng());
		cvDocFolder.setDocmgrFolderNameFrc(docMgrFoldersDTO.getFolderNameFrc());
		cvDocFolder.setStatus(docMgrFoldersDTO.getStatus());
		cvDocFolder.setCvEventTypes(eventType);
		CvRequestors cvRequestors = new CvRequestors(requestorId);
		cvDocFolder.setCvRequestors(cvRequestors);
		CvRequestorProfiles cvRequestorProfiles = iCvRequestorProfilesRepository.findById(requestorProfileId).get();
		cvDocFolder.setCvRequestorProfiles(cvRequestorProfiles);
		cvDocFolder.setParentFolderId(
				docMgrFoldersDTO.getParentFolderId() == null || docMgrFoldersDTO.getParentFolderId().equals(0l)
						? null
						: docMgrFoldersDTO.getParentFolderId());
		cvDocFolder = iCvDocFoldersRepository.save(cvDocFolder);
		return cvDocFolder;
	}

	@Override
	@Transactional
	public int updateStatusByIds(Integer status, List<Long> eventIds) {
		List<CvDocFolders> events = iCvDocFoldersRepository.findAllById(eventIds);
		events.stream().forEach(event -> {
			event.setStatus(status);
		});
		return events.size();
	}

	@Override
	@Transactional
	public List<DocMgrFoldersDTO> getAllByStatus(int[] status) {
		List<DocMgrFoldersDTO> docMgrFoldersDTOs = new ArrayList<DocMgrFoldersDTO>();
		List<CvDocFolders> cvDocFolders = iCvDocFoldersRepository.findAllByStatus(status);
		cvDocFolders.stream().forEach(elem -> docMgrFoldersDTOs.add(convert(elem)));
		return docMgrFoldersDTOs;
	}

	private DocMgrFoldersDTO convert(CvDocFolders cvDocFolder) {
		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderId(cvDocFolder.getDocmgrFolderId());
		docMgrFoldersDTO.setFolderNameEng(cvDocFolder.getDocmgrFolderNameEng());
		docMgrFoldersDTO.setFolderNameFrc(cvDocFolder.getDocmgrFolderNameFrc());
		docMgrFoldersDTO.setStatus(cvDocFolder.getStatus());
		docMgrFoldersDTO.setCreationDate(cvDocFolder.getCreationDate());
		docMgrFoldersDTO.setLocale(cvDocFolder.getLocale());
		if (cvDocFolder.getCvEventTypes() != null) {
			byte[] eventIcon = cvDocFolder.getCvEventTypes().getEventIcon();
			if (eventIcon != null && eventIcon.length > 0)
				docMgrFoldersDTO.setEventIcon(new String(eventIcon));
			else
				docMgrFoldersDTO.setEventIcon(null);
		}
		return docMgrFoldersDTO;
	}

	@Override
	public void delete(Long folderId) {
		iCvDocFoldersRepository.deleteById(folderId);
	}
}
