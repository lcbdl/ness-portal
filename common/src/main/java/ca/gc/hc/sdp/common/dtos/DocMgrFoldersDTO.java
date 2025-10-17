package ca.gc.hc.sdp.common.dtos;

import java.util.Date;

import lombok.Data;

@Data
public class DocMgrFoldersDTO {

	private Long folderId;
	private Long parentFolderId;
	private String folderNameEng;
	private String folderNameFrc;
	private Integer status;
	private Date creationDate;
	private Long eventType;
	private String eventIcon;
	private String locale;
}
