package ca.gc.hc.sdp.tests.controllers;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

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
import org.springframework.test.web.servlet.result.MockMvcResultMatchers;

import ca.gc.hc.sdp.client.CalendarEventClient;
import ca.gc.hc.sdp.client.EventFolderClient;
import ca.gc.hc.sdp.client.ResponseHubAttachmentClient;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.forms.DocMgrFolderForm;
import ca.gc.hc.sdp.models.paging.Page;

public class ResponseHubControllerTest extends AbstractTest {

	@MockBean
	private ResponseHubAttachmentClient responseHubAttachmentClient;
	@MockBean
	EventFolderClient eventFolderClient;
	@MockBean
	CalendarEventClient calendarEventClient;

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
		assertNotNull(webApplicationContext.getBean("responseHubController"));
	}

	@Test
	public void getResponseHubAttachments() throws Exception {

		PageResultDTO mockResponse = new PageResultDTO();
		mockResponse.setCurrentPage(0);
		mockResponse.setTotalElements(13);
		mockResponse.setTotalPages(2);
		mockResponse.setData(new ArrayList<>());

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("eventId", "1");
		Mockito.when(responseHubAttachmentClient.getResponseHubAttachments(Optional.of("0"), Optional.of("15"),
				Optional.of("lastUpdateDate,desc"), requestParams, "en")).thenReturn(mockResponse);

		String uri = "/{page}/{mode}/dashboard";
		MvcResult mvcResult = mvc.perform(MockMvcRequestBuilders.get(uri, "responseHub", "full").param("pageNo", "0")
				.param("pageSize", "15").param("sortBy", "lastUpdateDate,desc").param("filters", "eventId=1")
				.accept(MediaType.APPLICATION_JSON)).andDo(MockMvcResultHandlers.print()).andReturn();

		int status = mvcResult.getResponse().getStatus();
		assertEquals(200, status);
		String content = mvcResult.getResponse().getContentAsString();
		Page page = super.mapFromJson(content, Page.class);
		assertEquals(page.getTotalPages(), 2);
	}

	@Test
	public void createFolder() throws Exception {
		DocMgrFoldersDTO folderData = new DocMgrFoldersDTO();
		folderData.setFolderId(99L);
		folderData.setEventType(1L);

		Mockito.when(eventFolderClient.addEventByRequestor(null, null, null, null)).thenReturn(folderData);
		MvcResult mvcResult = mvc
				.perform(MockMvcRequestBuilders.post("/{page}/eventFolderCreate", "responseHub")
						.param("folderNameEng", "Test1").param("folderNameFrc", "Test1").param("status", "1")
						.param("eventType", "1").contentType(MediaType.APPLICATION_FORM_URLENCODED)
						.accept(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.status().isCreated()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		DocMgrFolderForm form = super.mapFromJson(content, DocMgrFolderForm.class);
		assertEquals(form.getEventType(), 1L);
	}

	@Test
	public void deleteFolder() throws Exception {
		DocMgrFilesDTO folderData = new DocMgrFilesDTO();
		folderData.setFolderId(999L);
		folderData.setTotalCount(0L);

		Mockito.when(responseHubAttachmentClient.getEventFolder("999")).thenReturn(folderData);
		Mockito.when(responseHubAttachmentClient.deleteEventFolder("999")).thenReturn(true);
		MvcResult mvcResult = mvc
				.perform(MockMvcRequestBuilders.delete("/{page}/eventFolder/{folderId}", "responseHub", "999")
						.accept(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.status().isOk()).andReturn();
	}

	@Test
	public void deleteFolderForbidden() throws Exception {
		DocMgrFilesDTO folderData = new DocMgrFilesDTO();
		folderData.setFolderId(999L);
		folderData.setTotalCount(10L);

		Mockito.when(responseHubAttachmentClient.getEventFolder("999")).thenReturn(folderData);
		Mockito.when(responseHubAttachmentClient.deleteEventFolder("999")).thenReturn(true);
		MvcResult mvcResult = mvc
				.perform(MockMvcRequestBuilders.delete("/{page}/eventFolder/{folderId}", "responseHub", "999")
						.accept(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.status().isForbidden()).andReturn();
	}

	@Test
	public void testManageFolders() throws Exception {
		List<DocMgrFoldersDTO> folderList = new ArrayList<>();
		DocMgrFoldersDTO folderData = new DocMgrFoldersDTO();
		folderData.setFolderId(999L);
		folderList.add(folderData);

		Mockito.when(eventFolderClient.getEventsByStatus("1,2", "en")).thenReturn(folderList);
		MvcResult mvcResult = mvc
				.perform(MockMvcRequestBuilders.get("/{page}/eventFolders/status/{id}", "responseHub", "1,2")
						.accept(MediaType.APPLICATION_JSON))
				.andExpect(MockMvcResultMatchers.status().isCreated()).andReturn();
		String content = mvcResult.getResponse().getContentAsString();
		List<DocMgrFoldersDTO> list = super.mapFromJson(content, List.class);
		assertEquals(list.size() > 0, true);
	}

	// @Test
	// public void createCalendarEvent() throws Exception {
	// CalendarEventsDTO folderData = new CalendarEventsDTO();
	// folderData.setEventTitleEng("Test1");
	// folderData.setEventTitleFrc("Test1");
	// folderData.setStatus(1);
	// folderData.setEventLocation("test");
	// folderData.setEventOrganizer("test");

	// CalendarEventsDTO mockResponse = new CalendarEventsDTO();
	// mockResponse.setEventId(999L);

	// Mockito.when(calendarEventClient.saveCalendarEvent(folderData, "3",
	// "1")).thenReturn(mockResponse);
	// MvcResult mvcResult = mvc
	// .perform(MockMvcRequestBuilders.post("/{page}/calendarEventCreate",
	// "responseHub")
	// .param("eventTitleEng", "Test1").param("eventTitleFrc",
	// "Test1")
	// .param("eventStatus", "1")
	// .param("eventLocation", "test").param("eventOrganizer", "test")
	// .param("eventStartDate", "02/14/2025").param("eventStartTime", "00:30")
	// .param("eventEndDate", "02/15/2025").param("eventEndTime",
	// "04:00")
	// .param("eventTopic", "test")
	// .contentType(MediaType.APPLICATION_FORM_URLENCODED).accept(MediaType.APPLICATION_JSON))
	// .andExpect(MockMvcResultMatchers.status().isCreated()).andReturn();
	// String content = mvcResult.getResponse().getContentAsString();
	// CalendarEventForm form = super.mapFromJson(content, CalendarEventForm.class);
	// assertEquals(form.getEventStatus(), 1);
	// }
}
