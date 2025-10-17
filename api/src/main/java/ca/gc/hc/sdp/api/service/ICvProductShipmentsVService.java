package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;
import java.util.ArrayList;
import java.util.Date;
import java.util.Map;
import java.util.Optional;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;

public interface ICvProductShipmentsVService {

	ArrayList<CvProductShipmentsV> findAllProductShipmentByRequestorId(Long requestorId);

	ResponseEntity<?> getProductShipmentResponse(ArrayList<CvProductShipmentsV> cvProductShipmentsVS, String language);

	ArrayList<ProductShipmentDTO> convertEntityToProductShipmentDTOs(
			ArrayList<CvProductShipmentsV> cvProductShipmentsVS, String language);

	Page<CvProductShipmentsV> findAllProductShipmentByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Date startDate, Date endDate, Boolean findAll, Map<String, String> requestParams,
			String language);

	ProductShipmentFieldsDTO findDistinctFieldsByRequestorId(Long requestorId, Map<String, String> requestParams,
			String language);

	long countAllByRequestorId(Long requestorId);
}
