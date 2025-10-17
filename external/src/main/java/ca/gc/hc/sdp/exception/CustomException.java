package ca.gc.hc.sdp.exception;

public class CustomException extends RuntimeException {

	private static final long serialVersionUID = -5336818501793767252L;

	public CustomException(String msg) {
		super(msg);
	}

	public CustomException(String msg, Throwable t) {
		super(msg, t);
	}

}