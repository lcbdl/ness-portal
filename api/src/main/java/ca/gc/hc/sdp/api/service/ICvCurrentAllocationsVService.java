package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsDTO;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ICvCurrentAllocationsVService {

	ArrayList<CvCurrentAllocationsV> findAllCurrentAllocationsByRequestorId();

	ResponseEntity<?> getCurrentAllocationsResponse(ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsVS,
			String language);

	ArrayList<CurrentAllocationsDTO> convertEntityToCurrentAllocationsDTOs(
			ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsVS, String language);

	Page<CvCurrentAllocationsV> findAllCurrentAllocationsByRequestorId(int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language);

	CurrentAllocationsFieldsDTO findDistinctFields(Map<String, String> requestParams, String language);

	MasterListAttachmentsDTO getAttachment(Long attachmentId, String language);

	long countAll();
}
