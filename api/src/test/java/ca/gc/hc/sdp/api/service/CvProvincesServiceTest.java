package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.Mockito.when;

import java.util.List;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvProvinces;
import ca.gc.hc.sdp.api.repository.ICvProvincesRepository;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;

public class CvProvincesServiceTest {

	@Mock
	private ICvProvincesRepository cvProvincesRepository;

	@InjectMocks
	private CvProvincesService cvProvincesService;

	private CvProvinces cvProvinces;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		// Create mock CvProvinces
		cvProvinces = new CvProvinces();
		cvProvinces.setProvinceId(123L);
		cvProvinces.setProvinceEng("Province Eng");
		cvProvinces.setProvinceFrc("Province Frc");
	}

	@Test
	void testConvertToCodeDescriptionDTO() {

		// Call the service method
		CodeDescriptionDTO actualResultsEng = cvProvincesService.convertToCodeDescriptionDTO(cvProvinces, "en");
		CodeDescriptionDTO actualResultsFrc = cvProvincesService.convertToCodeDescriptionDTO(cvProvinces, "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals("Province Eng", actualResultsEng.getDescription());
		assertEquals("Province Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertToDTOList() {

		// Call the service method
		List<CodeDescriptionDTO> actualResultsEng = cvProvincesService.convertToDTOList(List.of(cvProvinces), "en");
		List<CodeDescriptionDTO> actualResultsFrc = cvProvincesService.convertToDTOList(List.of(cvProvinces), "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals("Province Eng", actualResultsEng.get(0).getDescription());
		assertEquals("Province Frc", actualResultsFrc.get(0).getDescription());

	}

	@Test
	void testFindAllProvinces() {

		// Mock the repository call
		when(cvProvincesRepository.findAll()).thenReturn(List.of(cvProvinces));

		// Call the service method
		List<CvProvinces> actualResults = cvProvincesService.findAllProvinces();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(123), actualResults.get(0).getProvinceId());
	}

	@Test
	void testGetProvinceName() {

		// Call the service method
		String actualResultsEng = cvProvincesService.getProvinceName(cvProvinces, "en");
		String actualResultsFrc = cvProvincesService.getProvinceName(cvProvinces, "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals("Province Eng", actualResultsEng);
		assertEquals("Province Frc", actualResultsFrc);

	}
}
