package ca.gc.hc.sdp.common.dtos;

import lombok.Builder;
import lombok.Data;

@Data
@Builder
public class RequestorFileDTO {
	Long fileFolderId;
	Long requestorFileId;
	String fileName;
	String mimeType;
	String fileContent;
	Long requestorId;
	String fileType;
	String descriptionEn;
	String descriptionFr;
	String labelEn;
	String labelFr;
}
