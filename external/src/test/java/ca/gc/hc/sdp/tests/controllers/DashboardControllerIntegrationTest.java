package ca.gc.hc.sdp.tests.controllers;

import static io.restassured.RestAssured.given;
import static org.junit.Assert.assertEquals;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.testcontainers.containers.Container.ExecResult;

import ca.gc.hc.sdp.tests.SetupEnvironmentExtension;
import io.orangebuffalo.testcontainers.playwright.junit.PlaywrightExtension;
import io.restassured.response.Response;

@ExtendWith({SetupEnvironmentExtension.class, PlaywrightExtension.class})
public class DashboardControllerIntegrationTest {

	@BeforeEach
	void setUp() {
		// Testcontainers.exposeHostPorts(randomServerPort);
	}

	@Test
	public void testResponseHubPage() {

		// RestAssured.filters(new RequestLoggingFilter(), new ResponseLoggingFilter());
		// access landing page, so the next request will have session
		given().when().get(String.format("http://%s:%s", SetupEnvironmentExtension.externalContainer.getHost(),
				SetupEnvironmentExtension.externalContainer.getFirstMappedPort())).then().statusCode(200);
		Response response = given().when()
				.get(String.format("http://%s:%s/responseHub", SetupEnvironmentExtension.externalContainer.getHost(),
						SetupEnvironmentExtension.externalContainer.getFirstMappedPort()))
				.andReturn();
		assertEquals(200, response.getStatusCode());

	}

	@Test
	public void runPlayWrightTestSuits() {
		try {
			/*
			 * SetupEnvironmentExtension.e2eContainer.execInContainer("npx", "playwright",
			 * "test --project='chromium'");
			 */
			SetupEnvironmentExtension.e2eContainer.start();
			ExecResult execResult = SetupEnvironmentExtension.e2eContainer.execInContainer("npx", "playwright", "test",
					"--project=chromium", "--reporter=playwright-ctrf-json-reporter");
			System.out.println("Playwright exeuction result code:" + execResult.getExitCode());
			System.out.println("Playwright exeuction result:" + execResult.getStdout());
			SetupEnvironmentExtension.e2eContainer.copyFileFromContainer("/e2e/ctrf/ctrf-report.json",
					"./build/ctrf-report.json");

		} catch (Exception e) {
			// TODO: consider this is failed

			e.printStackTrace();
		}
	}

}
