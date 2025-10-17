package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class RequestAttachmentsDTO {

	private Long attachmentId;
	private String mimeType;
	private String fileName;
	private Long lastUpdateDate;
	private String requestAttachment;
	private String fileType;
	private Long fileSize;
	private Long requestorId;
	private String modified;
	private String requestorName;
}
