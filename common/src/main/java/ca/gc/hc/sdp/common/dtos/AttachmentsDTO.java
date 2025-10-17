package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class AttachmentsDTO {

	private Long attachmentId;
	private String mimeType;
	private String fileName;

}
