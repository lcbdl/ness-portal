package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.Mockito.*;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvEventTypes;
import ca.gc.hc.sdp.api.repository.ICvEventTypesRepository;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;

public class CvEventTypesServiceTest {

	@Mock
	private ICvEventTypesRepository iCvEventTypesRepository;
	@InjectMocks
	private CvEventTypesService cvEventTypesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testGetAllEventTypes() {

		// Create mock CvEventTypes
		CvEventTypes cvEventTypes1 = new CvEventTypes();
		cvEventTypes1.setEventTypeId(1L);

		CvEventTypes cvEventTypes2 = new CvEventTypes();
		cvEventTypes2.setEventTypeId(2L);

		List<CvEventTypes> cvEventTypes = List.of(cvEventTypes1, cvEventTypes2);

		// Mock the Repository
		when(iCvEventTypesRepository.findAll()).thenReturn(cvEventTypes);

		// Call the Service
		List<EventTypesDTO> actualResults = cvEventTypesService.getAllEventTypes();

		// Validate the reults
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(1L), actualResults.get(0).getEventTypeId());
		assertEquals(Long.valueOf(2L), actualResults.get(1).getEventTypeId());

		// Verify the repository was called once
		verify(iCvEventTypesRepository, times(1)).findAll();
	}
}
