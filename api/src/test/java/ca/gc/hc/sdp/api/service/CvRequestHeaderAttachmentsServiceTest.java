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
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.mock.web.MockMultipartFile;
import org.springframework.web.multipart.MultipartFile;

import ca.gc.hc.sdp.api.entity.CvRequestHeaderAttachments;
import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvRequestHeaderAttachmentsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.AttachmentsDTO;

public class CvRequestHeaderAttachmentsServiceTest {

	@Mock
	private ICvRequestHeaderAttachmentsRepository iCvRequestHeaderAttachmentsRepository;
	@Mock
	private ICvRequestHeadersRepository iCvRequestHeadersRepository;
	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;

	@InjectMocks
	private CvRequestHeaderAttachmentsService cvRequestHeaderAttachmentsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindAllByRequestorId() {

		// CvRequestHeaderAttachments
		CvRequestHeaderAttachments cvRequestHeaderAttachments = new CvRequestHeaderAttachments();
		cvRequestHeaderAttachments.setFileName("test.txt");
		cvRequestHeaderAttachments.setRequestHeaderAttachmentId(321L);

		// Mock the repository
		when(iCvRequestHeaderAttachmentsRepository.findAllByRequestorId(anyLong()))
				.thenReturn(List.of(cvRequestHeaderAttachments));

		// Call the service
		List<AttachmentsDTO> actualResults = cvRequestHeaderAttachmentsService.findAllByRequestorId(1L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(321L), actualResults.get(0).getAttachmentId());
	}

	@Test
	void testSaveAllAttachmentsByRequestHeaderId() throws IOException {

		// Create mock CvRequestHeaders and CvRequestHeaderAttachments
		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		CvRequestHeaderAttachments cvRequestHeaderAttachments = new CvRequestHeaderAttachments();

		// Mock the repository
		when(iCvRequestHeadersRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestHeaders));
		when(iCvRequestHeaderAttachmentsRepository.save(any(CvRequestHeaderAttachments.class)))
				.thenReturn(cvRequestHeaderAttachments);

		// Create mock MultipartFile
		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain",
				"Sample Content".getBytes(StandardCharsets.UTF_8));

		MultipartFile[] files = new MultipartFile[]{file};

		// Call the service method
		cvRequestHeaderAttachmentsService.saveAllAttachmentsByRequestHeaderId(1L, files);

		// Validate the results
		verify(iCvRequestHeaderAttachmentsRepository, times(files.length)).save(any());
	}

	@Test
	void testSaveAllAttachmentsByRequestorId() throws IOException {

		// Create mock CvRequestors, CvRequestHeaders, and CvRequestHeaderAttachments
		CvRequestors cvRequestors = new CvRequestors();
		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		CvRequestHeaderAttachments cvRequestHeaderAttachments = new CvRequestHeaderAttachments();

		// Mock the repository calls
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestors));
		when(iCvRequestHeadersRepository.save(any(CvRequestHeaders.class))).thenReturn(cvRequestHeaders);
		when(iCvRequestHeaderAttachmentsRepository.save(any(CvRequestHeaderAttachments.class)))
				.thenReturn(cvRequestHeaderAttachments);

		// Create mock MultipartFile
		MultipartFile file = new MockMultipartFile("file", "test.txt", "text/plain",
				"Sample Content".getBytes(StandardCharsets.UTF_8));

		MultipartFile[] files = new MultipartFile[]{file};

		// Call the service
		cvRequestHeaderAttachmentsService.saveAllAttachmentsByRequestorId(1L, files);

		// Validate the results
		verify(iCvRequestHeaderAttachmentsRepository, times(files.length)).save(any());
	}

}
