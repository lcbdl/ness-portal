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
import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;

@DataJpaTest
@Sql({"/wms-organizations-test-data.sql", "/wms-provinces-test-data.sql", "/delivery-sites-test-data.sql",
		"/delivery-site-contacts-test-data.sql"})
@EntityScan("ca.gc.hc.sdp.api.entity")
public class IWmsDeliverySiteContactsRepositoryTest {

	@Autowired
	private IWmsDeliverySiteContactRepository repo;

	@Autowired
	private IWmsDeliverySiteRepository deliverySiteRepo;

	private WmsDeliverySiteContact newContact;

	@BeforeEach
	void setUp() {
		WmsDeliverySite site = deliverySiteRepo.findById(1L).orElseThrow();

		newContact = new WmsDeliverySiteContact();
		newContact.setContactName("Jane Smith");
		newContact.setEmailAddress("jane.smith@example.com");
		newContact.setPhoneNumber("123-456-7890");
		newContact.setDeliverySite(site); // Set foreign key relationship
	}

	@Test
	void testCreate() {
		WmsDeliverySiteContact saved = repo.save(newContact);
		assertNotNull(saved.getDeliverySiteContactId());
		assertEquals("Jane Smith", saved.getContactName());
	}

	@Test
	void testFindById() {
		Optional<WmsDeliverySiteContact> contact = repo.findById(1L);
		assertTrue(contact.isPresent());
		assertEquals("John Doe", contact.get().getContactName());
	}

	@Test
	void testFindAll() {
		List<WmsDeliverySiteContact> contacts = repo.findAll();
		assertFalse(contacts.isEmpty());
	}

	@Test
	void testUpdate() {
		WmsDeliverySiteContact saved = repo.save(newContact);
		saved.setContactName("Updated Name");
		WmsDeliverySiteContact updated = repo.save(saved);
		assertEquals("Updated Name", updated.getContactName());
	}

	@Test
	void testDeleteById() {
		WmsDeliverySiteContact saved = repo.save(newContact);
		Long id = saved.getDeliverySiteContactId();
		repo.deleteById(id);
		assertFalse(repo.findById(id).isPresent());
	}

	@Test
	void testDelete() {
		WmsDeliverySiteContact saved = repo.save(newContact);
		repo.delete(saved);
		assertFalse(repo.findById(saved.getDeliverySiteContactId()).isPresent());
	}

	@Test
	void testDeleteAll() {
		repo.save(newContact);
		repo.deleteAll();
		assertTrue(repo.findAll().isEmpty());
	}
}
