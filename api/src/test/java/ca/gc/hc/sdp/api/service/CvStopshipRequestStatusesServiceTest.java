package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestStatuses;
import ca.gc.hc.sdp.api.repository.ICvStopshipRequestStatusesRepository;

public class CvStopshipRequestStatusesServiceTest {

	@Mock
	private ICvStopshipRequestStatusesRepository iCvStopshipRequestStatusesRepository;

	@InjectMocks
	private CvStopshipRequestStatusesService cvStopshipRequestStatusesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvStopshipRequestStatuses
		CvStopshipRequestStatuses cvStopshipRequestStatuses = new CvStopshipRequestStatuses();
		cvStopshipRequestStatuses.setRequestStatusId(492L);

		// Mock the repository
		when(iCvStopshipRequestStatusesRepository.findById(anyLong()))
				.thenReturn(Optional.of(cvStopshipRequestStatuses));

		// Call the service
		Optional<CvStopshipRequestStatuses> actualResults = cvStopshipRequestStatusesService.findById(765L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(492L, actualResults.get().getRequestStatusId());
	}
}
