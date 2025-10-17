package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

import java.util.List;

@Data
public class RFAResponseDTO {
	private Long requestHeaderId;
	private List<Long> requestIds;
}
