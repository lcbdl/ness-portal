package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.ColumnResult;
import javax.persistence.ConstructorResult;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.NamedNativeQueries;
import javax.persistence.NamedNativeQuery;
import javax.persistence.SequenceGenerator;
import javax.persistence.SqlResultSetMapping;
import javax.persistence.Table;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;
import org.hibernate.envers.RelationTargetAuditMode;

import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import lombok.Data;

@Data
@Entity
@Table(name = "CV_RESPONSE_HUB_ATTACHMENTS")
@Audited
@AuditTable(value = "CV_RESPONSE_HUB_ATTACHMENTS_AUD")
@NamedNativeQueries({
		@NamedNativeQuery(name = "querySummaryFieldsForEventFolder", query = "SELECT ra.DOCMGR_FOLDER_ID AS event_id, count(*) AS count, max(ra.LAST_UPDATE_DATE) AS max_last_update_date, "
				+ "SUM(NVL(ra.FILE_SIZE, 0)) AS sum_file_size FROM PHAC_SMS.CV_RESPONSE_HUB_ATTACHMENTS ra "
				+ "WHERE ra.DOCMGR_FOLDER_ID IS NOT NULL GROUP BY ra.DOCMGR_FOLDER_ID", resultSetMapping = "DocMgrFilesDtoMapping"),
		@NamedNativeQuery(name = "querySummaryFieldForEventFolderByFolderId", query = "SELECT ra.DOCMGR_FOLDER_ID AS event_id, count(*) AS count, max(ra.LAST_UPDATE_DATE) AS max_last_update_date, "
				+ "SUM(NVL(ra.FILE_SIZE, 0)) AS sum_file_size FROM PHAC_SMS.CV_RESPONSE_HUB_ATTACHMENTS ra "
				+ "WHERE ra.DOCMGR_FOLDER_ID = :folderId GROUP BY ra.DOCMGR_FOLDER_ID", resultSetMapping = "DocMgrFilesDtoMapping")})
@SqlResultSetMapping(name = "DocMgrFilesDtoMapping", classes = @ConstructorResult(targetClass = DocMgrFilesDTO.class, columns = {
		@ColumnResult(name = "event_id", type = Long.class), @ColumnResult(name = "count", type = Long.class),
		@ColumnResult(name = "max_last_update_date", type = Date.class),
		@ColumnResult(name = "sum_file_size", type = Long.class)}))
public class CvResponseHubAttachments implements Serializable {

	private static final long serialVersionUID = 4636533473821016477L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_RESPONSE_HUB_ATTACHMENTS_SEQ")
	@SequenceGenerator(name = "CV_RESPONSE_HUB_ATTACHMENTS_SEQ", sequenceName = "CV_RESPONSE_HUB_ATTACHMENTS_SEQ", allocationSize = 1)
	@Column(name = "ATTACHMENT_ID", nullable = false, precision = 0)
	private Long attachmentId;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "REQUESTOR_PROFILE_ID", referencedColumnName = "REQUESTOR_PROFILE_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestorProfiles cvRequestorProfiles;

	@ManyToOne(fetch = FetchType.EAGER)
	@JoinColumn(name = "REQUESTOR_ID", referencedColumnName = "REQUESTOR_ID")
	@Audited(targetAuditMode = RelationTargetAuditMode.NOT_AUDITED)
	private CvRequestors cvRequestors;

	@Basic
	@Column(name = "DOCMGR_FOLDER_ID", nullable = false, precision = 0)
	private Long eventId;

	@Lob
	@Column(name = "FILE_CONTENT")
	private byte[] fileContent;

	@Basic
	@Column(name = "FILE_SIZE", nullable = true)
	private Long fileSize;

	@Basic
	@Column(name = "MIME_TYPE", nullable = true, length = 256)
	private String mimeType;

	@Basic
	@Column(name = "CHARACTER_SET", nullable = true, length = 256)
	private String characterSet;

	@Basic
	@Column(name = "FILE_NAME", nullable = true, length = 1024)
	private String fileName;

	@Basic
	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	@NotAudited
	private Date lastUpdateDate;

	public CvResponseHubAttachments(Long attachmentId, String mimeType, String characterSet, String fileName,
			Date lastUpdateDate) {
		super();
		this.attachmentId = attachmentId;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
		this.lastUpdateDate = lastUpdateDate;
	}

	public CvResponseHubAttachments(Long attachmentId, String mimeType, String characterSet, String fileName,
			Date lastUpdateDate, Long eventId) {
		super();
		this.attachmentId = attachmentId;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
		this.lastUpdateDate = lastUpdateDate;
		this.eventId = eventId;
	}

	public CvResponseHubAttachments() {
		super();
	}

}
