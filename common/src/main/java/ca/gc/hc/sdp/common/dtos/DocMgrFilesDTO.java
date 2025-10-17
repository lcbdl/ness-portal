package ca.gc.hc.sdp.common.dtos;

import java.util.Date;

import lombok.AccessLevel;
import lombok.AllArgsConstructor;
import lombok.Data;

@AllArgsConstructor(access = AccessLevel.PUBLIC)
@Data
public class DocMgrFilesDTO {

	private Long folderId;
	private Long totalCount;
	private Date lastUpdateDate;
	private Long totalFileSize;

	public DocMgrFilesDTO() {
	}

	public DocMgrFilesDTO(Long folderId, Long totalCount) {
		this.folderId = folderId;
		this.totalCount = totalCount;
	}

}