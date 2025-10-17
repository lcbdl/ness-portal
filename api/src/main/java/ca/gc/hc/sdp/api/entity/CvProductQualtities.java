package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Data
@Entity
@Table(name = "CV_PRODUCT_QUALITIES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvProductQualtities implements Serializable {

	private static final long serialVersionUID = -83503214860456761L;

	@Id
	// cv_product_qualities_s invisible
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_QUALITY_ID", nullable = false, precision = 0)
	private long productQualityId;

	@Basic
	@Column(name = "PRODUCT_QUALITY_ENG", nullable = false, length = 100)
	private String productQualityNameEng;

	@Basic
	@Column(name = "PRODUCT_QUALITY_FRC", nullable = true, length = 100)
	private String productQualityNameFrc;

	@Basic
	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 4000)
	private String descriptionEng;

	@Basic
	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 4000)
	private String descriptionFrc;
}
