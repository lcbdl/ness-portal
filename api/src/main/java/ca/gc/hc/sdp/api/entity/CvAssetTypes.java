package ca.gc.hc.sdp.api.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Cache;

@Data
@Entity
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Table(name = "CV_ASSET_TYPES")

public class CvAssetTypes implements Serializable {

	private static final long serialVersionUID = 7327148832115803665L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_ASSET_TYPES_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_ASSET_TYPES_S", sequenceName = "CV_ASSET_TYPES_S")
	@Column(name = "ASSET_TYPE_ID", nullable = false, precision = 0)
	private Long assetTypeId;
	@Basic
	@Column(name = "ASSET_TYPE_ENG", nullable = false, length = 250)
	private String assetTypeEng;
	@Basic
	@Column(name = "ASSET_TYPE_FRC", nullable = true, length = 250)
	private String assetTypeFrc;
	@Basic
	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 2000)
	private String decriptionEng;
	@Basic
	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 2000)
	private String decriptionFrc;
}
