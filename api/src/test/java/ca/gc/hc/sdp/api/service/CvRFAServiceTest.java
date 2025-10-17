package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvRequests;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestsRepository;
import ca.gc.hc.sdp.common.dtos.RFAAssetDTO;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;

public class CvRFAServiceTest {

	@Mock
	private ICvRequestHeadersRepository iCvRequestHeadersRepository;
	@Mock
	private ICvRequestsRepository iCvRequestsRepository;
	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;

	@InjectMocks
	private CvRFAService cvRFAService;

	private RFASubmissionDTO rFASubmissionDTO;
	private CvRequestHeaders cvRequestHeaders;
	private CvRequests cvRequests;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		// Create mock RFASubmissionDTO, RFAAssetDTO, cvRequestHeaders, cvRequests
		RFAAssetDTO assetDTO = new RFAAssetDTO();
		assetDTO.setMasterListId(123L);

		rFASubmissionDTO = new RFASubmissionDTO();
		rFASubmissionDTO.setRequestorId("123");
		rFASubmissionDTO.setContactName("John Doe");
		rFASubmissionDTO.setContactEmail("john.doe@example.com");
		rFASubmissionDTO.setContactPhoneNumber("123-456-7890");
		rFASubmissionDTO.setRequestoriProvinceAuthority("Authority");
		rFASubmissionDTO.setReceiverName("Receiver");
		rFASubmissionDTO.setReceiverPhoneNumber("987-654-3210");
		rFASubmissionDTO.setStreetNumber("123");
		rFASubmissionDTO.setStreetName("Street Name");
		rFASubmissionDTO.setCity("City");
		rFASubmissionDTO.setProvinceId(1L);
		rFASubmissionDTO.setPostalCode("12345");
		rFASubmissionDTO.setNeedDate("2025-03-28");
		rFASubmissionDTO.setAssetDTOs(List.of(assetDTO));

		cvRequestHeaders = new CvRequestHeaders();
		cvRequests = new CvRequests();
	}

	@Test
	void testSave() throws ParseException {

		// Mock repository calls
		when(iCvRequestHeadersRepository.save(any(CvRequestHeaders.class))).thenReturn(cvRequestHeaders);
		when(iCvRequestsRepository.save(any())).thenReturn(cvRequests);

		// Call service method
		RFAResponseDTO actualResults = cvRFAService.save(rFASubmissionDTO);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(cvRequestHeaders.getRequestHeaderId(), actualResults.getRequestHeaderId());

	}

	@Test
	void testSave2() throws ParseException {

		// Create mock CvRequestors
		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(123L);

		// Mock repository calls
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestors));
		when(iCvRequestHeadersRepository.save(any(CvRequestHeaders.class))).thenReturn(cvRequestHeaders);
		when(iCvRequestsRepository.save(any(CvRequests.class))).thenReturn(cvRequests);

		// Call service method
		RFAResponseDTO result = cvRFAService.save(123L, rFASubmissionDTO);

		// Validate the results
		assertNotNull(result);
		assertEquals(cvRequestHeaders.getRequestHeaderId(), result.getRequestHeaderId());

	}
}
