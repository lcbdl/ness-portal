package ca.gc.hc.sdp.api.entity;

import java.util.Date;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.Lob;
import javax.persistence.ManyToOne;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "WMS_DELIVERY_SITE_ATTACHMENTS")
public class WmsDeliverySiteAttachment {

	// Do NOT delete this constructor, it is used by the query of
	// IWmsDeliverySiteAttachmentRepository.findByDeliverySiteIdWithoutAttachment
	public WmsDeliverySiteAttachment(Long attachmentId, String mimeType, String characterSet, String fileName,
			Long fileSize, String notes, Date creationDate, String createdBy, Date lastUpdateDate,
			String lastUpdatedBy) {
		this.attachmentId = attachmentId;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
		this.fileSize = fileSize;
		this.notes = notes;
		this.creationDate = creationDate;
		this.createdBy = createdBy;
		this.lastUpdateDate = lastUpdateDate;
		this.lastUpdatedBy = lastUpdatedBy;
	}

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "DELIVERY_SITE_ATTACHMENT_ID")
	private Long attachmentId;

	@Lob
	@Basic(fetch = FetchType.EAGER)
	@Column(name = "DELIVERY_SITE_ATTACHMENT")
	private byte[] fileContent;

	@Column(name = "MIME_TYPE")
	private String mimeType;

	@Column(name = "CHARACTER_SET")
	private String characterSet;

	@Column(name = "FILE_NAME")
	private String fileName;

	@Column(name = "FILE_SIZE", nullable = true)
	private Long fileSize;

	@Column(name = "NOTES")
	private String notes;

	@Column(name = "CREATION_DATE")
	private Date creationDate;

	@Column(name = "CREATED_BY")
	private String createdBy;

	@Column(name = "LAST_UPDATE_DATE")
	private Date lastUpdateDate;

	@Column(name = "LAST_UPDATED_BY")
	private String lastUpdatedBy;

	@ManyToOne
	@JoinColumn(name = "DELIVERY_SITE_ID", referencedColumnName = "DELIVERY_SITE_ID")
	private WmsDeliverySite deliverySite;
}