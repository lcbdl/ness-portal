package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;
import java.util.ArrayList;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ICvFutureShipmentsVService {

	ArrayList<CvFutureShipmentsV> findAllFutureShipmentsByRequestorId(Long requestorId);

	ResponseEntity<?> getFutureShipmentsResponse(ArrayList<CvFutureShipmentsV> cvFutureShipmentsVS, String language);

	ArrayList<FutureExpectedShippmentDTO> convertEntityToCvFutureShipmentsDTOs(
			ArrayList<CvFutureShipmentsV> cvFutureShipmentsVS, String language);

	Page<CvFutureShipmentsV> findAllFutureShipmentsByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language);

	public FutureExpectedShippmentFieldsDTO findDistinctFields(Long requestorId, Map<String, String> requestParams,
			String language);

	long countAllByRequestorId(Long requestorId);
}
