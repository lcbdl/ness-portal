package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.OneToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_PRODUCT_MODELS")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvProductModels implements Serializable {

	private static final long serialVersionUID = -1526333517161627818L;

	@Id
	// cv_product_models_s invisible
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_MODEL_ID", nullable = false, precision = 0)
	private Long productModelId;

	@Basic
	@Column(name = "MODEL", nullable = true, length = 500)
	private String model;

	@OneToMany(mappedBy = "cvProductModels")
	private Set<CvMasterListV> cvMasterListV;
}
