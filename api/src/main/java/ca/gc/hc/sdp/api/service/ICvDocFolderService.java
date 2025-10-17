package ca.gc.hc.sdp.api.service;

import java.text.ParseException;
import java.util.List;

import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvDocFolders;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;

@Service
public interface ICvDocFolderService {

	CvDocFolders save(Long requestorId, DocMgrFoldersDTO docMgrFoldersDTO) throws ParseException;

	CvDocFolders save(Long requestorId, Long requestorProfileId, DocMgrFoldersDTO docMgrFoldersDTO)
			throws ParseException;

	List<DocMgrFoldersDTO> getAllByStatus(int[] status) throws ParseException;

	int updateStatusByIds(Integer status, List<Long> eventIds) throws ParseException;

	void delete(Long folderId);

}
