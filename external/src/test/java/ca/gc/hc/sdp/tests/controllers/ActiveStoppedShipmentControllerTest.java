package ca.gc.hc.sdp.tests.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;

import javax.servlet.ServletContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.boot.test.mock.mockito.MockBean;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockServletContext;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;

import ca.gc.hc.sdp.client.ProductShipmentClient;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.models.paging.Page;

public class ActiveStoppedShipmentControllerTest extends AbstractTest {

	@MockBean
	private ProductShipmentClient productShipmentClient;

	@Override
	@BeforeEach
	public void setUp() {
		super.setUp();
		tracer.startScopedSpan("start");
	}

	@Test
	public void testController() {
		ServletContext servletContext = webApplicationContext.getServletContext();

		assertNotNull(servletContext);
		assertTrue(servletContext instanceof MockServletContext);
		assertNotNull(webApplicationContext.getBean("dashboardController"));
	}

	@Test
	public void getAllList() throws Exception {
		PageResultDTO mockResponse = new PageResultDTO();
		mockResponse.setCurrentPage(0);
		mockResponse.setTotalElements(153);
		mockResponse.setTotalPages(1);
		mockResponse.setData(new ArrayList<>());

		Map<String, String> requestParams = new HashMap<>();

		Mockito.when(productShipmentClient.getStopShippedRequests("3", java.util.Optional.of("0"),
				java.util.Optional.of("25"), java.util.Optional.of("status,asc"), java.util.Optional.empty(),
				java.util.Optional.empty(), true, requestParams, "en")).thenReturn(mockResponse);

		String uri = "/{page}/{mode}/dashboard";
		MvcResult mvcResult = mvc
				.perform(MockMvcRequestBuilders.get(uri, "stop-shipments", "full").param("pageNo", "0")
						.param("pageSize", "25").param("sortBy", "status,asc").accept(MediaType.APPLICATION_JSON))
				.andDo(MockMvcResultHandlers.print()).andReturn();

		int status = mvcResult.getResponse().getStatus();
		assertEquals(200, status);
		String content = mvcResult.getResponse().getContentAsString();
		Page page = super.mapFromJson(content, Page.class);
		assertEquals(page.getTotalPages(), 1);
	}

	@Test
	public void getList() throws Exception {
		PageResultDTO mockResponse = new PageResultDTO();
		mockResponse.setCurrentPage(0);
		mockResponse.setTotalElements(153);
		mockResponse.setTotalPages(1);
		mockResponse.setData(new ArrayList<>());

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("productType", "Gloves");
		Mockito.when(productShipmentClient.getStopShippedRequests("3", java.util.Optional.of("0"),
				java.util.Optional.of("25"), java.util.Optional.of("status,asc"), java.util.Optional.empty(),
				java.util.Optional.empty(), true, requestParams, "en")).thenReturn(mockResponse);

		String uri = "/{page}/{mode}/dashboard";
		MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri, "stop-shipments", "full").param("pageNo", "0")
				.param("pageSize", "25").param("sortBy", "status,asc").param("filters", "productType=Gloves")
				.accept(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print()).andReturn();

		int status = mvcResult.getResponse().getStatus();
		assertEquals(200, status);
		String content = mvcResult.getResponse().getContentAsString();
		Page page = super.mapFromJson(content, Page.class);
		assertEquals(page.getTotalPages(), 1);
	}
}
