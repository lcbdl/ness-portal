package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import java.util.Set;

import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.ManyToMany;
import javax.persistence.Table;

import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_PRODUCT_ATTRIBUTES")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
public class CvProductAttributes implements Serializable {

	private static final long serialVersionUID = 3442592371077525604L;

	@Id
	// cv_product_attributes_s invisible
	// @GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "PRODUCT_ATTRIBUTE_ID", nullable = false, precision = 0)
	private long productAttributeId;

	@Basic
	@Column(name = "ATTRIBUTE", nullable = true, length = 500)
	private String attribute;

	@Basic
	@Column(name = "ATTRIBUTE_FRC", nullable = true, length = 500)
	private String attributeFrc;

	@ManyToMany(mappedBy = "cvProductAttributes")
	Set<CvMasterListV> cvMasterListVs;
}
