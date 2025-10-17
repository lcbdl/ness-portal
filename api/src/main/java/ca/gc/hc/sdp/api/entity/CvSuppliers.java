package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Entity
@Table(name = "CV_SUPPLIERS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvSuppliers implements Serializable {

	private static final long serialVersionUID = -3463861746598411872L;

	@Id
	// cv_suppliers_s invisible sequence
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "SUPPLIER_ID", nullable = false, precision = 0)
	private long supplierId;

	@Basic
	@Column(name = "SUPPLIER_ENG", nullable = false, length = 500)
	private String supplierEng;

	@Basic
	@Column(name = "SUPPLIER_FRC", nullable = true, length = 500)
	private String supplierFrc;
}
