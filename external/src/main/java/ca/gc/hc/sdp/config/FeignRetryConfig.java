package ca.gc.hc.sdp.config;

import feign.Retryer;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

@Configuration
public class FeignRetryConfig {
	@Bean
	public Retryer feignRetryer() {
		return new Retryer.Default(2000, 10000, 3);
	}
}
