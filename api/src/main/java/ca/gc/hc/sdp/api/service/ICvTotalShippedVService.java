package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvTotalShippedV;
import ca.gc.hc.sdp.common.dtos.TotalShippedDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedTableDTO;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ICvTotalShippedVService {

	ArrayList<CvTotalShippedV> findAllTotalShippedByRequestorId(Long requestorId);

	ResponseEntity<?> getTotalShippedResponse(ArrayList<CvTotalShippedV> cvTotalShippedVS, String ftpDescription,
			String language);

	ArrayList<TotalShippedTableDTO> convertEntityToTotalShippedTableDTOs(ArrayList<CvTotalShippedV> cvTotalShippedVS,
			String language);

	TotalShippedDTO convertEntityToTotalShippedDTO(ArrayList<CvTotalShippedV> cvTotalShippedVS, String ftpDescription,
			String language);

	Page<CvTotalShippedV> findAllTotalShippedByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language);

	TotalShippedFieldsDTO findDistinctProductTypeByRequestorId(Long requestorId, String language);
}
