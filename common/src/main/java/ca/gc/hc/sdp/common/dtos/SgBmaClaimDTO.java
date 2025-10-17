package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class SgBmaClaimDTO {
	private String expiryDateStamp;
	private String outOfBandMethodCode = "EMAIL";

}
