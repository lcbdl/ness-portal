package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;
import java.util.ArrayList;
import java.util.List;

public interface ICvStopshipRequestDetailsService {

	List<CvStopshipRequestDetails> convertDTOtoRequestDetailsEntityList(RequestDetailsDTO requestDetailsDTO);

	ArrayList<StopShipmentRequestDTO> convertEntityToStopShipmentRequestDTOs(
			CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders, String language);

	ArrayList<CvStopshipRequestDetails> findAllRequestsForUser(Long userProfileId);

	ArrayList<CvStopshipRequestDetails> findAllRequestsForUserandStatus(Long userProfileId, Long statusId);

	ArrayList<StopShipmentRequestDTO> convertEntityToStopShipmentRequestDTOs(
			List<CvStopshipRequestDetails> cvStopshipRequestDetailsList, Long requestorProfileId, String language);
}
