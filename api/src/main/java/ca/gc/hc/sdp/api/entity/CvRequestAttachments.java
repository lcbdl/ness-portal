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
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;
import lombok.Data;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

@Data
@Entity
@Table(name = "CV_REQUEST_ATTACHMENTS")
@Audited
@AuditTable(value = "CV_REQUEST_ATTACHMENTS_AUD")
public class CvRequestAttachments implements Serializable {

	private static final long serialVersionUID = 4636533473821016466L;
	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_REQUEST_ATTACHMENTS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_REQUEST_ATTACHMENTS_S", sequenceName = "CV_REQUEST_ATTACHMENTS_SEQ")
	@Column(name = "REQUEST_ATTACHMENT_ID", nullable = false, precision = 0)
	private Long requestAttachmentId;

	/*
	 * @Basic
	 * 
	 * @Column(name = "REQUEST_ID", nullable = false, precision = 0) private Long
	 * requestId;
	 */

	@ManyToOne
	@JoinColumn(name = "REQUEST_ID", referencedColumnName = "REQUEST_ID")
	private CvRequests cvRequests;

	@Lob
	@Column(name = "REQUEST_ATTACHMENT")
	@NotAudited
	private byte[] requestAttachment;

	@Basic
	@Column(name = "FILE_SIZE", nullable = true)
	private Long fileSize;

	@Basic
	@Column(name = "MIME_TYPE", nullable = true, length = 200)
	private String mimeType;

	@Basic
	@Column(name = "CHARACTER_SET", nullable = true, length = 200)
	private String characterSet;

	@Basic
	@Column(name = "FILE_NAME", nullable = true, length = 2000)
	private String fileName;

	@Basic
	@Column(name = "LAST_UPDATE_DATE", nullable = true)
	@NotAudited
	private Date lastUpdateDate;

	public CvRequestAttachments(Long requestAttachmentId, String mimeType, String characterSet, String fileName,
			Date lastUpdateDate) {
		super();
		this.requestAttachmentId = requestAttachmentId;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
		this.lastUpdateDate = lastUpdateDate;
	}

	public CvRequestAttachments() {
		super();
	}

}
