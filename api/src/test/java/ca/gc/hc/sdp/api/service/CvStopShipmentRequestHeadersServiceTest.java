package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.repository.ICvStopShipmentRequestHeadersRepository;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;

public class CvStopShipmentRequestHeadersServiceTest {

	@Mock
	private CvRequestorsService cvRequestorsService;
	@Mock
	private CvRequestorProfilesService cvRequestorProfilesService;
	@Mock
	private CvStopshipRequestDetailsService cvStopshipRequestDetailsService;
	@Mock
	private ICvStopShipmentRequestHeadersRepository iCvStopShipmentRequestHeadersRepository;

	@InjectMocks
	private CvStopShipmentRequestHeadersService cvStopShipmentRequestHeadersService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertDTOtoRequestHeaderEntity() {

		// Create mock RequestHeaderDTO, CvRequestors, CvRequestorProfiles and
		// CvStopshipRequestDetails
		RequestHeaderDTO requestHeaderDTO = new RequestHeaderDTO();
		requestHeaderDTO.setRequestorId("1");
		requestHeaderDTO.setRequestorProfileId("2");

		List<RequestDetailsDTO> requestDetailsDTOs = new ArrayList<>();
		requestDetailsDTOs.add(new RequestDetailsDTO());
		requestHeaderDTO.setRequestDetailsDTOs(requestDetailsDTOs);

		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(1L);

		CvRequestorProfiles cvRequestorProfiles = new CvRequestorProfiles();
		cvRequestorProfiles.setRequestorProfileId(2L);

		CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();

		List<CvStopshipRequestDetails> cvStopshipRequestDetailsList = List.of(cvStopshipRequestDetails);

		// Mock the service calls
		when(cvRequestorsService.findById(1L)).thenReturn(Optional.of(cvRequestors));
		when(cvRequestorProfilesService.findById(2L)).thenReturn(Optional.of(cvRequestorProfiles));
		when(cvStopshipRequestDetailsService.convertDTOtoRequestDetailsEntityList(any(RequestDetailsDTO.class)))
				.thenReturn(cvStopshipRequestDetailsList);

		// Call the service method
		CvStopShipmentRequestHeaders result = cvStopShipmentRequestHeadersService
				.convertDTOtoRequestHeaderEntity(requestHeaderDTO);

		// Validate the results
		assertNotNull(result);
		assertEquals(cvRequestors, result.getCvRequestors());
		assertEquals(cvRequestorProfiles, result.getCvRequestorProfiles());
		assertEquals(cvStopshipRequestDetailsList.size(), result.getCvStopshipRequestDetails().size());

	}

	@Test
	void testFindAllRequestsForUser() {

		// Create mock CvStopShipmentRequestHeaders
		CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = new CvStopShipmentRequestHeaders();
		cvStopShipmentRequestHeaders.setRequestHeaderId(321L);

		// Mock the repository calls
		when(iCvStopShipmentRequestHeadersRepository.findAllRequestsForUser(anyLong()))
				.thenReturn(new ArrayList<>(List.of(cvStopShipmentRequestHeaders)));

		// Call the service
		ArrayList<CvStopShipmentRequestHeaders> actualResults = cvStopShipmentRequestHeadersService
				.findAllRequestsForUser(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
		assertEquals(321L, actualResults.get(0).getRequestHeaderId());
	}

	@Test
	void testGetRequestorDetailsResponse() {

		// Create mock CvStopShipmentRequestHeaders and StopShipmentRequestDTO
		CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = new CvStopShipmentRequestHeaders();
		cvStopShipmentRequestHeaders.setRequestHeaderId(321L);

		StopShipmentRequestDTO stopShipmentRequestDTO = new StopShipmentRequestDTO();
		stopShipmentRequestDTO.setAttribute("Attribute 42");

		// Mock the repository calls
		when(cvStopshipRequestDetailsService.convertEntityToStopShipmentRequestDTOs(any(), anyString()))
				.thenReturn(new ArrayList<StopShipmentRequestDTO>(List.of(stopShipmentRequestDTO)));

		// Call the service
		ResponseEntity<?> actualResults = cvStopShipmentRequestHeadersService
				.getRequestorDetailsResponse(cvStopShipmentRequestHeaders, "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(201, actualResults.getStatusCodeValue());
	}

	@Test
	void testSave() {

		// Create mock CvStopShipmentRequestHeaders
		CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = new CvStopShipmentRequestHeaders();
		cvStopShipmentRequestHeaders.setRequestHeaderId(321L);

		// Mock the repository calls
		when(iCvStopShipmentRequestHeadersRepository.save(any())).thenReturn(cvStopShipmentRequestHeaders);

		// Call the service
		CvStopShipmentRequestHeaders actualResults = cvStopShipmentRequestHeadersService
				.save(cvStopShipmentRequestHeaders);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(321L, actualResults.getRequestHeaderId());
	}
}
