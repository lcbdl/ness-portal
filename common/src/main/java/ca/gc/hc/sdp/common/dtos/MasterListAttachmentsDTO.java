package ca.gc.hc.sdp.common.dtos;

import lombok.Data;
import java.math.BigDecimal;

@Data
public class MasterListAttachmentsDTO {

	private Long attachmentId;
	private String fileType;
	private BigDecimal fileSize;
	private String mimeType;
	private String fileName;
	private String label;
	private String description;
	private String attachmentFile;

}
