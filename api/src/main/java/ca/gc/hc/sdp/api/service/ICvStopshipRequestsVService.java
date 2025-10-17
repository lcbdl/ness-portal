package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ICvStopshipRequestsVService {

	ArrayList<CvStopshipRequestsV> findAllStopshipRequestsByRequestorId(Long requestorId);

	ResponseEntity<?> getStopshipRequestsResponse(ArrayList<CvStopshipRequestsV> cvStopshipRequestsVS, String language);

	ArrayList<StopShipRequestsDTO> convertEntityToStopshipRequestsDTOs(
			ArrayList<CvStopshipRequestsV> cvStopshipRequestsVS, String language);

	Page<CvStopshipRequestsV> findAllStopshipRequestsByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Date startDate, Date endDate, Boolean findAll, Map<String, String> requestParams,
			String language);

	public StopShipmentsFieldsDTO findDistinctFields(Long requestorId, Map<String, String> requestParams,
			String language);

	long countAllByRequestorId(Long requestorId);
}
