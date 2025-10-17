package ca.gc.hc.sdp.api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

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

import ca.gc.hc.sdp.api.entity.CvProductAttributes;
import ca.gc.hc.sdp.api.repository.ICvProductAttributesRepository;

public class CvProductAttributesServiceTest {

	@Mock
	private ICvProductAttributesRepository iCvProductAttributesRepository;

	@InjectMocks
	private CvProductAttributesService cvProductAttributesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvProductAttributes
		CvProductAttributes cvProductAttributes = new CvProductAttributes();
		cvProductAttributes.setProductAttributeId(456L);
		cvProductAttributes.setAttribute("Attribute 1");

		// Mock the repository call
		when(iCvProductAttributesRepository.findById(anyLong())).thenReturn(Optional.of(cvProductAttributes));

		// Call the service method
		Optional<CvProductAttributes> actualResults = cvProductAttributesService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(456L, actualResults.get().getProductAttributeId());
		assertEquals("Attribute 1", actualResults.get().getAttribute());
	}

	@Test
	void testFindProductAttributes() {

		// Set mock variables
		Map<String, String> requestParams = new HashMap<>();

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(
				new Object[]{"123", "456", null, "789", "101",
						"productCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc", "fr"},
				new Object[]{"123", "456", null, "789", "101",
						"productCategoryAndProductSizesAndProductQualitiesAndManufacturersEng", "en"},
				new Object[]{"123", null, null, "789", "101", "productCategoryAndProductQualitiesAndManufacturersFrc",
						"fr"},
				new Object[]{"123", null, null, "789", "101", "productCategoryAndProductQualitiesAndManufacturersEng",
						"en"},
				new Object[]{null, "456", "789", "101", "112",
						"productTypeAndProductSizesAndProductQualitiesAndManufacturersFrc", "fr"},
				new Object[]{null, "456", "789", "101", "112",
						"productTypeAndProductSizesAndProductQualitiesAndManufacturersEng", "en"},
				new Object[]{null, null, "789", "101", "112", "productTypeAndProductQualitiesAndManufacturersFrc",
						"fr"},
				new Object[]{null, null, "789", "101", "112", "productTypeAndProductQualitiesAndManufacturersEng",
						"en"},
				new Object[]{null, "456", null, "101", "112", "productSizesAndProductQualitiesAndManufacturersFrc",
						"fr"},
				new Object[]{null, "456", null, "101", "112", "productSizesAndProductQualitiesAndManufacturersEng",
						"en"},
				new Object[]{null, null, null, "101", "112", "productQualitiesAndManufacturersFrc", "fr"},
				new Object[]{null, null, null, "101", "112", "productQualitiesAndManufacturersEng", "en"},
				new Object[]{"123", "456", null, null, "112", "productCategoryAndProductSizesAndManufacturersFrc",
						"fr"},
				new Object[]{"123", "456", null, null, "112", "productCategoryAndProductSizesAndManufacturersEng",
						"en"},
				new Object[]{"123", null, null, null, "112", "productCategoryAndManufacturersFrc", "fr"},
				new Object[]{"123", null, null, null, "112", "productCategoryAndManufacturersEng", "en"},
				new Object[]{null, "456", "789", null, "112", "productTypeAndProductSizesAndManufacturersFrc", "fr"},
				new Object[]{null, "456", "789", null, "112", "productTypeAndProductSizesAndManufacturersEng", "en"},
				new Object[]{null, null, "789", null, "112", "productTypeAndManufacturersFrc", "fr"},
				new Object[]{null, null, "789", null, "112", "productTypeAndManufacturersEng", "en"},
				new Object[]{null, "456", null, null, "112", "productSizesAndManufacturersFrc", "fr"},
				new Object[]{null, "456", null, null, "112", "productSizesAndManufacturersEng", "en"},
				new Object[]{null, null, null, null, "112", "manufacturersFrc", "fr"},
				new Object[]{null, null, null, null, "112", "manufacturersEng", "en"},
				new Object[]{"123", "456", null, "789", null, "productCategoryAndProductSizesAndProductQualitiesFrc",
						"fr"},
				new Object[]{"123", "456", null, "789", null, "productCategoryAndProductSizesAndProductQualitiesEng",
						"en"},
				new Object[]{"123", null, null, "789", null, "productCategoryAndProductQualitiesFrc", "fr"},
				new Object[]{"123", null, null, "789", null, "productCategoryAndProductQualitiesEng", "en"},
				new Object[]{null, "456", "789", "101", null, "productTypeAndProductSizesAndProductQualitiesFrc", "fr"},
				new Object[]{null, "456", "789", "101", null, "productTypeAndProductSizesAndProductQualitiesEng", "en"},
				new Object[]{null, null, "789", "101", null, "productTypeAndProductQualitiesFrc", "fr"},
				new Object[]{null, null, "789", "101", null, "productTypeAndProductQualitiesEng", "en"},
				new Object[]{null, "456", null, "101", null, "productSizesAndProductQualitiesFrc", "fr"},
				new Object[]{null, "456", null, "101", null, "productSizesAndProductQualitiesEng", "en"},
				new Object[]{null, null, null, "101", null, "productQualitiesFrc", "fr"},
				new Object[]{null, null, null, "101", null, "productQualitiesEng", "en"},
				new Object[]{"123", "456", null, null, null, "productCategoryAndProductSizesFrc", "fr"},
				new Object[]{"123", "456", null, null, null, "productCategoryAndProductSizesEng", "en"},
				new Object[]{"123", null, null, null, null, "productCategoryFrc", "fr"},
				new Object[]{"123", null, null, null, null, "productCategoryEng", "en"},
				new Object[]{null, "456", "789", null, null, "productTypeAndProductSizesFrc", "fr"},
				new Object[]{null, "456", "789", null, null, "productTypeAndProductSizesEng", "en"},
				new Object[]{null, null, "789", null, null, "productTypeFrc", "fr"},
				new Object[]{null, null, "789", null, null, "productTypeEng", "en"},
				new Object[]{null, "456", null, null, null, "productSizesFrc", "fr"},
				new Object[]{null, "456", null, null, null, "productSizesEng", "en"},
				new Object[]{null, null, null, null, null, "productAttributesFrc", "fr"},
				new Object[]{null, null, null, null, null, "productAttributesEng", "en"});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String productCategoryId = (String) testCase[0];
			String productSizeId = (String) testCase[1];
			String productTypeId = (String) testCase[2];
			String productQualityId = (String) testCase[3];
			String manufacturerId = (String) testCase[4];
			String expectedMethod = (String) testCase[5];
			String language = (String) testCase[6];

			List<Map<String, Object>> mockResults = new ArrayList<>();
			mockResults.add(Map.of("productCategoryId", productCategoryId != null ? productCategoryId : "",
					"productSizeId", productSizeId != null ? productSizeId : "", "productTypeId",
					productTypeId != null ? productTypeId : "", "productQualityId",
					productQualityId != null ? productQualityId : "", "manufacturerId",
					manufacturerId != null ? manufacturerId : ""));

			requestParams.put("productCategoryId", productCategoryId);
			requestParams.put("productSizeId", productSizeId);
			requestParams.put("productTypeId", productTypeId);
			requestParams.put("productQualityId", productQualityId);
			requestParams.put("manufacturerId", manufacturerId);

			// Mock repository behavior
			switch (expectedMethod) {
				case "productCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc(
									anyLong(), anyList(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesAndProductQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersEng(
									anyLong(), anyList(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndProductQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersFrc(
									anyLong(), anyList(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndProductQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersEng(
									anyLong(), anyList(), anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productSizesAndProductQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersFrc(anyList(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productSizesAndProductQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersEng(anyList(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productQualitiesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductQualitiesAndManufacturersFrc(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productQualitiesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductQualitiesAndManufacturersEng(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndManufacturersFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndManufacturersEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndManufacturersFrc(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndManufacturersEng(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndManufacturersFrc(anyLong(), anyList(),
									anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndManufacturersEng(anyLong(), anyList(),
									anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndManufacturersFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeAndManufacturersFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndManufacturersEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeAndManufacturersEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productSizesAndManufacturersFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndManufacturersFrc(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productSizesAndManufacturersEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndManufacturersEng(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "manufacturersFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByManufacturersFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "manufacturersEng" :
					when(iCvProductAttributesRepository.findProductAttributesByManufacturersEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesAndProductQualitiesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesAndProductQualitiesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productCategoryAndProductQualitiesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductQualitiesFrc(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryAndProductQualitiesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductQualitiesEng(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndProductQualitiesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesFrc(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesAndProductQualitiesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesEng(anyLong(),
									anyList(), anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductQualitiesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductQualitiesFrc(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productTypeAndProductQualitiesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductTypeAndProductQualitiesEng(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productSizesAndProductQualitiesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndProductQualitiesFrc(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productSizesAndProductQualitiesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductSizesAndProductQualitiesEng(anyList(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productQualitiesFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductQualitiesFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "productQualitiesEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductQualitiesEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesFrc" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesFrc(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryAndProductSizesEng" :
					when(iCvProductAttributesRepository
							.findProductAttributesByProductCategoryAndProductSizesEng(anyLong(), anyList()))
									.thenReturn(mockResults);
					break;
				case "productCategoryFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductCategoryFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productCategoryEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductCategoryEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeAndProductSizesFrc(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productTypeAndProductSizesEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeAndProductSizesEng(anyLong(),
							anyList())).thenReturn(mockResults);
					break;
				case "productTypeFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductTypeEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productSizesFrc" :
					when(iCvProductAttributesRepository.findProductAttributesByProductSizesFrc(anyList()))
							.thenReturn(mockResults);
					break;
				case "productSizesEng" :
					when(iCvProductAttributesRepository.findProductAttributesByProductSizesEng(anyList()))
							.thenReturn(mockResults);
					break;
				case "productAttributesFrc" :
					when(iCvProductAttributesRepository.findProductAttributesFrc()).thenReturn(mockResults);
					break;
				case "productAttributesEng" :
					when(iCvProductAttributesRepository.findProductAttributesEng()).thenReturn(mockResults);
					break;
			}

			// Call the service method
			List<Map<String, Object>> actualResults = cvProductAttributesService.findProductAttributes(requestParams,
					language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.size());
		}
	}

}
