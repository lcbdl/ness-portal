package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class RequestHeaderDTO {

	private String requestorId;
	private String requestorProfileId;
	private String contactName;
	private List<RequestDetailsDTO> requestDetailsDTOs;

}
