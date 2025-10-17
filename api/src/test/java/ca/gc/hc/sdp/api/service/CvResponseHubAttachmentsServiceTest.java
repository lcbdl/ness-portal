package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Pageable;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.api.repository.ICvResponseHubAttachmentsRepository;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.ResponseHubAttachmentsDTO;

public class CvResponseHubAttachmentsServiceTest {

	@Mock
	private ICvResponseHubAttachmentsRepository iCvResponseHubAttachmentsRepository;

	@InjectMocks
	private CvResponseHubAttachmentsService cvResponseHubAttachmentsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToRequestAttachmentDTOs() {

		// Create mock CvRequestors, CvRequestorProfiles and CvResponseHubAttachments
		CvRequestors requestor = new CvRequestors();
		requestor.setRequestorNameEng("EnglishName");
		requestor.setRequestorNameFrc("FrenchName");
		requestor.setRequestorId(1L);

		CvRequestorProfiles profile = new CvRequestorProfiles();
		profile.setFirstName("John");
		profile.setLastName("Doe");
		profile.setRequestorProfileId(2L);

		CvResponseHubAttachments attachment = new CvResponseHubAttachments();
		attachment.setCvRequestors(requestor);
		attachment.setCvRequestorProfiles(profile);
		attachment.setFileName("test.pdf");
		attachment.setMimeType("application/pdf");
		attachment.setAttachmentId(3L);
		attachment.setEventId(4L);
		attachment.setLastUpdateDate(new Date());

		List<CvResponseHubAttachments> attachments = List.of(attachment);

		// Call the service method
		List<ResponseHubAttachmentsDTO> result = cvResponseHubAttachmentsService
				.convertEntityToRequestAttachmentDTOs(attachments, "en");

		// Validate the results
		assertNotNull(result);
		assertEquals(1, result.size());
		assertEquals("test.pdf", result.get(0).getFileName());
		assertEquals(1L, result.get(0).getRequestorId());
		assertEquals(2L, result.get(0).getRequestorProfileId());

	}

	@Test
	void testCountAll() {

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.count()).thenReturn(12L);

