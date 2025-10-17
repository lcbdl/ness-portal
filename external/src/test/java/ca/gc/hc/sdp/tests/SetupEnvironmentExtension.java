package ca.gc.hc.sdp.tests;

import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.time.Duration;
import java.util.Properties;

import org.jacoco.core.tools.ExecDumpClient;
import org.jacoco.core.tools.ExecFileLoader;
import org.junit.jupiter.api.extension.AfterAllCallback;
import org.junit.jupiter.api.extension.BeforeAllCallback;
import org.junit.jupiter.api.extension.ExtensionContext;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.testcontainers.containers.BindMode;
import org.testcontainers.containers.GenericContainer;
import org.testcontainers.containers.output.Slf4jLogConsumer;
import org.testcontainers.containers.wait.strategy.Wait;
import org.testcontainers.lifecycle.Startables;
import org.testcontainers.utility.DockerImageName;
import org.testcontainers.utility.MountableFile;

public class SetupEnvironmentExtension implements BeforeAllCallback, AfterAllCallback {

	private static Logger logger = LoggerFactory.getLogger(SetupEnvironmentExtension.class);

	private static boolean started = false;
	public static final String DB_HOST = "DB_HOST";

	@Override
	public void beforeAll(ExtensionContext context) throws IOException {

		Properties p = new Properties();
		try (final InputStream stream = this.getClass().getResourceAsStream("/application-test.properties")) {
			p.load(stream);
		}

		if (!started) {

			logger.info("Start api container ...");
			/*
			 * apiContainer.add("spring.datasource.url",
			 * SetupEnvironmentExtension.oracleContainer.getJdbcUrl());
			 * apiContainer.add("spring.datasource.username",
			 * SetupEnvironmentExtension.oracleContainer.getUsername());
			 * apiContainer.add("spring.datasource.password",
			 * SetupEnvironmentExtension.oracleContainer.getPassword());
			 */
			apiContainer.addEnv("SPRING_PROFILES_ACTIVE", "dev");
			// apiContainer.addEnv("spring.datasource.url","jdbc:oracle:thin:@orasade09.hc-sc.gc.ca:1521:hcdev04");
			apiContainer.addEnv("spring.datasource.url", p.getProperty("integration.test.ds.url"));

			apiContainer.addEnv("spring.datasource.username", p.getProperty("integration.test.ds.username"));
			apiContainer.addEnv("spring.datasource.password", p.getProperty("integration.test.ds.password"));
			apiContainer.addEnv("operation.originURL", "*");
			// apiContainer.withAccessToHost(true);
			apiContainer.addFileSystemBind("./../conf/sdp-api.properties", "/workspace/conf/sdp-api.properties",
					BindMode.READ_ONLY);
			apiContainer.withLogConsumer(new Slf4jLogConsumer(logger));

			Startables.deepStart(apiContainer).join();
			logger.info("api Container started");

			externalContainer.addEnv("SPRING_PROFILES_ACTIVE", "noGateway");
			// use this to reset the
			// spring.thymeleaf.prefix=file:external/src/main/resources/templates/ at dev
			// profile
			externalContainer.addEnv("catalina.home", "/workspace");
			externalContainer.addEnv("operation.baseUrl",
					String.format("http://%s:%s", apiContainer.getHost(), apiContainer.getFirstMappedPort()));
			externalContainer.addEnv("operation.clamAVURL", p.getProperty("operation.clamAVURL"));
			externalContainer.addFileSystemBind("./../conf/sdp-external.properties",
					"/workspace/conf/sdp-external.properties", BindMode.READ_ONLY);
			externalContainer.withLogConsumer(new Slf4jLogConsumer(logger));

			Startables.deepStart(externalContainer).join();

			logger.info("all app ontainers started");
			e2eContainer.addEnv("ENV", "LOCAL");
			e2eContainer.addEnv("SERVER_URL", String.format("http://%s:%s/", externalContainer.getHost(),
					externalContainer.getFirstMappedPort()));
			e2eContainer.addEnv("PLAYWRIGHT_JUNIT_OUTPUT_NAME", "results.xml");
			// e2eContainer.start();

		}
	}

	@Override
	public void afterAll(ExtensionContext context) {
		ExecDumpClient jacocoClient = new ExecDumpClient();

		if (apiContainer.isRunning()) {

			logger.info("Stop API Container....");
			try {
				ExecFileLoader dump = jacocoClient.dump(apiContainer.getHost(), apiContainer.getMappedPort(6300));
				dump.save(new File("./build/jacoco/test.exec"), true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			apiContainer.stop();
		}
		if (externalContainer.isRunning()) {

			logger.info("Stop External Container....");
			try {
				ExecFileLoader dump = jacocoClient.dump(externalContainer.getHost(),
						externalContainer.getMappedPort(6300));
				dump.save(new File("./build/jacoco/test.exec"), true);
			} catch (Exception e) {
				e.printStackTrace();
			}
			externalContainer.stop();
		}
	}

	public static GenericContainer apiContainer = new GenericContainer<>(DockerImageName.parse("ppe_api:latest"))
			.withEnv("JAVA_OPTS",
					"-Djava.net.preferIPv4Stack=true -Djava.net.preferIPv4Addresses=true -javaagent:/jacoco-agent/jacocoagent.jar=output=tcpserver,address=*,port=6300")
			.withFileSystemBind("./lib/jacoco-agent", "/jacoco-agent")
			// .withFileSystemBind("./build/jacoco-testcontainers",
			// "/jacoco-testcontainers", BindMode.READ_WRITE)
			.withExposedPorts(8888, 6300)
			.waitingFor(Wait.forListeningPorts(8888).withStartupTimeout(Duration.ofSeconds(180L)));

	public static GenericContainer externalContainer = new GenericContainer<>(DockerImageName.parse("external:latest"))
			.waitingFor(Wait.forListeningPorts(8080).withStartupTimeout(Duration.ofSeconds(180L)))
			.withCopyFileToContainer(MountableFile.forClasspathResource("/testdata/portalUserAdmin.json"),
					"//workspace/WEB-INF/classes/testdata/portalUser.json")
			.withEnv("JAVA_OPTS",
					"-Djava.net.preferIPv4Stack=true -Djava.net.preferIPv4Addresses=true -javaagent:/jacoco-agent/jacocoagent.jar=output=tcpserver,address=*,port=6300")
			.withFileSystemBind("./lib/jacoco-agent", "/jacoco-agent").withExposedPorts(8080, 6300);

	public static GenericContainer e2eContainer = new GenericContainer<>(DockerImageName.parse("e2e:latest"));
	// .waitingFor(Wait.forListeningPorts(9323).withStartupTimeout(Duration.ofSeconds(180L)))
	// .withExposedPorts(9323);
	// .withCommand(String.format("echo %s", "READY"))
	// .withStartupCheckStrategy(new
	// OneShotStartupCheckStrategy().withTimeout(Duration.ofSeconds(3)));
}
