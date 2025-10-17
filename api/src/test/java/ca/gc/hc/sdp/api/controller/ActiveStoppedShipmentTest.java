package ca.gc.hc.sdp.api.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.servlet.ServletContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.MediaType;
import org.springframework.mock.web.MockServletContext;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;

public class ActiveStoppedShipmentTest extends AbstractTest {

	@Override
	@BeforeEach
	public void setUp() {
		super.setUp();
	}

	@Test
	public void givenWac_whenServletContext_thenItProvidesResponseHubController() {
		ServletContext servletContext = webApplicationContext.getServletContext();

		assertNotNull(servletContext);
		assertTrue(servletContext instanceof MockServletContext);
		assertNotNull(webApplicationContext.getBean("PPEDashboardController"));
	}

	@Test
	public void testDistinctFields() throws Exception {
		MvcResult mvcResult = this.mockMvc
				.perform(MockMvcRequestBuilders.get("/stopShipRequests/distinctFields").param("requestorId", "3")
						.accept(MediaType.APPLICATION_JSON))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		TotalShippedFieldsDTO result = super.mapFromJson(content, TotalShippedFieldsDTO.class);
		assertTrue(result.productTypes.size() > 0);
	}

	@Test
	public void testNoDataReturnedForGloves() throws Exception {
		MvcResult mvcResult = this.mockMvc
				.perform(MockMvcRequestBuilders.get("/stopShipRequests").param("requestorId", "3").param("pageNo", "0")
						.param("pageSize", "25").param("sortBy", "status,asc").param("filters",
								"status=%20,productType=%20Gloves,category=%20,size=%20,supplier=%20,dateRange=%20"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		PageResultDTO result = super.mapFromJson(content, PageResultDTO.class);
		assertTrue(result.getCurrentPage() == 0);
	}

	@Test
	public void testDataWithNoFiltersReturned() throws Exception {
		MvcResult mvcResult = this.mockMvc
				.perform(MockMvcRequestBuilders.get("/stopShipRequests").param("requestorId", "3").param("pageNo", "0")
						.param("pageSize", "25").param("sortBy", "status,asc").param("filters",
								"status=%20,productType=%20,category=%20,size=%20,supplier=%20,dateRange=%20"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		PageResultDTO result = super.mapFromJson(content, PageResultDTO.class);
		assertTrue(result.getCurrentPage() == 0);
	}
}
