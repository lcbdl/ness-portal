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

import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;

public class AllocationPlanTest extends AbstractTest {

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
				.perform(MockMvcRequestBuilders.get("/currentAllocations/distinctFields").param("requestorId", "3")
						.accept(MediaType.APPLICATION_JSON))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		CurrentAllocationsFieldsDTO result = super.mapFromJson(content, CurrentAllocationsFieldsDTO.class);
		assertTrue(result.productCategories.size() > 0);
	}

	@Test
	public void givenHomePageURI_whenMockMVC_thenReturnsData() throws Exception {
		MvcResult mvcResult = this.mockMvc
				.perform(MockMvcRequestBuilders.get("/currentAllocations").param("pageNo", "0").param("pageSize", "25")
						.param("sortBy", "status,asc")
						.param("filters", "status=%20Newly%20Added,model=%20,category=%20,size=%20,supplier=%20"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		PageResultDTO result = super.mapFromJson(content, PageResultDTO.class);
		assertTrue(result.getData().size() > 0);
	}
}
