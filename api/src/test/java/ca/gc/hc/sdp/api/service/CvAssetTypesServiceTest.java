package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.repository.ICvAssetTypesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

import org.springframework.test.util.ReflectionTestUtils;

public class CvAssetTypesServiceTest {

	@Mock
	private ICvAssetTypesRepository iCvAssetTypesRepository;

	@InjectMocks
	private CvAssetTypesService service;
	private CvAssetTypes testAssetType;

	@BeforeEach
	void setUp() {
		// Initialize Mocks
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {
		// Create fake entities
		testAssetType = new CvAssetTypes();
		ReflectionTestUtils.setField(testAssetType, "assetTypeId", 1L);

		// Mock repository call
		when(iCvAssetTypesRepository.findById(1L)).thenReturn(Optional.of(testAssetType));

		// Call the service method
		Optional<CvAssetTypes> result = service.findById(1L);

		// Validate the result
		assertTrue(result.isPresent());
		assertEquals(1L, result.get().getAssetTypeId());

		// Verify repository method was called
		verify(iCvAssetTypesRepository, times(1)).findById(1L);

	}

	@Test
	void testFindProductTypesWithParams() {

		// Set input params and expected results
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put(CommonConstants.FIELD_MANUFACTURER_ID, "123");

		List<Map<String, Object>> expectedProductTypes = List.of(Map.of("productType", "Type1"),
				Map.of("productType", "Type2"));

		// Mock repository call
		when(iCvAssetTypesRepository.findProductTypesByManufacturerIdFrc(anyLong())).thenReturn(expectedProductTypes);
		when(iCvAssetTypesRepository.findProductTypesByManufacturerIdEng(anyLong())).thenReturn(expectedProductTypes);

		// Call the service method
		List<Map<String, Object>> actualProductTypesEng = service.findProductTypes(requestParams,
				CommonConstants.ENGLISH);
		List<Map<String, Object>> actualProductTypesFrc = service.findProductTypes(requestParams,
				CommonConstants.FRENCH);

		// Validate the result
		assertNotNull(actualProductTypesEng);
		assertEquals(expectedProductTypes, actualProductTypesEng);

		assertNotNull(actualProductTypesFrc);
		assertEquals(expectedProductTypes, actualProductTypesFrc);

		// Verify the repository method was called
		verify(iCvAssetTypesRepository, times(1)).findProductTypesByManufacturerIdFrc(anyLong());
		verify(iCvAssetTypesRepository, times(1)).findProductTypesByManufacturerIdEng(anyLong());
	}

	@Test
	void testFindProductTypesWithoutParams() {
		// Set input params and expected results
		Map<String, String> requestParams = new HashMap<>();

		List<Map<String, Object>> expectedProductTypes = List.of(Map.of("productType", "Type1"),
				Map.of("productType", "Type2"));

		// Mock repository call
		when(iCvAssetTypesRepository.findProductTypesFrc()).thenReturn(expectedProductTypes);
		when(iCvAssetTypesRepository.findProductTypesEng()).thenReturn(expectedProductTypes);

		// Call the service method
		List<Map<String, Object>> actualProductTypesEng = service.findProductTypes(requestParams,
				CommonConstants.ENGLISH);
		List<Map<String, Object>> actualProductTypesFrc = service.findProductTypes(requestParams,
				CommonConstants.FRENCH);

		// Validate the result
		assertNotNull(actualProductTypesEng);
		assertEquals(expectedProductTypes, actualProductTypesEng);

		assertNotNull(actualProductTypesFrc);
		assertEquals(expectedProductTypes, actualProductTypesFrc);

		// Verify the repository method was called
		verify(iCvAssetTypesRepository, times(1)).findProductTypesFrc();
		verify(iCvAssetTypesRepository, times(1)).findProductTypesEng();
	}
}
