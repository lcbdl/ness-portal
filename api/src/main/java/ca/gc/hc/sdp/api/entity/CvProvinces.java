package ca.gc.hc.sdp.api.entity;

import lombok.Data;

import javax.persistence.*;
import java.io.Serializable;

@Data
@Entity
@Table(name = "CV_PROVINCES")
public class CvProvinces implements Serializable {

	private static final long serialVersionUID = 1719514143627888569L;

	@Id
	// cv_provinces_s invisible sequence
	// @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =
	// "CV_PROVINCES_S")
	// @SequenceGenerator(allocationSize = 1, name = "CV_PROVINCES_S", sequenceName
	// = "CV_PROVINCES_S")
	@Column(name = "PROVINCE_ID", nullable = false, precision = 0)
	private long provinceId;
	@Basic
	@Column(name = "PROVINCE_ENG", nullable = false, length = 100)
	private String provinceEng;
	@Basic
	@Column(name = "PROVINCE_FRC", nullable = true, length = 100)
	private String provinceFrc;
	@Basic
	@Column(name = "SHORT_NAME_ENG", nullable = true, length = 10)
	private String shortNameEng;
	@Basic
	@Column(name = "SHORT_NAME_FRC", nullable = true, length = 10)
	private String shortNameFrc;

}
