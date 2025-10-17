package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertNull;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.entity.CvManufacturers;
import ca.gc.hc.sdp.api.entity.CvProductAttributes;
import ca.gc.hc.sdp.api.entity.CvProductModels;
import ca.gc.hc.sdp.api.entity.CvProductQualtities;
import ca.gc.hc.sdp.api.entity.CvProductSizes;
import ca.gc.hc.sdp.api.entity.CvProductsCategories;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestStatuses;
import ca.gc.hc.sdp.api.repository.ICvStopShipmentRequestDetailsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;

public class CvStopshipRequestDetailsServiceTest {

	@Mock
	private CvProductsCategoriesService cvProductsCategoriesService;

	@Mock
	private CvAssetTypesService cvAssetTypesService;

	@Mock
	private CvManufacturersService cvManufacturersService;

	@Mock
	private CvProductAttributesService cvProductAttributesService;

	@Mock
	private CvProductModelsService cvProductModelsService;

	@Mock
	private CvProductQualtitiesService cvProductQualtitiesService;

	@Mock
	private CvProductSizesService cvProductSizesService;

	@Mock
	private CvStopshipRequestStatusesService cvStopshipRequestStatusesService;

	@Mock
	private ICvStopShipmentRequestDetailsRepository iCvStopShipmentRequestDetailsRepository;

	@InjectMocks
	private CvStopshipRequestDetailsService cvStopshipRequestDetailsService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertDTOtoRequestDetailsEntityList() {
		// Create mock test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{"1", "2", "3", true},
				new Object[]{"1", "2", "999", false}, new Object[]{"1", "999", "3", false},
				new Object[]{"999", "2", "3", false});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String attributeId = (String) testCase[0];
			String sizeId = (String) testCase[1];
			String qualityId = (String) testCase[2];
			boolean expectedSuccess = (Boolean) testCase[3];

			// Create mock RequestDetailsDTO
			RequestDetailsDTO requestDetailsDTO = new RequestDetailsDTO();
			requestDetailsDTO.setProductAttributeId(List.of(attributeId));
			requestDetailsDTO.setProductSizeId(List.of(sizeId));
			requestDetailsDTO.setProductQualityId(List.of(qualityId));

			// Mock the repository calls
			when(cvProductAttributesService.findById(anyLong()))
					.thenReturn(attributeId.equals("999") ? Optional.empty() : Optional.of(new CvProductAttributes()));
			when(cvProductSizesService.findById(anyLong()))
					.thenReturn(sizeId.equals("999") ? Optional.empty() : Optional.of(new CvProductSizes()));
			when(cvProductQualtitiesService.findById(anyLong()))
					.thenReturn(qualityId.equals("999") ? Optional.empty() : Optional.of(new CvProductQualtities()));

			// Call the service method
			List<CvStopshipRequestDetails> actualResults = cvStopshipRequestDetailsService
					.convertDTOtoRequestDetailsEntityList(requestDetailsDTO);

