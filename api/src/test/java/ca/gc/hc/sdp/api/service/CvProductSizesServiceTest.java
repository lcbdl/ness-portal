package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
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

import ca.gc.hc.sdp.api.entity.CvProductSizes;
import ca.gc.hc.sdp.api.repository.ICvProductSizesRepository;

public class CvProductSizesServiceTest {

	@Mock
	private ICvProductSizesRepository iCvProductSizesRepository;

	@InjectMocks
	private CvProductSizesService cvProductSizesService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvProductSizes
		CvProductSizes cvProductSizes = new CvProductSizes();
		cvProductSizes.setProductSizeId(123L);

		// Mock the repository call
		when(iCvProductSizesRepository.findById(anyLong())).thenReturn(Optional.of(cvProductSizes));

		// Call the service method
		Optional<CvProductSizes> actualResults = cvProductSizesService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(123), actualResults.get().getProductSizeId());
	}

	@Test
	void testFindProductSizes() {

		// Set mock variables
		Map<String, String> requestParams = new HashMap<>();

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{"123", null, null, "manufacturerFrc", "fr"},
				new Object[]{"123", null, null, "manufacturerEng", "en"},
				new Object[]{"123", null, "987", "productTypeAndManufacturerFrc", "fr"},
				new Object[]{"123", null, "987", "productTypeAndManufacturerEng", "en"},
				new Object[]{"123", "567", null, "productCategoryAndManufacturerFrc", "fr"},
				new Object[]{"123", "567", null, "productCategoryAndManufacturerEng", "en"},
				new Object[]{null, "567", null, "productCategoryFrc", "fr"},
				new Object[]{null, "567", null, "productCategoryEng", "en"},
				new Object[]{null, null, "987", "productTypeFrc", "fr"},
				new Object[]{null, null, "987", "productTypeEng", "en"},
				new Object[]{null, null, null, "productSizesFrc", "fr"},
				new Object[]{null, null, null, "productSizesEng", "en"});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String manufacturerId = (String) testCase[0];
			String productCategoryId = (String) testCase[1];
			String productTypeId = (String) testCase[2];
			String expectedMethod = (String) testCase[3];
			String language = (String) testCase[4];

			List<Map<String, Object>> mockResults = new ArrayList<>();
			mockResults.add(Map.of("manufacturerId", manufacturerId != null ? manufacturerId : "", "productCategoryId",
					productCategoryId != null ? productCategoryId : "", "productTypeId",
					productTypeId != null ? productTypeId : ""));

			requestParams.put("manufacturerId", manufacturerId);
			requestParams.put("productCategoryId", productCategoryId);
			requestParams.put("productTypeId", productTypeId);

			// Mock repository behavior
			switch (expectedMethod) {
				case "manufacturerFrc" :
					when(iCvProductSizesRepository.findProductSizesByManufacturerFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "manufacturerEng" :
					when(iCvProductSizesRepository.findProductSizesByManufacturerEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeAndManufacturerFrc" :
					when(iCvProductSizesRepository.findProductSizesByProductTypeAndManufacturerFrc(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productTypeAndManufacturerEng" :
					when(iCvProductSizesRepository.findProductSizesByProductTypeAndManufacturerEng(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productCategoryAndManufacturerFrc" :
					when(iCvProductSizesRepository.findProductSizesByProductCategoryAndManufacturerFrc(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productCategoryAndManufacturerEng" :
					when(iCvProductSizesRepository.findProductSizesByProductCategoryAndManufacturerEng(anyLong(),
							anyLong())).thenReturn(mockResults);
					break;
				case "productCategoryFrc" :
					when(iCvProductSizesRepository.findProductSizesByProductCategoryFrc(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productCategoryEng" :
					when(iCvProductSizesRepository.findProductSizesByProductCategoryEng(anyLong()))
							.thenReturn(mockResults);
					break;
				case "productTypeFrc" :
					when(iCvProductSizesRepository.findProductSizesByProductTypeFrc(anyLong())).thenReturn(mockResults);
					break;
				case "productTypeEng" :
					when(iCvProductSizesRepository.findProductSizesByProductTypeEng(anyLong())).thenReturn(mockResults);
					break;
				case "productSizesFrc" :
					when(iCvProductSizesRepository.findProductSizesFrc()).thenReturn(mockResults);
					break;
				case "productSizesEng" :
					when(iCvProductSizesRepository.findProductSizesEng()).thenReturn(mockResults);
					break;
			}

			// Call the service method
			List<Map<String, Object>> actualResults = cvProductSizesService.findProductSizes(requestParams, language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.size());
		}
	}
}
