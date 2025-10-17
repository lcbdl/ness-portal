package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class StopShipmentRequestStatusDTO {

	private String statusId;
	private String requestor; // person who changed the status
	private String requestDate;

}
