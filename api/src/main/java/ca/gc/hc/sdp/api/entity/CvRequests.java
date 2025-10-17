package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.ManyToOne;
import javax.persistence.SequenceGenerator;
import javax.persistence.Table;

import org.hibernate.envers.AuditTable;
import org.hibernate.envers.Audited;
import org.hibernate.envers.NotAudited;

import lombok.Data;

@Data
@Entity
@Table(name = "CV_REQUESTS")
@Audited
@AuditTable(value = "CV_REQUESTS_AUD")
public class CvRequests implements Serializable {

	private static final long serialVersionUID = 4636533473821016466L;

	@Id
	@GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "CV_REQUESTS_S")
	@SequenceGenerator(allocationSize = 1, name = "CV_REQUESTS_S", sequenceName = "CV_REQUESTS_S")
	@Column(name = "REQUEST_ID", nullable = false, precision = 0)
	private Long requestId;

	@ManyToOne
	@JoinColumn(name = "REQUEST_HEADER_ID", referencedColumnName = "REQUEST_HEADER_ID")
	private CvRequestHeaders cvRequestHeaders;

	@ManyToOne
	@JoinColumn(name = "MASTER_LIST_ID", referencedColumnName = "MASTER_LIST_ID")
	@NotAudited
	private CvMasterListV cvMasterListV;

}
