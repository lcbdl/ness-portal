package ca.gc.hc.sdp.api.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;

import javax.servlet.ServletContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpHeaders;
import org.springframework.mock.web.MockServletContext;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;

public class DeliverySiteControllerTest extends AbstractTest {

	@Override
	@BeforeEach
	public void setUp() {
		super.setUp();
	}

	@Test
	public void givenWac_whenServletContext_thenItProvidesDeliverySiteController() {
		ServletContext servletContext = webApplicationContext.getServletContext();

		assertNotNull(servletContext);
		assertTrue(servletContext instanceof MockServletContext);
		assertNotNull(webApplicationContext.getBean("deliverySiteController"));
	}

	@Test
	public void givenDeliverySitesURI_whenMockMVC_thenReturnsOK() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delivery-sites")).andDo(MockMvcResultHandlers.print())
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenDeliverySitesURI_whenMockMVC_thenReturnsData() throws Exception {
		MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders.get("/delivery-sites"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();

		String content = mvcResult.getResponse().getContentAsString();
		List<?> result = mapFromJson(content, List.class);
		assertNotNull(result);
		assertTrue(result.size() > 0);
	}

	@Test
	public void givenDeliverySiteByIdURI_whenMockMVC_thenReturnsOkOrNotFound() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delivery-sites/{id}", 1)).andDo(MockMvcResultHandlers.print())
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenNewDeliverySite_whenPost_thenReturnsOk() throws Exception {
		WmsDeliverySite site = new WmsDeliverySite();
		site.setDeliverySiteNameEng("Test Site");
		site.setCity("Test City");

		String json = mapToJson(site);

		mockMvc.perform(MockMvcRequestBuilders.post("/delivery-sites").contentType("application/json").content(json))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenDeleteDeliverySiteURI_whenMockMVC_thenReturnsOK() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.delete("/delivery-sites/{id}", 1))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenDeliverySiteAttachmentDownloadURI_whenMockMVC_thenReturnsFileOrNoContent() throws Exception {
		MvcResult result = mockMvc.perform(MockMvcRequestBuilders.get("/delivery-sites/{id}/download", 1))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().is2xxSuccessful()) // 200
																													// or
																													// 204
				.andReturn();

		int status = result.getResponse().getStatus();
		if (status == 200) {
			String contentDisposition = result.getResponse().getHeader(HttpHeaders.CONTENT_DISPOSITION);
			assertNotNull(contentDisposition);
			assertTrue(contentDisposition.contains("attachment"));
			assertTrue(result.getResponse().getContentAsByteArray().length > 0);
		}
	}

	@Test
	public void givenDeliverySiteContactsURI_whenMockMVC_thenReturnsOK() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delivery-site-contacts"))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenNewDeliverySiteContact_whenPost_thenReturnsOk() throws Exception {
		WmsDeliverySiteContact contact = new WmsDeliverySiteContact();
		contact.setContactName("Jane Doe");
		contact.setPhoneNumber("1234567890");

		String json = mapToJson(contact);

		mockMvc.perform(
				MockMvcRequestBuilders.post("/delivery-site-contacts").contentType("application/json").content(json))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenDeliverySiteContactByIdURI_whenMockMVC_thenReturnsOkOrNotFound() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.get("/delivery-site-contacts/{id}", 1))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

	@Test
	public void givenDeleteDeliverySiteContactURI_whenMockMVC_thenReturnsOK() throws Exception {
		mockMvc.perform(MockMvcRequestBuilders.delete("/delivery-site-contacts/{id}", 1))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}
}
