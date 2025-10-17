package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

@Data
@Entity
@Table(name = "CV_MANUFACTURERS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvManufacturers implements Serializable {

	private static final long serialVersionUID = 6929303514895960940L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "MANUFACTURER_ID", nullable = false, precision = 0)
	private long manufacturerId;

	@Basic
	@Column(name = "MANUFACTURER_ENG", nullable = false, length = 500)
	private String manufacturerNameEng;

	@Basic
	@Column(name = "MANUFACTURER_FRC", nullable = true, length = 500)
	private String manufacturerNameFrc;
}
