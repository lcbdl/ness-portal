package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.WmsDeliverySiteContact;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteContactRepository;
import ca.gc.hc.sdp.common.dtos.DeliverySiteContactDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;

public class WmsDeliverySiteContactsServiceTest {

	@Mock
	private IWmsDeliverySiteContactRepository repository;

	@InjectMocks
	private WmsDeliverySiteContactService service;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this); // Initializes @Mock and @InjectMocks
	}

	@Test
	public void testFindById_whenExists_returnsContact() {
		WmsDeliverySiteContact mockContact = new WmsDeliverySiteContact();
		mockContact.setDeliverySiteContactId(1L);
		mockContact.setContactName("John Smith");

		when(repository.findById(1L)).thenReturn(Optional.of(mockContact));

		Optional<DeliverySiteContactDTO> result = service.findById(1L);

		assertTrue(result.isPresent());
		assertEquals("John Smith", result.get().getContactName());
	}

	@Test
	public void testFindAll_returnsListOfContacts() {
		WmsDeliverySiteContact c1 = new WmsDeliverySiteContact();
		WmsDeliverySiteContact c2 = new WmsDeliverySiteContact();
		when(repository.findAll()).thenReturn(List.of(c1, c2));

		List<DeliverySiteContactDTO> result = service.findAll();

		assertEquals(2, result.size());
	}

	@Test
	public void testSave_returnsSavedContact() {
		DeliverySiteContactDTO dtoContact = new DeliverySiteContactDTO();
		dtoContact.setContactName("Jane Doe");
		dtoContact.setPrimaryFlag("Y");
		dtoContact.setPhoneNumber("6135551234");
		dtoContact.setExtension("123");
		dtoContact.setEmailAddress("jane.doe@example.com");
		dtoContact.setActivityEndDate(Date.valueOf(LocalDate.of(2025, 12, 31)));
		dtoContact.setCreatedBy("TEST_CREATOR");
		dtoContact.setCreationDate(Date.valueOf(LocalDate.of(2025, 1, 1)));
		dtoContact.setLastUpdatedBy("TEST_UPDATER");
		dtoContact.setLastUpdateDate(Date.valueOf(LocalDate.of(2025, 7, 3)));

		DeliverySiteDTO deliverySiteDTO = new DeliverySiteDTO();
		deliverySiteDTO.setDeliverySiteId(42L);
		dtoContact.setDeliverySite(deliverySiteDTO);

		WmsDeliverySiteContact savedEntity = new WmsDeliverySiteContact();
		savedEntity.setContactName("Jane Doe");

		when(repository.save(any(WmsDeliverySiteContact.class))).thenReturn(savedEntity);

		DeliverySiteContactDTO result = service.save(dtoContact);

		assertNotNull(result);
		assertEquals("Jane Doe", result.getContactName());
		verify(repository, times(1)).save(any(WmsDeliverySiteContact.class));
	}

	@Test
	public void testDeleteById_executesWithoutError() {
		Long id = 1L;

		doNothing().when(repository).deleteById(id);

		service.deleteById(id);

		verify(repository, times(1)).deleteById(id);
	}
}
