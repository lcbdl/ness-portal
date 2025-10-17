package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class StopShipRequestsDTO extends DashboardCommonDTO {

	private String requestStatus;
	private String submissionNumber;
	private String supplier;
	private String submissionDate;
	private String submittedBy;
	private String cancellationDate;

}
