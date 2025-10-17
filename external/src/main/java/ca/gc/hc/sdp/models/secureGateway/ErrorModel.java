package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class ErrorModel implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 3992214884241612707L;

	private String cause;

	private String message;

	public String getCause() {
		return cause;
	}

	public void setCause(String cause) {
		this.cause = cause;
	}

	public String getMessage() {
		return message;
	}

	public void setMessage(String message) {
		this.message = message;
	}

}
