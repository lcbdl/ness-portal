package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class RFASubmissionResponseDTO {
	private Long confirmationId;
	public RFASubmissionResponseDTO() {

	}
	public RFASubmissionResponseDTO(RFAResponseDTO rfaResponseDTO) {
		this.confirmationId = rfaResponseDTO.getRequestHeaderId();
	}
}
