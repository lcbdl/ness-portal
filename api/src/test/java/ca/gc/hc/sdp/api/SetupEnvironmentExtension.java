package ca.gc.hc.sdp.api;

import java.time.Duration;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.OracleContainer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.utility.MountableFile;

public class SetupEnvironmentExtension implements BeforeAllCallback, ExtensionContext.Store.CloseableResource {

	private static Logger logger = LoggerFactory.getLogger(ApiIntegrationTest.class);

	private static boolean started = false;
	public static final String DB_HOST = "DB_HOST";

	@Override
	public void beforeAll(ExtensionContext context) {
		if (!started) {
			started = true;
			logger.info("Start Oracle Database Container....");
			oracleContainer.start();
			oracleContainer.waitingFor(Wait.forListeningPort().withStartupTimeout(Duration.ofSeconds(180L)));
			System.setProperty(DB_HOST, oracleContainer.getHost());
			logger.info("Oracle Database Container started, DB_HOST is set to {}", oracleContainer.getHost());
		}
	}

	@Override
	public void close() {
		logger.info("Stop Oracle Database Container....");
		oracleContainer.stop();
		logger.info("Oracle Database Container stopped");
	}

	static OracleContainer oracleContainer = new OracleContainer("gvenzl/oracle-xe:21-slim-faststart")
			// .withDatabaseName("TESTDB") // default to XEPDB1
			.withUsername("PHAC_SMS").withPassword("PHAC_SMS_123")
			// .withInitScript("oracle_initscript.sql");
			.withCopyFileToContainer(MountableFile.forClasspathResource("oracle_initscript.sql"),
					"/container-entrypoint-initdb.d/init.sql");
}
