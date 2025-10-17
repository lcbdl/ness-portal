package ca.gc.hc.sdp.tests.controllers;

import java.io.IOException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.Mockito;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.web.servlet.AutoConfigureMockMvc;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.test.context.junit.jupiter.SpringExtension;
import org.springframework.test.context.web.WebAppConfiguration;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;
import org.springframework.web.context.WebApplicationContext;

import com.fasterxml.jackson.core.JsonParseException;
import com.fasterxml.jackson.core.JsonProcessingException;
import com.fasterxml.jackson.databind.JsonMappingException;
import com.fasterxml.jackson.databind.ObjectMapper;

import ca.gc.hc.sdp.client.AuditLogClient;
import ca.gc.hc.sdp.client.DashboardClient;
import ca.gc.hc.sdp.client.RequestorClient;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;

@ExtendWith(SpringExtension.class)
@SpringBootTest
@WebAppConfiguration
@AutoConfigureMockMvc
public abstract class AbstractTest {
	@Autowired
	protected MockMvc mvc;
	@Autowired
	WebApplicationContext webApplicationContext;
	@MockBean
	DashboardClient dashboardClient;

	@MockBean
	AuditLogClient auditLogClient;

	@MockBean
	RequestorClient requestorClient;

	@Autowired
	Tracer tracer;

	protected void setUp() {
		mvc = MockMvcBuilders.webAppContextSetup(webApplicationContext).build();
		PortalActivitiesDTO portalActivitiesDTO = new PortalActivitiesDTO();
		Mockito.when(dashboardClient.savePortalActivity(portalActivitiesDTO, "en")).thenReturn(true);

		List<RequestorsDTO> requestors = new ArrayList<>();
		Map<String, String> requestParams = new HashMap<>();
		Mockito.when(requestorClient.getRequestors(requestParams, "en")).thenReturn(requestors);
	}
	protected String mapToJson(Object obj) throws JsonProcessingException {
		ObjectMapper objectMapper = new ObjectMapper();
		return objectMapper.writeValueAsString(obj);
	}
	protected <T> T mapFromJson(String json, Class<T> clazz)
			throws JsonParseException, JsonMappingException, IOException {

		ObjectMapper objectMapper = new ObjectMapper();
		return objectMapper.readValue(json, clazz);
	}
}
