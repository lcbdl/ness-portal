package ca.gc.hc.sdp.common.dtos;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class FileUploadResponse {

	private Long id;
	private String fileName;
	private boolean saved;
	private String message;
	private String requestorEn;
	private String requestorFr;
	private String descriptionEn;
	private String descriptionFr;
	private String labelEn;
	private String labelFr;
	private String fileType;
}
