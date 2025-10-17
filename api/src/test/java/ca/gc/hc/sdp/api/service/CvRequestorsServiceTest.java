package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;

public class CvRequestorsServiceTest {

	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;

	@InjectMocks
	private CvRequestorsService cvRequestorsService;

	private CvRequestors cvRequestors;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		// Create mock CvRequestors
		cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(321L);
	}

	@Test
	void testConvertToCodeDescriptionDTO() {

		// Call the service method
		CodeDescriptionDTO actualResultsEng = cvRequestorsService.convertToCodeDescriptionDTO(cvRequestors, "en");
		CodeDescriptionDTO actualResultsFrc = cvRequestorsService.convertToCodeDescriptionDTO(cvRequestors, "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("321", actualResultsEng.getCode());

		assertNotNull(actualResultsFrc);
		assertEquals("321", actualResultsFrc.getCode());
	}

	@Test
	void testFindAll() {

		// Mock the repository
		when(iCvRequestorsRepository.findAllVisibleByOrderByRequestorNameFrcAsc()).thenReturn(List.of(cvRequestors));
		when(iCvRequestorsRepository.findAllVisibleByOrderByRequestorNameEngAsc()).thenReturn(List.of(cvRequestors));

		// Call the service method
		List<RequestorsDTO> actualResultsEng = cvRequestorsService.findAll("en");
		List<RequestorsDTO> actualResultsFrc = cvRequestorsService.findAll("fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("321", actualResultsEng.get(0).getRequestorId());

		assertNotNull(actualResultsFrc);
		assertEquals("321", actualResultsFrc.get(0).getRequestorId());
	}

	@Test
	void testFindById() {

		// Mock the repository
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestors));

		// Call the service method
		Optional<CvRequestors> actualResults = cvRequestorsService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(321L), actualResults.get().getRequestorId());
	}
}
