package ca.gc.hc.sdp.config;

import feign.codec.ErrorDecoder;
import org.springframework.context.annotation.Bean;

public class FeignErrorDecoderConfig {
	@Bean
	public ErrorDecoder errorDecoder() {
		return new FeignCustomErrorDecoder();
	}
}
