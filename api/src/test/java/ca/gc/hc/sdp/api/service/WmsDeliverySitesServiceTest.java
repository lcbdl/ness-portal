package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.doNothing;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;
import ca.gc.hc.sdp.api.repository.IWmsDeliverySiteRepository;
import ca.gc.hc.sdp.common.dtos.DeliverySiteDTO;
import ca.gc.hc.sdp.common.dtos.DeliverySiteRequestDTO;

public class WmsDeliverySitesServiceTest {

	@Mock
	private IWmsDeliverySiteRepository repository;

	@InjectMocks
	private WmsDeliverySiteService service;

	@BeforeEach
	public void setUp() {
		MockitoAnnotations.openMocks(this); // Sets up mocks and injects them
	}

	@Test
	public void testFindById_whenExists_returnsSite() {
		WmsDeliverySite site = new WmsDeliverySite();
		site.setDeliverySiteId(100L);
		site.setDeliverySiteNameEng("Main Depot");

		when(repository.findById(100L)).thenReturn(Optional.of(site));

		Optional<DeliverySiteDTO> result = service.findById(100L);

		assertTrue(result.isPresent());
		assertEquals("Main Depot", result.get().getDeliverySiteNameEng());
	}

	@Test
	public void testFindAll_returnsListOfSites() {
		Long requestorId = 11l;
		WmsDeliverySite site1 = new WmsDeliverySite();
		WmsDeliverySite site2 = new WmsDeliverySite();
		when(repository.findAllWithRequestorAndProvince(requestorId)).thenReturn(List.of(site1, site2));

		List<DeliverySiteDTO> result = service.findAllByRequestorId(requestorId);

		assertEquals(2, result.size());
	}

	@Test
	public void testSave_returnsSavedSite() {
		DeliverySiteRequestDTO dtoSite = new DeliverySiteRequestDTO();
		dtoSite.setDeliverySiteName("North Warehouse");

		when(repository.save(any(WmsDeliverySite.class))).thenAnswer(invocation -> invocation.getArgument(0));

		DeliverySiteDTO result = service.create(dtoSite);

		assertNotNull(result);
		assertEquals("North Warehouse", result.getDeliverySiteNameEng());
	}

	@Test
	public void testDeleteById_executesWithoutError() {
		Long id = 200L;

		doNothing().when(repository).deleteById(id);

		service.deleteById(id);

		verify(repository, times(1)).deleteById(id);
	}
}
