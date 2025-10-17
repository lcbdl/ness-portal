package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.Collections;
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
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;
import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvRequests;
import ca.gc.hc.sdp.api.repository.ICvRequestAttachmentsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestsRepository;
import ca.gc.hc.sdp.common.dtos.RequestAttachmentsDTO;

public class CvRequestAttachmentsServiceTest {

	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;

	@Mock
	private ICvRequestHeadersRepository iCvRequestHeadersRepository;

	@Mock
	private ICvRequestsRepository iCvRequestsRepository;

	@Mock
	private ICvRequestAttachmentsRepository iCvRequestAttachmentsRepository;

	@InjectMocks
	private CvRequestAttachmentsService cvRequestAttachmentsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToRequestAttachmentDTOs() {

		// Create mock CvRequestAttachments
		CvRequestAttachments cvRequestAttachments = new CvRequestAttachments();
		cvRequestAttachments.setFileName("test.csv");
		cvRequestAttachments.setMimeType("application/csv");
		cvRequestAttachments.setLastUpdateDate(new Date());

		// Call the service
		List<RequestAttachmentsDTO> actualResults = cvRequestAttachmentsService
				.convertEntityToRequestAttachmentDTOs(List.of(cvRequestAttachments));

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testCountAll() {

		// Mock the repository method
		when(iCvRequestAttachmentsRepository.count()).thenReturn(12L);

		// Call the service
		Long actualResults = cvRequestAttachmentsService.countAll();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(12), actualResults);
		verify(iCvRequestAttachmentsRepository, times(1)).count();

	}

	@Test
	void testDeleteAttachmentById() {

		// Call the service
		cvRequestAttachmentsService.deleteAttachmentById(1L, 2L);

		// Validate the results
		verify(iCvRequestAttachmentsRepository, times(1)).deleteById(anyLong());
	}

