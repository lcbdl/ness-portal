package ca.gc.hc.sdp.exception;

public class UserDetailNotFoundException extends RuntimeException {

	private static final long serialVersionUID = -3602362765244049442L;

	public UserDetailNotFoundException(String message) {
		super(message);
	}

}
