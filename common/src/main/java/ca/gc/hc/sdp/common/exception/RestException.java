package ca.gc.hc.sdp.common.exception;

import java.util.ArrayList;
import java.util.List;

public class RestException extends Exception {

	private static final long serialVersionUID = 2022684386450000153L;

	private String httpStatus;
	private List<String> errors;

	public RestException(String httpStatus, List<String> errors) {
		super();
		this.httpStatus = httpStatus;
		this.errors = errors;
	}

	public RestException(String httpStatus, String error) {
		super();
		this.httpStatus = httpStatus;
		this.errors = new ArrayList<String>();
		this.errors.add(error);
	}

	public String getHttpStatus() {
		return httpStatus;
	}

	public void setHttpStatus(String httpStatus) {
		this.httpStatus = httpStatus;
	}

	public List<String> getErrors() {
		return errors;
	}

	public void setErrors(List<String> errors) {
		this.errors = errors;
	}

}
