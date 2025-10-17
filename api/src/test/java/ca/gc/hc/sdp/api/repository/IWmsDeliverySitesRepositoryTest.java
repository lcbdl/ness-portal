package ca.gc.hc.sdp.api.repository;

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

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;

@DataJpaTest
@Sql({"/wms-organizations-test-data.sql", "/wms-provinces-test-data.sql", "/provinces-test-data.sql", "/requestor.sql",
		"/delivery-sites-test-data.sql", "/delivery-site-contacts-test-data.sql"})
@EntityScan("ca.gc.hc.sdp.api.entity")
public class IWmsDeliverySitesRepositoryTest {

	@Autowired
	private IWmsDeliverySiteRepository repo;

	@Autowired
	private IWmsDeliverySiteContactRepository contactRepo;

	private WmsDeliverySite newSite;

	@BeforeEach
	void setUp() {
		newSite = new WmsDeliverySite();
		newSite.setDeliverySiteNameEng("New Test Site");
		newSite.setDeliverySiteNameFrc("Nouveau site de test");
	}

	@Test
	void testCreate() {
		WmsDeliverySite saved = repo.save(newSite);
		assertNotNull(saved.getDeliverySiteId());
		assertEquals("New Test Site", saved.getDeliverySiteNameEng());
	}

	@Test
	void testReadById() {
		Optional<WmsDeliverySite> site = repo.findById(1L);
		assertTrue(site.isPresent());
		assertEquals("Test Delivery Site", site.get().getDeliverySiteNameEng());
	}

	@Test
	void testReadAll() {
		List<WmsDeliverySite> sites = repo.findAll();
		assertFalse(sites.isEmpty());
	}

	@Test
	void testUpdate() {
		WmsDeliverySite saved = repo.save(newSite);
		saved.setDeliverySiteNameEng("Updated Site Name");
		WmsDeliverySite updated = repo.save(saved);
		assertEquals("Updated Site Name", updated.getDeliverySiteNameEng());
	}

	@Test
	void testDeleteById() {
		WmsDeliverySite saved = repo.save(newSite);
		Long id = saved.getDeliverySiteId();
		repo.deleteById(id);
		assertFalse(repo.findById(id).isPresent());
	}

	@Test
	void testDelete() {
		WmsDeliverySite saved = repo.save(newSite);
		repo.delete(saved);
		assertFalse(repo.findById(saved.getDeliverySiteId()).isPresent());
	}

	@Test
	void testDeleteAll() {
		repo.save(newSite);
		// Delete child contacts first to avoid FK constraint violation
		contactRepo.deleteAll();

		repo.deleteAll();
		assertTrue(repo.findAll().isEmpty(), "All delivery sites should be deleted");
	}
}
