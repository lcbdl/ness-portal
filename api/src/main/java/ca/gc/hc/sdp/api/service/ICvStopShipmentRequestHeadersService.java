package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import java.util.ArrayList;
import org.springframework.http.ResponseEntity;

public interface ICvStopShipmentRequestHeadersService {

	CvStopShipmentRequestHeaders convertDTOtoRequestHeaderEntity(RequestHeaderDTO requestHeaderDTO);

	CvStopShipmentRequestHeaders save(CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders);

	ResponseEntity<?> getRequestorDetailsResponse(CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders,
			String language);

	ArrayList<CvStopShipmentRequestHeaders> findAllRequestsForUser(Long userProfileId);
}
