package ca.gc.hc.sdp.common.dtos;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class ScanResultDTO {
	private String filename;
	private String sha256;
	private String details;
	private String status;
	private Boolean clean;
	private BigDecimal time;
	private String uuid;
}
