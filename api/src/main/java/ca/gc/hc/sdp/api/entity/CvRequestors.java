package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;

import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.Id;
import javax.persistence.Table;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_REQUESTORS")
public class CvRequestors implements Serializable {

	private static final long serialVersionUID = 8252300599675061956L;
	@Id
	// CV_REQUESTORS_S invisible sequence
	// @GeneratedValue(strategy = GenerationType.SEQUENCE, generator =
	// "CV_REQUESTORS_S")
	// @SequenceGenerator(allocationSize = 1, name = "CV_REQUESTORS_S", sequenceName
	// = "CV_REQUESTORS_S")
	@Column(name = "REQUESTOR_ID", nullable = false, precision = 0)
	private Long requestorId;
	@Basic
	@Column(name = "REQUESTOR_NAME_ENG", nullable = false, length = 250)
	private String requestorNameEng;
	@Basic
	@Column(name = "REQUESTOR_NAME_FRC", nullable = true, length = 250)
	private String requestorNameFrc;
	@Basic
	@Column(name = "DESCRIPTION_ENG", nullable = true, length = 2000)
	private String descriptionEng;
	@Basic
	@Column(name = "DESCRIPTION_FRC", nullable = true, length = 2000)
	private String descriptionFrc;
	@Basic
	@Column(name = "SHORT_NAME_ENG", nullable = true, length = 100)
	private String shortNameEng;
	@Basic
	@Column(name = "SHORT_NAME_FRC", nullable = true, length = 100)
	private String shortNameFrc;
	@Basic
	@Column(name = "ALLOTMENT_PERCENTAGE", nullable = true, precision = 0)
	private Long allotmentPercentage;
	@Basic
	@Column(name = "VACCINE_REQUESTOR_FLAG", nullable = true, length = 1)
	private String vaccineRequestorFlag;

	@Basic
	@Column(name = "VISIBLE_IN_PORTAL", nullable = true, length = 1)
	private String visibleInPortal;

	public CvRequestors() {
	}

	public CvRequestors(Long requestorId) {
		this.requestorId = requestorId;
	}

}
