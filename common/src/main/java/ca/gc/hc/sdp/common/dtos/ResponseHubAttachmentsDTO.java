package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class ResponseHubAttachmentsDTO {

	private Long attachmentId;
	private String mimeType;
	private String fileName;
	private Long lastUpdateDate;
	private String fileType;
	private Long fileSize;
	private Long eventId;
	private Long requestorProfileId;
	private String modified;
	private String requestorProfileName;
	private Long requestorId;
	private String fileContent;
}
