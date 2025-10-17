package ca.gc.hc.sdp.exception;

import feign.Response;
import org.springframework.http.HttpStatus;

public class SdpApiException extends RuntimeException {

	private final String requestUrl;
	private final HttpStatus httpStatus;
	private final Response.Body responseBody;

	public SdpApiException(String requestUrl, HttpStatus httpStatus, Response.Body responseBody, String message) {
		super(message);
		this.requestUrl = requestUrl;
		this.httpStatus = httpStatus;
		this.responseBody = responseBody;
	}

	public String getRequestUrl() {
		return requestUrl;
	}

	public HttpStatus getHttpStatus() {
		return httpStatus;
	}

	public Response.Body getResponseBody() {
		return responseBody;
	}

}
