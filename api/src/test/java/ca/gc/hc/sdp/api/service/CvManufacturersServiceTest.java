package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvManufacturers;
import ca.gc.hc.sdp.api.repository.ICvManufacturersRepository;

public class CvManufacturersServiceTest {

	@Mock
	private ICvManufacturersRepository iCvManufacturersRepository;

	@InjectMocks
	private CvManufacturersService cvManufacturersService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvManufacturers
		CvManufacturers cvManufacturers1 = new CvManufacturers();
		cvManufacturers1.setManufacturerId(1L);
		cvManufacturers1.setManufacturerNameEng("Manufacturer Eng");
		cvManufacturers1.setManufacturerNameFrc("Manufacturer Frc");

		// Set as Optional
		Optional<CvManufacturers> cvManufacturersOptional = Optional.of(cvManufacturers1);

		// Mock repository call
		when(iCvManufacturersRepository.findById(anyLong())).thenReturn(cvManufacturersOptional);

		// Call the service
		Optional<CvManufacturers> actualResult = cvManufacturersService.findById(1L);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(1, actualResult.get().getManufacturerId());
		assertEquals("Manufacturer Eng", actualResult.get().getManufacturerNameEng());
		assertEquals("Manufacturer Frc", actualResult.get().getManufacturerNameFrc());
	}

	@Test
	void testFindManufacturers() {

		// Set mock variables
		Map<String, String> requestParams = new HashMap<>();

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(
				new Object[]{"123", "456", null, "789",
						"findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc", "fr"},
				new Object[]{"123", "456", null, "789",
						"findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng", "en"},
				new Object[]{"123", null, null, "789", "findManufacturersByProductCategoryAndProductQualitiesFrc",
						"fr"},
				new Object[]{"123", null, null, "789", "findManufacturersByProductCategoryAndProductQualitiesEng",
						"en"},
				new Object[]{null, "456", "789", "123",
						"findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc", "fr"},
				new Object[]{null, "456", "789", "123",
						"findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng", "en"},
				new Object[]{null, null, "789", "123", "findManufacturersByProductTypeAndProductQualitiesFrc", "fr"},
				new Object[]{null, null, "789", "123", "findManufacturersByProductTypeAndProductQualitiesEng", "en"},
				new Object[]{null, "456", null, "789", "findManufacturersByProductSizesAndProductQualitiesFrc", "fr"},
				new Object[]{null, "456", null, "789", "findManufacturersByProductSizesAndProductQualitiesEng", "en"},
				new Object[]{null, null, null, "789", "findManufacturersByProductQualitiesFrc", "fr"},
				new Object[]{null, null, null, "789", "findManufacturersByProductQualitiesEng", "en"},
				new Object[]{"123", "456", null, null, "findManufacturersByProductCategoryAndProductSizesFrc", "fr"},
				new Object[]{"123", "456", null, null, "findManufacturersByProductCategoryAndProductSizesEng", "en"},
				new Object[]{"123", null, null, null, "findManufacturersByProductCategoryFrc", "fr"},
				new Object[]{"123", null, null, null, "findManufacturersByProductCategoryEng", "en"},
				new Object[]{null, "456", "789", null, "findManufacturersByProductTypeAndProductSizesFrc", "fr"},
				new Object[]{null, "456", "789", null, "findManufacturersByProductTypeAndProductSizesEng", "en"},
				new Object[]{null, null, "789", null, "findManufacturersByProductTypeFrc", "fr"},
				new Object[]{null, null, "789", null, "findManufacturersByProductTypeEng", "en"},
				new Object[]{null, "456", null, null, "findManufacturersByProductSizesFrc", "fr"},
				new Object[]{null, "456", null, null, "findManufacturersByProductSizesEng", "en"},
				new Object[]{null, null, null, null, "findManufacturersFrc", "fr"},
				new Object[]{null, null, null, null, "findManufacturersEng", "en"});

		// Loop through each test case
		for (Object[] testCase : testCases) {

			String productCategoryId = (String) testCase[0];
			String productSizeId = (String) testCase[1];
			String productTypeId = (String) testCase[2];
			String productQualityId = (String) testCase[3];
			String expectedMethod = (String) testCase[4];
			String language = (String) testCase[5];

			List<Map<String, Object>> mockResults = new ArrayList<>();
			mockResults.add(Map.of("productCategoryId", productCategoryId != null ? productCategoryId : "",
					"productSizeId", productSizeId != null ? productSizeId : "", "productTypeId",
					productTypeId != null ? productTypeId : "", "productQualityId",
					productQualityId != null ? productQualityId : ""));

			requestParams.put("productCategoryId", productCategoryId);
			requestParams.put("productSizeId", productSizeId);
			requestParams.put("productTypeId", productTypeId);
			requestParams.put("productQualityId", productQualityId);

			// Mock repository behavior
			switch (expectedMethod) {
				case "findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc" :
					when(iCvManufacturersRepository
							.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng" :
					when(iCvManufacturersRepository
							.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryAndProductQualitiesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryAndProductQualitiesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryAndProductQualitiesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryAndProductQualitiesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc(
							anyLong(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng(
							anyLong(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductQualitiesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductQualitiesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductQualitiesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductQualitiesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductSizesAndProductQualitiesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductSizesAndProductQualitiesFrc(anyList(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductSizesAndProductQualitiesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductSizesAndProductQualitiesEng(anyList(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductQualitiesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductQualitiesFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductQualitiesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductQualitiesEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryAndProductSizesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryAndProductSizesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryAndProductSizesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryAndProductSizesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductCategoryEng" :
					when(iCvManufacturersRepository.findManufacturersByProductCategoryEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductSizesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeAndProductSizesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductTypeEng" :
					when(iCvManufacturersRepository.findManufacturersByProductTypeEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductSizesFrc" :
					when(iCvManufacturersRepository.findManufacturersByProductSizesFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersByProductSizesEng" :
					when(iCvManufacturersRepository.findManufacturersByProductSizesEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "findManufacturersFrc" :
					when(iCvManufacturersRepository.findManufacturersFrc()).thenReturn(mockResults);
					break;
				case "findManufacturersEng" :
					when(iCvManufacturersRepository.findManufacturersEng()).thenReturn(mockResults);
					break;
			}

			// Call the service method
			List<Map<String, Object>> actualResults = cvManufacturersService.findManufacturers(requestParams, language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.size());
		}
	}
}
