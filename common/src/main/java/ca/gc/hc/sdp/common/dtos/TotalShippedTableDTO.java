package ca.gc.hc.sdp.common.dtos;

import java.math.BigDecimal;

import lombok.Data;

@Data
public class TotalShippedTableDTO extends DashboardCommonDTO {

	private String bp;

	private String rfa;

	private BigDecimal donation;

}
