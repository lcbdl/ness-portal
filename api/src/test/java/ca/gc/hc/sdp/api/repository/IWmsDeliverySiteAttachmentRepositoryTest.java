
package ca.gc.hc.sdp.api.repository;

import static org.junit.jupiter.api.Assertions.assertArrayEquals;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.WmsDeliverySiteAttachment;

@DataJpaTest
@Sql({"/wms-organizations-test-data.sql", "/wms-provinces-test-data.sql", "/provinces-test-data.sql", "/requestor.sql",
		"/delivery-sites-test-data.sql", "/delivery-site-attachments-test-data.sql"})
@EntityScan("ca.gc.hc.sdp.api.entity")
public class IWmsDeliverySiteAttachmentRepositoryTest {

	@Autowired
	private IWmsDeliverySiteAttachmentRepository repo;

	private WmsDeliverySiteAttachment newAttachment;

	@BeforeEach
	void setUp() {
		newAttachment = new WmsDeliverySiteAttachment();
		newAttachment.setFileName("example.txt");
		newAttachment.setMimeType("text/plain");
		newAttachment.setFileContent("Test file content".getBytes());
	}

	@Test
	void testCreate() {
		WmsDeliverySiteAttachment saved = repo.save(newAttachment);
		assertNotNull(saved.getAttachmentId());
		assertEquals("example.txt", saved.getFileName());
		assertEquals("text/plain", saved.getMimeType());
		assertArrayEquals("Test file content".getBytes(), saved.getFileContent());
	}

	@Test
	void testReadById() {
		Optional<WmsDeliverySiteAttachment> found = repo.findById(1001L);
		assertTrue(found.isPresent());
		assertNotNull(found.get().getFileName());
	}

	@Test
	void testReadAll() {
		List<WmsDeliverySiteAttachment> attachments = repo.findAll();
		assertFalse(attachments.isEmpty());
	}

	@Test
	void testUpdate() {
		WmsDeliverySiteAttachment saved = repo.save(newAttachment);
		saved.setFileName("updated.txt");
		WmsDeliverySiteAttachment updated = repo.save(saved);
		assertEquals("updated.txt", updated.getFileName());
	}

	@Test
	void testDeleteById() {
		WmsDeliverySiteAttachment saved = repo.save(newAttachment);
		Long id = saved.getAttachmentId();
		repo.deleteById(id);
		assertFalse(repo.findById(id).isPresent());
	}

	@Test
	void testDelete() {
		WmsDeliverySiteAttachment saved = repo.save(newAttachment);
		repo.delete(saved);
		assertFalse(repo.findById(saved.getAttachmentId()).isPresent());
	}

	@Test
	void testDeleteAll() {
		repo.save(newAttachment);
		repo.deleteAll();
		assertTrue(repo.findAll().isEmpty(), "All attachments should be deleted");
	}
}
