package ca.gc.hc.sdp.api;

import org.junit.runner.RunWith;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.context.SpringBootTest.WebEnvironment;
import org.springframework.test.context.junit4.SpringRunner;

@RunWith(SpringRunner.class)
@SpringBootTest(webEnvironment = WebEnvironment.RANDOM_PORT)
public abstract class ApiIntegrationTest {
	private static Logger logger = LoggerFactory.getLogger(ApiIntegrationTest.class);

	public static final String DB_HOST = "DB_HOST";

	// @Value(value = "${local.server.port}")
	private Integer port;
}
