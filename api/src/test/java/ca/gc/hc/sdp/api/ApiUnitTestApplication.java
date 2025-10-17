package ca.gc.hc.sdp.api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

// Without thie file, all unit tests for JPA repositories will fail.
@SpringBootApplication
public class ApiUnitTestApplication extends SpringBootServletInitializer {

	public static void main(String[] args) {
		SpringApplication.run(ApiUnitTestApplication.class, args);
	}
}
