package ca.gc.hc.sdp.api.service;

import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.repository.ICvPortalActivitiesRepository;
import ca.gc.hc.sdp.common.dtos.PortalActivitiesDTO;

public class CvPortalActivitiesServiceTest {

	@Mock
	private ICvPortalActivitiesRepository iCvPortalActivitiesRepository;

	@InjectMocks
	private CvPortalActivitiesService cvPortalActivitiesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testSave() {

		// Create mock PortalActivitiesDTO
		PortalActivitiesDTO portalActivitiesDTO = new PortalActivitiesDTO();
		portalActivitiesDTO.setBrowser("ResponseHub");
		portalActivitiesDTO.setLoggedTime("2025-02-12 00:00:00.000000000");

		// Mock the repository call
		when(iCvPortalActivitiesRepository.save(any())).thenAnswer(invocation -> invocation.getArgument(0));

		// Call the service method
		cvPortalActivitiesService.save(portalActivitiesDTO);

		// Verify the method was called
		verify(iCvPortalActivitiesRepository, times(1)).save(any());
	}
}
