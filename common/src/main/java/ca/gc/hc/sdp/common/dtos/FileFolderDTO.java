package ca.gc.hc.sdp.common.dtos;

import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileFolderDTO {

	private Long folderId;
	private Long parentFolderId;
	private String folderNameEn;
	private String folderNameFr;
	private Long eventTypeId;
	private Date lastUpdateDate;
	private Long requestorId;
	private Long requestorProfileId;
	private Integer status;
	private List<FileFolderDTO> childFolders;
	private Integer fileNumber;
	private boolean leaf;
}