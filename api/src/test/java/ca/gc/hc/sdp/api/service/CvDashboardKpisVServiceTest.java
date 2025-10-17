package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.*;
import org.springframework.http.ResponseEntity;

import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;
import ca.gc.hc.sdp.api.repository.ICVPortalAnnouncementsRepository;
import ca.gc.hc.sdp.api.repository.ICvDashboardKpisVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.DashboardKpisDTO;

public class CvDashboardKpisVServiceTest {

	@Mock
	private ICvDashboardKpisVRepository iCvDashboardKpisVRepository;
	@Mock
	private ICVPortalAnnouncementsRepository iCVPortalAnnouncementsRepository;

	@InjectMocks
	private CvDashboardKpisVService cvDashboardKpisVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToCvDashboardKpissDTOs() {

		// Create mock CvDashboardKpisV
		CvDashboardKpisV cvDashboardKpisV = new CvDashboardKpisV();
		cvDashboardKpisV.setRequestorId(1L);
		cvDashboardKpisV.setActiveStopShipments(1L);
		cvDashboardKpisV.setUpcomingAllocations(12L);

		// Call the Service
		DashboardKpisDTO actualResult = cvDashboardKpisVService.convertEntityToCvDashboardKpissDTOs(cvDashboardKpisV,
				CommonConstants.ENGLISH);

		// Verify the result
		assertNotNull(actualResult);
		assertEquals("1", actualResult.getActiveStopShipments());
		assertEquals("12", actualResult.getUpcomingAllocations());
	}

	@Test
	void testFindCvDashboardKpisByRequestorId() {

		// Create mock CvDashboardKpisV
		CvDashboardKpisV cvDashboardKpisV = new CvDashboardKpisV();
		cvDashboardKpisV.setRequestorId(1L);

		// Mock repository call
		when(iCvDashboardKpisVRepository.findCvDashboardKpisByRequestorId(anyLong())).thenReturn(cvDashboardKpisV);

		// Call the Service
		CvDashboardKpisV actualResult = cvDashboardKpisVService.findCvDashboardKpisByRequestorId(1L);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(Long.valueOf(1L), actualResult.getRequestorId());

		// Verify the Repository was called once
		verify(iCvDashboardKpisVRepository, times(1)).findCvDashboardKpisByRequestorId(anyLong());
	}

	@Test
	void testGetCvDashboardKpisResponse() {

		// Create mock CvDashboardKpisV
		CvDashboardKpisV cvDashboardKpisV = new CvDashboardKpisV();
		cvDashboardKpisV.setRequestorId(1L);
		cvDashboardKpisV.setActiveStopShipments(1L);
		cvDashboardKpisV.setUpcomingAllocations(12L);

		// Call the Service
		ResponseEntity<?> actualResult = cvDashboardKpisVService.getCvDashboardKpisResponse(cvDashboardKpisV,
				CommonConstants.ENGLISH);

		// Verify the result
		assertNotNull(actualResult);
		assertNotNull(actualResult.getBody());
		assertEquals(200, actualResult.getStatusCode().value());
	}
}
