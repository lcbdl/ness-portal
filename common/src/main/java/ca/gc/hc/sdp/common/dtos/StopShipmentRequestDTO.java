package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class StopShipmentRequestDTO {

	private String requestorId; // FPT id
	private String requestorProfileId; // user id

	private String requestHeaderId;
	private String requestHeaderNumber;
	private String requestDetailId;

	private String productType;
	private String productCategory;
	private String size;
	private String quality;
	private String attribute;
	private String manufacturer;
	private String modelNumber;

	private String statusId; // latest status id
	private List<StopShipmentRequestStatusDTO> StatusLog;

}
