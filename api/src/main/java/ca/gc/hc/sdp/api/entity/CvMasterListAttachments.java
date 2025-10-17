package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Lob;
import javax.persistence.Table;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;

import java.math.BigDecimal;

@Data
@Entity
@Table(name = "CV_MASTER_LIST_ATTACHMENTS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
@NoArgsConstructor
public class CvMasterListAttachments implements Serializable {

	private static final long serialVersionUID = 3970062933396155181L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ATTACHMENT_ID", nullable = false, precision = 0)
	private Long attachmentId;

	@Basic
	@Column(name = "MASTER_LIST_ID", nullable = false, precision = 0)
	private Long masterListId;

	@Basic
	@Column(name = "FILE_TYPE", nullable = true, length = 250)
	private String fileType;

	@Lob
	@Column(name = "ATTACHMENT_FILE")
	private byte[] attachmentFile;

	@Basic
	@Column(name = "FILE_SIZE", nullable = true)
	private BigDecimal fileSize;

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
	@Column(name = "LABEL_ENG", nullable = true, length = 1000)
	private String labelEng;

	@Basic
	@Column(name = "LABEL_FRC", nullable = true, length = 1000)
	private String labelFrc;

	@Basic
	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 4000)
	private String descriptionEng;

	@Basic
	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 4000)
	private String descriptionFrc;

	public CvMasterListAttachments(Long attachmentId, Long masterListId, String fileType, BigDecimal fileSize,
			String mimeType, String characterSet, String fileName, String labelEng, String labelFrc,
			String descriptionEng, String descriptionFrc) {
		super();
		this.attachmentId = attachmentId;
		this.masterListId = masterListId;
		this.fileType = fileType;
		this.fileSize = fileSize;
		this.mimeType = mimeType;
		this.characterSet = characterSet;
		this.fileName = fileName;
		this.labelEng = labelEng;
		this.labelFrc = labelFrc;
		this.descriptionEng = descriptionEng;
		this.descriptionFrc = descriptionFrc;
	}

}
