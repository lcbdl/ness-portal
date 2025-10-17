package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.Query;
import javax.persistence.EntityManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvProductModels;
import ca.gc.hc.sdp.api.repository.ICvProductModelsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

public class CvProductModelsServiceTest {

	@Mock
	private ICvProductModelsRepository iCvProductModelsRepository;
	@Mock
	private EntityManager entityManager;
	@Mock
	private Query query;

	@InjectMocks
	private CvProductModelsService cvProductModelsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Create mock CvProductModels
		CvProductModels cvProductModels = new CvProductModels();
		cvProductModels.setProductModelId(456L);
		cvProductModels.setModel("Model 1");

		// Mock the repository call
		when(iCvProductModelsRepository.findById(anyLong())).thenReturn(Optional.of(cvProductModels));

		// Call the service method
		Optional<CvProductModels> actualResults = cvProductModelsService.findById(123L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(Long.valueOf(456), actualResults.get().getProductModelId());
		assertEquals("Model 1", actualResults.get().getModel());

	}

	@Test
	void testFindProductModels() {

		// Create mock requestParams
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("manufacturerId", "123");
		requestParams.put("productQualityId", "345");
		requestParams.put("productCategoryId", "567");

		// Mock Service entities
		when(entityManager.createQuery(any(String.class))).thenAnswer(invocation -> {
			when(query.toString()).thenReturn(invocation.getArgument(0));
			return query;
		});
		when(query.getResultList()).thenAnswer(invocation -> {
			List<Map<String, Object>> mockResults = new ArrayList<>();

			mockResults.add(Map.of("manufacturerId", requestParams.get("manufacturerId"), "productQualityId",
					requestParams.get("productQualityId"), "productCategoryId",
					requestParams.get("productCategoryId")));

			return mockResults;
		});

		// Call the service method
		List<Map<String, Object>> actualResults = cvProductModelsService.findProductModels(requestParams,
				CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("123", actualResults.get(0).get("manufacturerId"));
		assertEquals("345", actualResults.get(0).get("productQualityId"));
		assertEquals("567", actualResults.get(0).get("productCategoryId"));
	}

}
