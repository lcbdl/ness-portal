package ca.gc.hc.sdp.config;

import org.springframework.cloud.openfeign.FeignFormatterRegistrar;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.format.FormatterRegistry;

import feign.Logger;

@Configuration
public class FeignConfiguration implements FeignFormatterRegistrar {
	@Override
	public void registerFormatters(FormatterRegistry registry) {
		registry.addFormatter(new FilterCriterionFormatter());
	}

	@Bean
	Logger.Level feignLoggerLevel() {
		return Logger.Level.BASIC;
	}
}
