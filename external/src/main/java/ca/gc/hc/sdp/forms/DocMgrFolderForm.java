package ca.gc.hc.sdp.forms;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

import ca.gc.hc.sdp.validator.XssConstraint;

public class DocMgrFolderForm {

	private Long folderId;

	@NotNull(message = "error.msg.eventName.NotNull")
	@NotBlank(message = "error.msg.eventName.NotBlank")
	@Size(min = 1, max = 100, message = "error.msg.eventName.Size")
	@XssConstraint(message = "error.msg.xss")
	private String folderNameEng;

	@NotNull(message = "error.msg.eventName.NotNull")
	@NotBlank(message = "error.msg.eventName.NotBlank")
	@Size(min = 1, max = 100, message = "error.msg.eventName.Size")
	@XssConstraint(message = "error.msg.xss")
	private String folderNameFrc;

	@NotNull(message = "error.msg.eventStatus.NotNull")
	private Integer status;

	@NotNull(message = "error.msg.eventType.NotNull")
	private Long eventType;

	public Long getFolderId() {
		return folderId;
	}

	public void setFolderId(Long folderId) {
		this.folderId = folderId;
	}

	public String getFolderNameEng() {
		return folderNameEng;
	}

	public void setFolderNameEng(String folderNameEng) {
		this.folderNameEng = folderNameEng.trim();
	}

	public String getFolderNameFrc() {
		return folderNameFrc;
	}

	public void setFolderNameFrc(String folderNameFrc) {
		this.folderNameFrc = folderNameFrc.trim();
	}

	public Integer getStatus() {
		return status;
	}

	public void setStatus(Integer status) {
		this.status = status;
	}

	public Long getEventType() {
		return eventType;
	}

	public void setEventType(Long eventType) {
		this.eventType = eventType;
	}
}
