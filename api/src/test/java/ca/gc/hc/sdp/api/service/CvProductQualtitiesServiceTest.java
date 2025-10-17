package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.anyList;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.text.ParseException;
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

import ca.gc.hc.sdp.api.entity.CvProductQualtities;
import ca.gc.hc.sdp.api.repository.ICvProductQualtitiesRepository;

public class CvProductQualtitiesServiceTest {

	@Mock
	private ICvProductQualtitiesRepository iCvProductQualtitiesRepository;

	@InjectMocks
	private CvProductQualtitiesService cvProductQualtitiesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvProductQualtities
		CvProductQualtities cvProductQualtities = new CvProductQualtities();
		cvProductQualtities.setProductQualityId(456L);
		cvProductQualtities.setDescriptionEng("Description Eng");
		cvProductQualtities.setDescriptionFrc("Description Frc");

		// Mock the repository call
		when(iCvProductQualtitiesRepository.findById(anyLong())).thenReturn(Optional.of(cvProductQualtities));

		// Call the service method
		Optional<CvProductQualtities> actualResults = cvProductQualtitiesService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(456), actualResults.get().getProductQualityId());
		assertEquals("Description Eng", actualResults.get().getDescriptionEng());
		assertEquals("Description Frc", actualResults.get().getDescriptionFrc());

	}

	@Test
	void findProductQualities() throws ParseException {

		// Set mock variables
		Map<String, String> requestParams = new HashMap<>();

		// Create the test cases for dates
		List<Object[]> testCases = Arrays.asList(
				// Mapping {productCategoryId, productSizeId, productTypeId, manufacturerId,
				// expectedMethod, language}
				new Object[]{"123", "345", null, "789", "manufacturerCategorySizesFrc", "fr"},
				new Object[]{"123", "345", null, "789", "manufacturerCategorySizesEng", "en"},
				new Object[]{null, "345", "567", "789", "manufacturerTypeSizesFrc", "fr"},
				new Object[]{null, "345", "567", "789", "manufacturerTypeSizesEng", "en"},
				new Object[]{"123", null, null, "789", "manufacturerCategoryFrc", "fr"},
				new Object[]{"123", null, null, "789", "manufacturerCategoryEng", "en"},
				new Object[]{null, null, "567", "789", "manufacturerTypeFrc", "fr"},
				new Object[]{null, null, "567", "789", "manufacturerTypeEng", "en"},
				new Object[]{null, "345", null, "789", "manufacturerSizesFrc", "fr"},
				new Object[]{null, "345", null, "789", "manufacturerSizesEng", "en"},
				new Object[]{null, null, null, "789", "manufacturerFrc", "fr"},
				new Object[]{null, null, null, "789", "manufacturerEng", "en"},
				new Object[]{"123", "345", null, null, "productCategoryAndProductSizesFrc", "fr"},
				new Object[]{"123", "345", null, null, "productCategoryAndProductSizesEng", "en"},
				new Object[]{"123", null, null, null, "productCategoryFrc", "fr"},
				new Object[]{"123", null, null, null, "productCategoryEng", "en"},
				new Object[]{null, "345", "567", null, "productTypeAndProductSizesFrc", "fr"},
				new Object[]{null, "345", "567", null, "productTypeAndProductSizesEng", "en"},
				new Object[]{null, null, "567", null, "productTypeFrc", "fr"},
				new Object[]{null, null, "567", null, "productTypeEng", "en"},
				new Object[]{null, "345", null, null, "productSizesFrc", "fr"},
				new Object[]{null, "345", null, null, "productSizesEng", "en"},
				new Object[]{null, null, null, null, "productQualitiesFrc", "fr"},
				new Object[]{null, null, null, null, "productQualitiesEng", "en"});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String productCategoryId = (String) testCase[0];
			String productSizeId = (String) testCase[1];
			String productTypeId = (String) testCase[2];
			String manufacturerId = (String) testCase[3];
			String expectedMethod = (String) testCase[4];
			String language = (String) testCase[5];

			List<Map<String, Object>> mockResults = new ArrayList<>();
			mockResults.add(Map.of("productCategoryId", productCategoryId != null ? productCategoryId : "",
					"productSizeId", productSizeId != null ? productSizeId : "", "productTypeId",
					productTypeId != null ? productTypeId : "", "manufacturerId",
					manufacturerId != null ? manufacturerId : ""));

			requestParams.put("productCategoryId", productCategoryId);
			requestParams.put("productSizeId", productSizeId);
			requestParams.put("productTypeId", productTypeId);
			requestParams.put("manufacturerId", manufacturerId);

			// Mock repository behavior
			switch (expectedMethod) {
				case "manufacturerCategorySizesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategorySizesFrc(anyLong(),
							anyLong(), anyList())).thenReturn(mockResults);
					break;
				case "manufacturerCategorySizesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategorySizesEng(anyLong(),
							anyLong(), anyList())).thenReturn(mockResults);
					break;
				case "manufacturerTypeSizesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeSizesFrc(anyLong(),
							anyLong(), anyList())).thenReturn(mockResults);
					break;
				case "manufacturerTypeSizesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeSizesEng(anyLong(),
							anyLong(), anyList())).thenReturn(mockResults);
					break;
				case "manufacturerCategoryFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategoryFrc(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "manufacturerCategoryEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategoryEng(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "manufacturerTypeFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeFrc(anyLong(), anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerTypeEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeEng(anyLong(), anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerSizesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerSizesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "manufacturerSizesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerSizesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "manufacturerFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByManufacturerEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesFrc" :
					when(iCvProductQualtitiesRepository
							.findProductQualitiesByProductCategoryAndProductSizesFrc(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesEng" :
					when(iCvProductQualtitiesRepository
							.findProductQualitiesByProductCategoryAndProductSizesEng(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductCategoryFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productCategoryEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductCategoryEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductTypeAndProductSizesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductTypeAndProductSizesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productTypeFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductTypeFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductTypeEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productSizesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductSizesFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "productSizesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesByProductSizesEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "productQualitiesFrc" :
					when(iCvProductQualtitiesRepository.findProductQualitiesFrc()).thenReturn(mockResults);
					break;
				case "productQualitiesEng" :
					when(iCvProductQualtitiesRepository.findProductQualitiesEng()).thenReturn(mockResults);
					break;

			}

			// Call the service method
			List<Map<String, Object>> actualResults = cvProductQualtitiesService.findProductQualities(requestParams,
					language);

			System.out.println("actualResults : " + actualResults);
			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.size());
		}
	}
}
