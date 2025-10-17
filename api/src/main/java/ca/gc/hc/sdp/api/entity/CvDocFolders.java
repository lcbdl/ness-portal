package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import javax.persistence.Transient;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_DOCMGR_FOLDERS")
@Audited
@AuditTable(value = "CV_DOCMGR_FOLDERS_AUD")
public class CvDocFolders implements Serializable {

	private static final long serialVersionUID = 4636533473831016466L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_DOCMGR_FOLDERS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_DOCMGR_FOLDERS_S", sequenceName = "hibernate_seq")
	@Column(name = "DOCMGR_FOLDER_ID", nullable = false, precision = 0)
	private Long docmgrFolderId;

	@Basic
	@Column(name = "PARENT_FOLDER_ID", nullable = true)
	@NotAudited
	private Long parentFolderId;

	@Basic
	@Column(name = "DOCMGR_FOLDER_NAME_ENG", nullable = false, length = 200)
	private String docmgrFolderNameEng;

	@Basic
	@Column(name = "DOCMGR_FOLDER_NAME_FRC", nullable = true, length = 500)
	private String docmgrFolderNameFrc;

	@Basic
	@Column(name = "STATUS", nullable = false)
	private Integer status;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestors cvRequestors;

	@ManyToOne
	@JoinColumn(name = "EVENT_TYPE_ID", referencedColumnName = "EVENT_TYPE_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvEventTypes cvEventTypes;

	@ManyToOne
	@JoinColumn(name = "REQUESTOR_PROFILE_ID", referencedColumnName = "REQUESTOR_PROFILE_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestorProfiles cvRequestorProfiles;

	@Basic
	@Column(name = "CREATION_DATE", nullable = true)
	@NotAudited
	private Date creationDate;

	@Basic
	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	@NotAudited
	private Date lastUpdateDate;

	@Basic
	@Column(name = "LOCALE", nullable = true)
	@NotAudited
	private String locale;

	@Transient
	@NotAudited
	private boolean processed;

	public CvDocFolders(Long docmgrFolderId, String docmgrFolderNameEng, String docmgrFolderNameFrc, Integer status,
			Date creationDate, Date lastUpdateDate) {
		super();
		this.docmgrFolderId = docmgrFolderId;
		this.docmgrFolderNameEng = docmgrFolderNameEng;
		this.docmgrFolderNameFrc = docmgrFolderNameFrc;
		this.status = status;
		this.creationDate = creationDate;
		this.lastUpdateDate = lastUpdateDate;
	}

	public CvDocFolders(Long docmgrFolderId, String docmgrFolderNameEng, String docmgrFolderNameFrc, Integer status,
			Date creationDate, Date lastUpdateDate, CvEventTypes cvEventTypes) {
		super();
		this.docmgrFolderId = docmgrFolderId;
		this.docmgrFolderNameEng = docmgrFolderNameEng;
		this.docmgrFolderNameFrc = docmgrFolderNameFrc;
		this.status = status;
		this.creationDate = creationDate;
		this.lastUpdateDate = lastUpdateDate;
		this.cvEventTypes = cvEventTypes;
	}

	public CvDocFolders() {
		super();
	}

}
