package ca.gc.hc.sdp.config;

import org.springframework.context.annotation.Bean;

import feign.Logger;

public class FeignDebugConfig {
	@Bean
	Logger.Level feignLoggerLevel() {
		return Logger.Level.BASIC;
	}

}
