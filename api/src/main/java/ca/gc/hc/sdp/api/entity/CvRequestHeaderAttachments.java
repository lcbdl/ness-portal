package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;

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

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

import lombok.Data;

//import org.hibernate.envers.Audited;

@Data
@Entity
@Table(name = "CV_REQUEST_HEADER_ATTACHMENTS")
@Audited
@AuditTable(value = "CV_REQUEST_HEADER_ATTACHMENTS_AUD")
public class CvRequestHeaderAttachments implements Serializable {

	private static final long serialVersionUID = 4636533473821016467L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_REQUEST_HEADER_ATTACHMENTS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_REQUEST_HEADER_ATTACHMENTS_S", sequenceName = "CV_REQUEST_HEADER_ATTACHMENTS_SEQ")
	@Column(name = "REQUEST_HEADER_ATTACHMENT_ID", nullable = false, precision = 0)
	private Long requestHeaderAttachmentId;

	@ManyToOne
	@JoinColumn(name = "REQUEST_HEADER_ID", referencedColumnName = "REQUEST_HEADER_ID")
	private CvRequestHeaders cvRequestHeaders;

	@Lob
	@Column(name = "REQUEST_HEADER_ATTACHMENT")
	@NotAudited
	private byte[] requestHeaderAttachment;

	@Basic
	@Column(name = "MIME_TYPE", nullable = true, length = 200)
	private String mimeType;

	@Basic
	@Column(name = "CHARACTER_SET", nullable = true, length = 200)
	private String characterSet;

	@Basic
	// @Audited
	@Column(name = "FILE_NAME", nullable = true, length = 1000)
	private String fileName;

	@Basic
	@Column(name = "NOTES", nullable = true, length = 4000)
	private String notes;

	public CvRequestHeaderAttachments(Long requestHeaderAttachmentId, String mimeType, String characterSet,
			String fileName) {
		super();
		this.requestHeaderAttachmentId = requestHeaderAttachmentId;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
	}

	public CvRequestHeaderAttachments() {
		super();
	}

}
