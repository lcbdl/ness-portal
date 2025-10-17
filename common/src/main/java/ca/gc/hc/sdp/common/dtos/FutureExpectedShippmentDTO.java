package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class FutureExpectedShippmentDTO extends DashboardCommonDTO {

	private String supplier;
	private String shipmentStatus;
	private String rowUId;
	private String shippedDate;
	private String expUnits;
	private String estPallets;
}
