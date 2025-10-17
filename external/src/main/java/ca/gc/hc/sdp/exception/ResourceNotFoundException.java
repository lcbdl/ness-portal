package ca.gc.hc.sdp.exception;

public class ResourceNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -3602362765244048442L;

	public ResourceNotFoundException(String message) {
		super(message);
	}

}
