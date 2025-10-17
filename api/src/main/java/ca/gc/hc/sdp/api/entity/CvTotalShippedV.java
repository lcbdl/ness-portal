package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.math.BigDecimal;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_TOTAL_SHIPPED_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvTotalShippedV implements Serializable {

	private static final long serialVersionUID = -7475268149611951682L;
	@Id
	// it is a view
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROWNUM_ID", nullable = false, precision = 0)
	private Long id;

	@Basic
	@Column(name = "REQUESTOR_ID", nullable = true, precision = 0)
	private Long requestorId;

	@Basic
	@Column(name = "REQUESTOR_ENG", nullable = true, length = 250)
	private String requestorEng;
	@Basic
	@Column(name = "REQUESTOR_FRC", nullable = true, length = 250)
	private String requestorFrc;

	@Basic
	@Column(name = "PRODUCT_TYPE_ENG", nullable = true, length = 250)
	private String productTypeEng;
	@Basic
	@Column(name = "PRODUCT_TYPE_FRC", nullable = true, length = 250)
	private String productTypeFrc;

	@Basic
	@Column(name = "BP", nullable = true, precision = 0)
	private Long bp;

	@Basic
	@Column(name = "RFA", nullable = true, precision = 0)
	private Long rfa;

	@Basic
	@Column(name = "DONATION", nullable = true)
	private BigDecimal donation;

}
