package ca.gc.hc.sdp.api.controller;

import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import javax.servlet.ServletContext;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.mock.web.MockServletContext;
import org.springframework.test.web.servlet.MvcResult;
import org.springframework.test.web.servlet.request.MockMvcRequestBuilders;
import org.springframework.test.web.servlet.result.MockMvcResultHandlers;
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import ca.gc.hc.sdp.common.dtos.FileUploadResponseDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;

public class ResponseHubControllerTest extends AbstractTest {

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
		assertNotNull(webApplicationContext.getBean("responseHubController"));
	}

	@Test
	public void givenHomePageURI_whenMockMVC_thenReturnsOK() throws Exception {
		this.mockMvc
				.perform(MockMvcRequestBuilders.get("/responseHub/attachments").param("pageNo", "0").param("pageSize",
						"25"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
	}

	@Test
	public void givenHomePageURI_whenMockMVC_thenReturnsData() throws Exception {
		MvcResult mvcResult = this.mockMvc
				.perform(MockMvcRequestBuilders.get("/responseHub/attachments").param("pageNo", "0").param("pageSize",
						"25"))
				.andDo(MockMvcResultHandlers.print()).andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		PageResultDTO result = super.mapFromJson(content, PageResultDTO.class);
		assertTrue(result.getData().size() > 0);
	}

	@Test
	public void givenFile_whenUploadOk_thenDownloadOk_thenDeleteOk() throws Exception {
		MockMultipartFile file = new MockMultipartFile("files", "Test1.txt", "text/plain",
				"hello world test".getBytes());
		MvcResult mvcResult = mockMvc.perform(MockMvcRequestBuilders
				.multipart("/responseHub/uploadFiles/{requestorId}/{requestorProfileId}/{eventId}", "3", "1", "1")
				.file(file).characterEncoding("utf-8")).andExpect(MockMvcResultMatchers.status().isOk())
				.andExpect(MockMvcResultMatchers.jsonPath("$.message").value("success")).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		FileUploadResponseDTO result = super.mapFromJson(content, FileUploadResponseDTO.class);
		assertTrue(result.getFileIds().size() == 1);
		mockMvc.perform(
				MockMvcRequestBuilders.get("/responseHub/attachment/{attachmentId}", result.getFileIds().get(0)))
				.andExpect(MockMvcResultMatchers.status().isOk());
		mockMvc.perform(
				MockMvcRequestBuilders.delete("/responseHub/attachment/{attachmentId}", result.getFileIds().get(0)))
				.andExpect(MockMvcResultMatchers.status().isOk());
	}

}
