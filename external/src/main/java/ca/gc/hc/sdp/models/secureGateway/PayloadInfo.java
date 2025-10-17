package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class PayloadInfo implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 4584275822483406776L;

	private String version;

	private String type;

	private String className;

	private String status;

	private Error error;

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getType() {
		return type;
	}

	public void setType(String type) {
		this.type = type;
	}

	public String getClassName() {
		return className;
	}

	public void setClassName(String className) {
		this.className = className;
	}

	public String getStatus() {
		return status;
	}

	public void setStatus(String status) {
		this.status = status;
	}

	public Error getError() {
		return error;
	}

	public void setError(Error error) {
		this.error = error;
	}

}
