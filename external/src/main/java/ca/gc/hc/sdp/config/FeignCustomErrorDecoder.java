package ca.gc.hc.sdp.config;

import ca.gc.hc.sdp.exception.SdpApiException;
import feign.Response;
import feign.codec.ErrorDecoder;
import org.springframework.http.HttpStatus;

public class FeignCustomErrorDecoder implements ErrorDecoder {

	@Override
	public Exception decode(String methodKey, Response response) {
		String requestUrl = response.request().url();
		Response.Body responseBody = response.body();
		HttpStatus httpStatus = HttpStatus.valueOf(response.status());
		if (response.status() >= 400) {
			return new SdpApiException(requestUrl, httpStatus, responseBody,
					String.format("API call url: %s error: %d", requestUrl, response.status()));
		}
		return new ErrorDecoder.Default().decode(methodKey, response);
	}
}