	@Test
	void testFindAllAttachmentsByFolderId() {

		// Create mock variables
		Optional<String[]> sortBy = Optional.of(new String[]{"fileName,asc"});
		Map<String, String> requestParams = new HashMap<>();

		List<CvRequestAttachments> attachments = new ArrayList<>();
		attachments.add(new CvRequestAttachments());

		Page<CvRequestAttachments> mockPage = new PageImpl<>(attachments);

		// Mock the repository method
		when(iCvRequestAttachmentsRepository.findAll(any(), any(Pageable.class))).thenReturn(mockPage);

		// Call the service
		Page<CvRequestAttachments> actualResults = cvRequestAttachmentsService.findAllAttachmentsByFolderId(0, 10,
				sortBy, requestParams, "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.getTotalElements());
	}

	@Test
	void testFindAllByRequestorId() {

		// Create mock CvRequestAttachments
		CvRequestAttachments cvRequestAttachments1 = new CvRequestAttachments();
		cvRequestAttachments1.setFileName("test.csv");
		cvRequestAttachments1.setMimeType("application/csv");
		cvRequestAttachments1.setLastUpdateDate(new Date());

		CvRequestAttachments cvRequestAttachments2 = new CvRequestAttachments();
		cvRequestAttachments2.setFileName("test");
		cvRequestAttachments2.setMimeType("application/csv");
		cvRequestAttachments2.setLastUpdateDate(new Date());

		// Mock the repository method
		when(iCvRequestAttachmentsRepository.findAllByRequestorId(anyLong()))
				.thenReturn(List.of(cvRequestAttachments1, cvRequestAttachments2));

		// Call the service
		List<RequestAttachmentsDTO> actualResults = cvRequestAttachmentsService.findAllByRequestorId(1L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(2, actualResults.size());
	}

	@Test
	void testFindAllRequestAttachments() {

		// Create mock CvRequestAttachments
		CvRequestAttachments cvRequestAttachments1 = new CvRequestAttachments();
		cvRequestAttachments1.setFileName("test.csv");
		cvRequestAttachments1.setMimeType("application/csv");
		cvRequestAttachments1.setLastUpdateDate(new Date());

		CvRequestAttachments cvRequestAttachments2 = new CvRequestAttachments();
		cvRequestAttachments2.setFileName("test");
		cvRequestAttachments2.setMimeType("application/csv");
		cvRequestAttachments2.setLastUpdateDate(new Date());

		// Mock the repository method
		when(iCvRequestAttachmentsRepository.findAllRequestAttachments())
				.thenReturn(List.of(cvRequestAttachments1, cvRequestAttachments2));

		// Call the service
		List<RequestAttachmentsDTO> actualResults = cvRequestAttachmentsService.findAllRequestAttachments();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(2, actualResults.size());
	}

	@Test
	void testFindAttachmentById() {

		// Mock the repository
		when(iCvRequestAttachmentsRepository.findById(anyLong())).thenReturn(Optional.of(new CvRequestAttachments()));

		// Call the service
		Optional<CvRequestAttachments> actualResults = cvRequestAttachmentsService.findAttachmentById(1L, 2L);

		// Validate the results
		assertNotNull(actualResults);
		verify(iCvRequestAttachmentsRepository, times(1)).findById(anyLong());
	}

	@Test
	void testSaveAllAttachmentsByRequestHeaderId() throws IOException {

		// Create mock MultipartFile
		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain",
				"Sample Content".getBytes(StandardCharsets.UTF_8));

		MultipartFile[] files = new MultipartFile[]{file};

		// Mock the repository methods
		when(iCvRequestHeadersRepository.findById(anyLong())).thenReturn(Optional.of(new CvRequestHeaders()));
		when(iCvRequestsRepository.save(any())).thenReturn(new CvRequests());
		when(iCvRequestAttachmentsRepository.save(any())).thenReturn(new CvRequestAttachments());

		// Call the service method
		cvRequestAttachmentsService.saveAllAttachmentsByRequestHeaderId(1L, files);

		// Validate the results
		verify(iCvRequestAttachmentsRepository, times(files.length)).save(any(CvRequestAttachments.class));
	}

	@Test
	void testSaveAllAttachmentsByRequestorId() throws IOException {

		// Create mock MultipartFile
		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain",
				"Sample Content".getBytes(StandardCharsets.UTF_8));

		MultipartFile[] files = new MultipartFile[]{file};

		// Mock the repository methods
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(new CvRequestors()));
		when(iCvRequestHeadersRepository.save(any())).thenReturn(new CvRequestHeaders());
		when(iCvRequestAttachmentsRepository.save(any())).thenReturn(new CvRequestAttachments());

		// Call the service method
		cvRequestAttachmentsService.saveAllAttachmentsByRequestorId(1L, files);

		// Validate the results
		verify(iCvRequestAttachmentsRepository, times(files.length)).save(any(CvRequestAttachments.class));
	}

	@Test
	void testSaveAllAttachmentsByRequestorIdAndEventId() throws IOException {

		// Create mock CvRequestors, CvRequestHeaders, CvRequests and
		// RequestAttachmentsDTO
		CvRequestors mockRequestor = new CvRequestors();
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(mockRequestor));

		CvRequestHeaders mockRequestHeaders = new CvRequestHeaders();
		when(iCvRequestHeadersRepository.save(any(CvRequestHeaders.class))).thenReturn(mockRequestHeaders);

		CvRequests mockRequests = new CvRequests();
		when(iCvRequestsRepository.save(any(CvRequests.class))).thenReturn(mockRequests);

		RequestAttachmentsDTO mockFile = new RequestAttachmentsDTO();
		mockFile.setFileName("test.txt");
		mockFile.setMimeType("text/plain");
		mockFile.setFileSize(123L);
		mockFile.setRequestAttachment("Sample Content");

		// Set as list
		List<RequestAttachmentsDTO> files = Collections.singletonList(mockFile);

		// Call the service method
		cvRequestAttachmentsService.saveAllAttachmentsByRequestorIdAndEventId(1L, 2L, files);

		// Validate the results
		verify(iCvRequestsRepository, times(files.size())).save(any(CvRequests.class));
	}
}