			// Validate the results
			if (expectedSuccess) {
				assertNotNull(actualResults);
				assertEquals(1, actualResults.size());
			} else {
				assertNull(actualResults);
			}
		}

	}

	@Test
	void testConvertEntityToStopShipmentRequestDTOs() {

		// Create mock test cases
		Object[][] testCases = {{123L, "REQ-456", 789L, 456L, true}, {123L, "REQ-456", null, null, true},
				{123L, "REQ-456", 789L, null, true}, {123L, "REQ-456", null, 456L, true},
				{null, null, null, null, false}};

		// Loop through each test case
		for (Object[] testCase : testCases) {
			Long requestHeaderId = (Long) testCase[0];
			String requestHeaderNumber = (String) testCase[1];
			Long requestorProfileId = (Long) testCase[2];
			Long requestorId = (Long) testCase[3];
			boolean expectedSuccess = (Boolean) testCase[4];

			// Create mock CvStopshipRequestDetails and CvStopShipmentRequestHeaders
			CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();
			cvStopshipRequestDetails.setStatuses(Set.of(new CvStopshipRequestStatuses() {
				{
					setRequestStatusId(654L);
					setRequestStatusEng("RequestStatus Eng");
				}
			}));
			CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = new CvStopShipmentRequestHeaders();
			cvStopShipmentRequestHeaders.setRequestHeaderId(requestHeaderId != null ? requestHeaderId : -1);
			cvStopShipmentRequestHeaders.setRequestHeaderNumber(requestHeaderNumber != null ? requestHeaderNumber : "");
			cvStopShipmentRequestHeaders.setCvStopshipRequestDetails(Set.of(cvStopshipRequestDetails));
			cvStopShipmentRequestHeaders.setCvRequestorProfiles(requestorProfileId != null ? new CvRequestorProfiles() {
				{
					setRequestorProfileId(requestorProfileId);
				}
			} : null);
			cvStopShipmentRequestHeaders.setCvRequestors(requestorId != null ? new CvRequestors() {
				{
					setRequestorId(requestorId);
				}
			} : null);

			// Call the service
			List<StopShipmentRequestDTO> actualResult = cvStopshipRequestDetailsService
					.convertEntityToStopShipmentRequestDTOs(cvStopShipmentRequestHeaders, "en");

			// Validate the results
			if (expectedSuccess) {
				assertNotNull(actualResult);
				assertEquals(requestHeaderId != null ? String.valueOf(requestHeaderId) : null,
						actualResult.get(0).getRequestHeaderId());
				assertEquals(requestHeaderNumber, actualResult.get(0).getRequestHeaderNumber());
				assertEquals(requestorProfileId != null ? String.valueOf(requestorProfileId) : null,
						actualResult.get(0).getRequestorProfileId());
				assertEquals(requestorId != null ? String.valueOf(requestorId) : null,
						actualResult.get(0).getRequestorId());
			} else {
				assertNotNull(actualResult);
				assertEquals("-1", actualResult.get(0).getRequestHeaderId());
				assertEquals("", actualResult.get(0).getRequestHeaderNumber());
			}
		}
	}

	@Test
	void testConvertEntityToStopShipmentRequestDTOs2() {

		// Create mock CvStopshipRequestDetails
		CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();
		cvStopshipRequestDetails.setStatuses(Set.of(new CvStopshipRequestStatuses() {
			{
				setRequestStatusId(654L);
				setRequestStatusEng("RequestStatus Eng");
			}
		}));

		// Create mock test cases
		Object[][] testCases = {{List.of(cvStopshipRequestDetails), 123L, "en", true},
				{new ArrayList<>(), 123L, "en", false}};

		// Loop through each test case
		for (Object[] testCase : testCases) {
			List<CvStopshipRequestDetails> detailsList = (List<CvStopshipRequestDetails>) testCase[0];
			Long requestorProfileId = (Long) testCase[1];
			String language = (String) testCase[2];
			boolean expectedSuccess = (Boolean) testCase[3];

			// Call the service
			List<StopShipmentRequestDTO> actualResult = cvStopshipRequestDetailsService
					.convertEntityToStopShipmentRequestDTOs(detailsList, requestorProfileId, language);

			// Validate the results
			if (expectedSuccess) {
				assertNotNull(actualResult);
				assertEquals(detailsList != null ? detailsList.size() : 0, actualResult.size());

			} else {
				assertNotNull(actualResult);
				assertTrue(actualResult.isEmpty());
			}
		}

	}

	@Test
	void testFindAllRequestsForUser() {
		// Creat mock CvStopshipRequestDetails
		CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails() {
			{
				setRequestDetailId(1L);
			}
		};

		// Mock the repository call
		when(iCvStopShipmentRequestDetailsRepository.findAllRequestsForUser(anyLong()))
				.thenReturn(new ArrayList<>(List.of(cvStopshipRequestDetails)));

		// Call the service
		ArrayList<CvStopshipRequestDetails> actualResults = cvStopshipRequestDetailsService.findAllRequestsForUser(1L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1L, actualResults.get(0).getRequestDetailId());
	}

	@Test
	void testFindAllRequestsForUserandStatus() {

		// Create mock CvStopshipRequestStatuses and CvStopshipRequestDetails
		CvStopshipRequestStatuses cvStopshipRequestStatuses1 = new CvStopshipRequestStatuses();
		cvStopshipRequestStatuses1.setRequestStatusId(1L);
		cvStopshipRequestStatuses1.setLastUpdateDate(new Date(System.currentTimeMillis() - 100000));
		CvStopshipRequestStatuses cvStopshipRequestStatuses2 = new CvStopshipRequestStatuses();
		cvStopshipRequestStatuses2.setRequestStatusId(2L);
		cvStopshipRequestStatuses2.setLastUpdateDate(new Date());

		CvStopshipRequestDetails cvStopshipRequestDetails1 = new CvStopshipRequestDetails();
		cvStopshipRequestDetails1.setStatuses(Set.of(cvStopshipRequestStatuses1, cvStopshipRequestStatuses2));
		CvStopshipRequestDetails cvStopshipRequestDetails2 = new CvStopshipRequestDetails();
		cvStopshipRequestDetails2.setStatuses(Set.of(cvStopshipRequestStatuses2));

		// Create mock test cases
		Object[][] testCases = {{new ArrayList<>(List.of(cvStopshipRequestDetails1)), 2L, true},
				{new ArrayList<>(List.of(cvStopshipRequestDetails1, cvStopshipRequestDetails2)), 2L, true},
				{new ArrayList<>(), 1L, false}};

		// Loop through each test case
		for (Object[] testCase : testCases) {
			ArrayList<CvStopshipRequestDetails> detailsList = (ArrayList<CvStopshipRequestDetails>) testCase[0];

			Long statusId = (Long) testCase[1];
			boolean expectedSuccess = (Boolean) testCase[2];

			// Mock the repository call
			when(cvStopshipRequestDetailsService.findAllRequestsForUser(anyLong())).thenReturn(detailsList);

			// Call the service method
			List<CvStopshipRequestDetails> actualResult = cvStopshipRequestDetailsService
					.findAllRequestsForUserandStatus(123L, statusId);

			// Validate the results
			if (expectedSuccess) {
				assertNotNull(actualResult);
				assertEquals(detailsList.size(), actualResult.size());

			} else {
				assertNotNull(actualResult);
				assertTrue(actualResult.isEmpty());
			}
		}

	}

	@Test
	void testGetCombinations() {

		// Create mock test cases
		List<List<Integer>> testCase = Arrays.asList(Arrays.asList(1, 2), Arrays.asList(3, 4));

		// Call the service
		Set<List<Integer>> actualResults = CvStopshipRequestDetailsService.getCombinations(testCase);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(4, actualResults.size());
	}

	@Test
	void testGetRequestorDetailsResponse() {

		// Create mock CvStopshipRequestStatuses and CvStopshipRequestDetails
		CvStopshipRequestStatuses cvStopshipRequestStatuses1 = new CvStopshipRequestStatuses();
		cvStopshipRequestStatuses1.setRequestStatusId(1L);
		cvStopshipRequestStatuses1.setLastUpdateDate(new Date(System.currentTimeMillis() - 10000));

		CvStopshipRequestDetails cvStopshipRequestDetails1 = new CvStopshipRequestDetails();
		cvStopshipRequestDetails1.setStatuses(Set.of(cvStopshipRequestStatuses1));

		// Call the service
		ResponseEntity<?> actualResults = cvStopshipRequestDetailsService
				.getRequestorDetailsResponse(new ArrayList<>(List.of(cvStopshipRequestDetails1)), 432L, "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
	}

	@Test
	void testPopulatePartOfCvStopshipRequestDetails() {

		// Create mock test cases
		Object[][] testCases = {{"1", "2", "3", "4", "5"}, {"1", null, "3", "4", "5"}, {null, "2", "3", "4", "5"},
				{"1", "2", null, "4", "5"}, {"1", "2", "3", null, "5"}, {"1", "2", "3", "4", null}};

		// Loop through each test case
		for (Object[] testCase : testCases) {

			// Create mock requestDetailsDTO
			RequestDetailsDTO requestDetailsDTO = new RequestDetailsDTO();
			CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();

			requestDetailsDTO.setProductCategoryId((String) testCase[0]);
			requestDetailsDTO.setAssetTypeId((String) testCase[1]);
			requestDetailsDTO.setManufacturerId((String) testCase[2]);
			requestDetailsDTO.setProductModelId((String) testCase[3]);
			requestDetailsDTO.setStatusId((String) testCase[4]);

			// Mock the service call
			when(cvProductsCategoriesService.findById(anyLong()))
					.thenReturn(testCase[0] != null ? Optional.of(new CvProductsCategories()) : Optional.empty());
			when(cvAssetTypesService.findById(anyLong()))
					.thenReturn(testCase[1] != null ? Optional.of(new CvAssetTypes()) : Optional.empty());
			when(cvManufacturersService.findById(anyLong()))
					.thenReturn(testCase[2] != null ? Optional.of(new CvManufacturers()) : Optional.empty());
			when(cvProductModelsService.findById(anyLong()))
					.thenReturn(testCase[3] != null ? Optional.of(new CvProductModels()) : Optional.empty());
			when(cvStopshipRequestStatusesService.findById(anyLong()))
					.thenReturn(testCase[4] != null ? Optional.of(new CvStopshipRequestStatuses()) : Optional.empty());

			// Call the service method
			CvStopshipRequestDetails actualResults = cvStopshipRequestDetailsService
					.populatePartOfCvStopshipRequestDetails(requestDetailsDTO, cvStopshipRequestDetails);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(0, actualResults.getRequestDetailId());
		}

	}

	@Test
	void testPopulateStopShipmentRequestDTO() {

		// Create mock test cases
		Object[][] testCases = {
				{1L, "Attribute1", "ManufacturerEng", "Model1", "CategoryEng", "TypeEng", "QualityEng", "SizeEng", 1L,
						CommonConstants.ENGLISH},
				{2L, "Attribute2", "ManufacturerFrc", "Model2", "CategoryFrc", "TypeFrc", "QualityFrc", "SizeFrc", 2L,
						CommonConstants.FRENCH},
				{0L, null, null, null, null, null, null, null, 0L, CommonConstants.ENGLISH},};

		// Loop through each test case
		for (Object[] testCase : testCases) {

			// Create mock entities
			StopShipmentRequestDTO stopShipmentRequestDTO = new StopShipmentRequestDTO();
			CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();
			cvStopshipRequestDetails.setRequestDetailId((Long) testCase[0]);

			CvProductAttributes attributes = new CvProductAttributes();
			attributes.setAttribute((String) testCase[1]);
			cvStopshipRequestDetails.setCvProductAttributes(attributes);

			CvManufacturers manufacturer = new CvManufacturers();
			manufacturer.setManufacturerNameEng((String) testCase[2]);
			manufacturer.setManufacturerNameFrc((String) testCase[2]);
			cvStopshipRequestDetails.setCvManufacturers(manufacturer);

			CvProductModels model = new CvProductModels();
			model.setModel((String) testCase[3]);
			cvStopshipRequestDetails.setCvProductModels(model);

			CvProductsCategories category = new CvProductsCategories();
			category.setProductCategoryNameEng((String) testCase[4]);
			category.setProductCategoryNameFrc((String) testCase[4]);
			cvStopshipRequestDetails.setCvProductsCategories(category);

			CvAssetTypes assetType = new CvAssetTypes();
			assetType.setAssetTypeEng((String) testCase[5]);
			assetType.setAssetTypeFrc((String) testCase[5]);
			cvStopshipRequestDetails.setCvAssetTypes(assetType);

			CvProductQualtities quality = new CvProductQualtities();
			quality.setProductQualityNameEng((String) testCase[6]);
			quality.setProductQualityNameFrc((String) testCase[6]);
			cvStopshipRequestDetails.setCvProductQualtities(quality);

			CvProductSizes size = new CvProductSizes();
			size.setProductSizeEng((String) testCase[7]);
			size.setProductSizeFrc((String) testCase[7]);
			cvStopshipRequestDetails.setCvProductSizes(size);

			CvStopshipRequestStatuses status = new CvStopshipRequestStatuses();
			status.setRequestStatusId((Long) testCase[8]);
			status.setLastUpdateDate(new Date());
			cvStopshipRequestDetails.setStatuses(Set.of(status));

			// Call the service
			CvStopshipRequestDetailsService.populateStopShipmentRequestDTO(stopShipmentRequestDTO,
					cvStopshipRequestDetails, (String) testCase[9]);

			// Validate the results
			assertEquals(String.valueOf(testCase[0]), stopShipmentRequestDTO.getRequestDetailId());
			assertEquals(testCase[1], stopShipmentRequestDTO.getAttribute());
		}

	}
}
