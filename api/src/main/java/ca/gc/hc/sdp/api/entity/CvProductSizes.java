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
@Table(name = "CV_PRODUCT_SIZES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvProductSizes implements Serializable {

	private static final long serialVersionUID = -7984376581069771028L;

	@Id
	// cv_product_sizes_s invisible sequence
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_SIZE_ID", nullable = false, precision = 0)
	private long productSizeId;

	@Basic
	@Column(name = "PRODUCT_SIZE_ENG", nullable = false, length = 100)
	private String productSizeEng;

	@Basic
	@Column(name = "PRODUCT_SIZE_FRC", nullable = true, length = 100)
	private String productSizeFrc;

}
