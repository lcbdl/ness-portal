package ca.gc.hc.sdp.common.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class RequestorsDTO {

	private String requestorId;
	private String requestorName;
	private String shortName;

}
