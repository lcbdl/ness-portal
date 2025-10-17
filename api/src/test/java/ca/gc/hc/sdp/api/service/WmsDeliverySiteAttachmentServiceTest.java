package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.WmsDeliverySiteAttachment;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteAttachmentRepository;
import ca.gc.hc.sdp.common.dtos.DeliverySiteAttachmentDTO;

public class WmsDeliverySiteAttachmentServiceTest {

	@Mock
	private IWmsDeliverySiteAttachmentRepository repository;

	@InjectMocks
	private WmsDeliverySiteAttachmentService service;

	private WmsDeliverySiteAttachment sampleEntity;
	private DeliverySiteAttachmentDTO sampleDTO;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		sampleEntity = new WmsDeliverySiteAttachment();
		sampleEntity.setAttachmentId(1L);
		sampleEntity.setFileContent("file-contents".getBytes());
		sampleEntity.setMimeType("application/pdf");
		sampleEntity.setCharacterSet("UTF-8");
		sampleEntity.setFileName("test.pdf");
		sampleEntity.setNotes("Test file");
		sampleEntity.setCreatedBy("user1");
		sampleEntity.setLastUpdatedBy("user2");

		sampleDTO = DeliverySiteAttachmentDTO.builder().attachmentId(1L).fileContent("file-contents")
				.mimeType("application/pdf").characterSet("UTF-8").fileName("test.pdf").notes("Test file")
				.createdBy("user1").lastUpdatedBy("user2").creationDate(sampleEntity.getCreationDate())
				.lastUpdateDate(sampleEntity.getLastUpdateDate()).build();
	}

	@Test
	void testFindByIdAndDeliverySiteId_found() {
		when(repository.findById(1L)).thenReturn(Optional.of(sampleEntity));

		Optional<DeliverySiteAttachmentDTO> result = service.findByIdAndDeliverySiteId(1L, 2l);

		assertTrue(result.isPresent());
		assertEquals(1L, result.get().getAttachmentId());
		assertEquals("test.pdf", result.get().getFileName());
		verify(repository).findById(1L);
	}

	@Test
	void testFindByIdAndDeliverySiteId_notFound() {
		when(repository.findById(99L)).thenReturn(Optional.empty());

		Optional<DeliverySiteAttachmentDTO> result = service.findByIdAndDeliverySiteId(99L, 2l);

		assertFalse(result.isPresent());
		verify(repository).findById(99L);
	}

}