		// Call the service
		Long actualResults = cvResponseHubAttachmentsService.countAll();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(12L, actualResults);

	}

	@Test
	void testDeleteAttachmentById() {

		// Call the service
		cvResponseHubAttachmentsService.deleteAttachmentById(1L);

		// Validate the results
		verify(iCvResponseHubAttachmentsRepository, times(1)).deleteById(anyLong());

	}

	@Test
	void testFindAllAttachmentsByFolderId() {

		// Create mock parameters
		Optional<String[]> sortBy = Optional.of(new String[]{"fileName", "asc"});
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("eventId", "12345");

		// Create instance of CvResponseHubAttachments
		CvResponseHubAttachments attachment = new CvResponseHubAttachments();
		attachment.setAttachmentId(1L);
		attachment.setFileName("test.pdf");
		attachment.setMimeType("application/pdf");

		// Mock the repository call
		Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Order.asc("fileName")));
		Page<CvResponseHubAttachments> page = new PageImpl<>(List.of(attachment), pageable, 1);
		when(iCvResponseHubAttachmentsRepository.findAll(any(), eq(pageable))).thenReturn(page);
		when(iCvResponseHubAttachmentsRepository.findByEventIdOrderByFileNameIgnoreCaseAsc(any(), any(Pageable.class)))
				.thenReturn(page);

		// Call the service method
		Page<CvResponseHubAttachments> actualResults = cvResponseHubAttachmentsService.findAllAttachmentsByFolderId(0,
				10, sortBy, requestParams, "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.getContent().size());
		assertEquals(1L, actualResults.getContent().get(0).getAttachmentId());
		assertEquals("test.pdf", actualResults.getContent().get(0).getFileName());

	}

	@Test
	void testFindAllResponseHubAttachments() {

		// Create mock CvResponseHubAttachments
		CvResponseHubAttachments attachment = new CvResponseHubAttachments();
		attachment.setAttachmentId(1L);
		attachment.setEventId(2L);
		attachment.setFileName("test.pdf");
		attachment.setMimeType("application/pdf");
		attachment.setLastUpdateDate(new java.util.Date());

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.findAllResponseHubAttachments()).thenReturn(List.of(attachment));

		// Call the service method
		List<ResponseHubAttachmentsDTO> actualResults = cvResponseHubAttachmentsService.findAllResponseHubAttachments();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
		assertEquals(1L, actualResults.get(0).getAttachmentId());
		assertEquals(2L, actualResults.get(0).getEventId());
		assertEquals("test", actualResults.get(0).getFileName());

	}

	@Test
	void testFindAttachmentById() {

		// Create mock CvResponseHubAttachments
		CvResponseHubAttachments attachment = new CvResponseHubAttachments();

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.findById(1L)).thenReturn(Optional.of(attachment));

		// Call the service
		Optional<CvResponseHubAttachments> actualResults = cvResponseHubAttachmentsService.findAttachmentById(1L);

		// Validate the results
		assertNotNull(actualResults.isPresent());
		assertEquals(attachment, actualResults.get());

	}

	@Test
	void testGetEventFolderById() {

		// Create mock DocMgrFilesDTO
		DocMgrFilesDTO docMgrFilesDTO = new DocMgrFilesDTO();

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.getEventFolder(anyLong())).thenReturn(List.of(docMgrFilesDTO));

		// Call the service
		List<DocMgrFilesDTO> actualResults = cvResponseHubAttachmentsService.getEventFolderById(12L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testGetSummaryFieldForEventFolder() {

		// Create mock List<DocMgrFilesDTO>
		List<DocMgrFilesDTO> summaryList = new ArrayList<>();

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.getSummaryFieldForEventFolder(anyLong())).thenReturn(summaryList);

		// Call the service
		List<DocMgrFilesDTO> result = cvResponseHubAttachmentsService.getSummaryFieldForEventFolder(1L);

		// Validate the results
		assertNotNull(result);
		assertEquals(summaryList, result);

	}

	@Test
	void testGetSummaryFieldsForEventFolder() {

		// Create mock List<DocMgrFilesDTO>
		List<DocMgrFilesDTO> summaryList = new ArrayList<>();

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.getSummaryFieldsForEventFolder()).thenReturn(summaryList);

		// Call the service
		List<DocMgrFilesDTO> actualResults = cvResponseHubAttachmentsService.getSummaryFieldsForEventFolder();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(summaryList, actualResults);
	}

	@Test
	void testSaveAllAttachmentsByRequestorIdAndEventId() throws IOException {

		// Create mock ResponseHubAttachmentsDTO
		ResponseHubAttachmentsDTO file = new ResponseHubAttachmentsDTO();
		file.setFileName("test.pdf");
		file.setMimeType("application/pdf");
		file.setFileSize(1024L);
		file.setFileContent(Base64.getEncoder().encodeToString("dummyContent".getBytes()));

		// Call the service
		cvResponseHubAttachmentsService.saveAllAttachmentsByRequestorIdAndEventId(1L, 2L, 3L, List.of(file));

		// Validate the results
		verify(iCvResponseHubAttachmentsRepository, times(1)).save(any(CvResponseHubAttachments.class));
	}

	@Test
	void testSaveAllAttachmentsByRequestorIdAndEventId2() throws IOException {

		// Create mock MockMultipartFile
		MockMultipartFile multipartFile = new MockMultipartFile("file", "test.pdf", "application/pdf",
				"dummyContent".getBytes());

		MultipartFile[] files = {multipartFile};

		// Mock the repository
		when(iCvResponseHubAttachmentsRepository.save(any(CvResponseHubAttachments.class)))
				.thenAnswer(invocation -> invocation.getArgument(0));

		// Call the service method
		List<CvResponseHubAttachments> savedFiles = cvResponseHubAttachmentsService
				.saveAllAttachmentsByRequestorIdAndEventId(1L, 2L, 3L, files);

		// Validate the results
		assertNotNull(savedFiles);
		assertEquals(1, savedFiles.size());
		assertEquals("test.pdf", savedFiles.get(0).getFileName());
		assertEquals("dummyContent".getBytes().length, savedFiles.get(0).getFileSize());

	}
}
