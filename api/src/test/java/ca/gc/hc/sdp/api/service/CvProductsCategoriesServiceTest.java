package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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

import ca.gc.hc.sdp.api.entity.CvProductsCategories;
import ca.gc.hc.sdp.api.repository.ICvProductsCategoriesRepository;

public class CvProductsCategoriesServiceTest {

	@Mock
	private ICvProductsCategoriesRepository iCvProductsCategoriesRepository;

	@InjectMocks
	private CvProductsCategoriesService cvProductsCategoriesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvProductsCategories
		CvProductsCategories cvProductsCategories = new CvProductsCategories();
		cvProductsCategories.setProductCategoryId(987L);
		cvProductsCategories.setProductCategoryNameEng("ProductCategory Eng");
		cvProductsCategories.setProductCategoryNameFrc("ProductCategory Frc");

		// Mock the repository call
		when(iCvProductsCategoriesRepository.findById(anyLong())).thenReturn(Optional.of(cvProductsCategories));

		// Call the service method
		Optional<CvProductsCategories> actualResults = cvProductsCategoriesService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(987), actualResults.get().getProductCategoryId());
		assertEquals("ProductCategory Eng", actualResults.get().getProductCategoryNameEng());
		assertEquals("ProductCategory Frc", actualResults.get().getProductCategoryNameFrc());
	}

	@Test
	void testFindProductCategories() throws ParseException {

		// Set mock variables
		Map<String, String> requestParams = new HashMap<>();

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{"123", "987", "productTypeAndManufacturerFrc", "fr"},
				new Object[]{"123", "987", "productTypeAndManufacturerEng", "en"},
				new Object[]{"123", null, "productTypeFrc", "fr"}, new Object[]{"123", null, "productTypeEng", "en"},
				new Object[]{null, "987", "manufacturerFrc", "fr"}, new Object[]{null, "987", "manufacturerEng", "en"},
				new Object[]{null, null, "productCategoriesFrc", "fr"},
				new Object[]{null, null, "productCategoriesEng", "en"});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String productTypeId = (String) testCase[0];
			String manufacturerId = (String) testCase[1];
			String expectedMethod = (String) testCase[2];
			String language = (String) testCase[3];

			List<Map<String, Object>> mockResults = new ArrayList<>();
			mockResults.add(Map.of("manufacturerId", manufacturerId != null ? manufacturerId : "", "productTypeId",
					productTypeId != null ? productTypeId : ""));

			requestParams.put("productTypeId", productTypeId);
			requestParams.put("manufacturerId", manufacturerId);

			// Mock repository behavior
			switch (expectedMethod) {
				case "productTypeAndManufacturerFrc" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByProductTypeAndManufacturerFrc(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productTypeAndManufacturerEng" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByProductTypeAndManufacturerEng(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productTypeFrc" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByProductTypeFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeEng" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByProductTypeEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerFrc" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByManufacturerFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerEng" :
					when(iCvProductsCategoriesRepository.findProductCategoriesByManufacturerEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productCategoriesFrc" :
					when(iCvProductsCategoriesRepository.findProductCategoriesFrc()).thenReturn(mockResults);
					break;
				case "productCategoriesEng" :
					when(iCvProductsCategoriesRepository.findProductCategoriesEng()).thenReturn(mockResults);
					break;
			}

			// Call the service method
			List<Map<String, Object>> actualResults = cvProductsCategoriesService.findProductCategories(requestParams,
					language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.size());
		}
	}
}
