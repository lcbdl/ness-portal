package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;

@Data
@Entity
@Table(name = "CV_PORTAL_ROLES")
public class CvPortalRoles implements Serializable {

	private static final long serialVersionUID = -3206722026426543647L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "ROLE_ID", nullable = false, precision = 0)
	private long roleId;
	@Basic
	@Column(name = "ROLE_NAME", nullable = false, length = 250)
	private String roleName;
}
