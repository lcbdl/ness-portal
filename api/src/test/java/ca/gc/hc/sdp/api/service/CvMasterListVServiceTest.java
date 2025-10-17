package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.Assert.assertTrue;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.http.ResponseEntity;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.entity.CvManufacturers;
import ca.gc.hc.sdp.api.entity.CvMasterListV;
import ca.gc.hc.sdp.api.entity.CvProductAttributes;
import ca.gc.hc.sdp.api.entity.CvProductQualtities;
import ca.gc.hc.sdp.api.entity.CvProductSizes;
import ca.gc.hc.sdp.api.entity.CvProductsCategories;
import ca.gc.hc.sdp.api.repository.ICvMasterListVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.ProductGroupDTO;

public class CvMasterListVServiceTest {

	@Mock
	private ICvMasterListVRepository iCvMasterListVRepository;
	@Mock
	private EntityManager entityManager;
	@Mock
	private Query query;

	@InjectMocks
	private CvMasterListVService cvMasterListVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertCvProductQualtitiesToCodeDescriptionDTO() {

		// Create mock CvProductQualtities
		CvProductQualtities cvProductQualtities = new CvProductQualtities();
		cvProductQualtities.setProductQualityId(1L);
		cvProductQualtities.setProductQualityNameEng("ProductQuality Eng");
		cvProductQualtities.setProductQualityNameFrc("ProductQuality Frc");

		// Call the service
		CodeDescriptionDTO actualResultsEng = CvMasterListVService
				.convertCvProductQualtitiesToCodeDescriptionDTO(cvProductQualtities, CommonConstants.ENGLISH);
		CodeDescriptionDTO actualResultsFrc = CvMasterListVService
				.convertCvProductQualtitiesToCodeDescriptionDTO(cvProductQualtities, CommonConstants.FRENCH);

		// Validate the result
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("ProductQuality Eng", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("ProductQuality Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertManufacturersToCodeDescriptionDTO() {

		// Create mock CvManufacturers
		CvManufacturers cvManufacturers1 = new CvManufacturers();
		cvManufacturers1.setManufacturerId(1L);
		cvManufacturers1.setManufacturerNameEng("Manufacturer Eng");
		cvManufacturers1.setManufacturerNameFrc("Manufacturer Frc");

		// Call the service
		CodeDescriptionDTO actualResultsEng = CvMasterListVService
				.convertManufacturersToCodeDescriptionDTO(cvManufacturers1, CommonConstants.ENGLISH);
		CodeDescriptionDTO actualResultsFrc = CvMasterListVService
				.convertManufacturersToCodeDescriptionDTO(cvManufacturers1, CommonConstants.FRENCH);

		// Validate the result
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("Manufacturer Eng", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("Manufacturer Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertProductAttributesToCodeDescriptionDTO() {

		// Create mock CvProductAttributes
		CvProductAttributes cvProductAttributes = new CvProductAttributes();
		cvProductAttributes.setProductAttributeId(1L);
		cvProductAttributes.setAttribute("Test Attribute");

		// call the service
		CodeDescriptionDTO actualResultsEng = CvMasterListVService
				.convertProductAttributesToCodeDescriptionDTO(cvProductAttributes, CommonConstants.ENGLISH);

		CodeDescriptionDTO actualResultsFrc = CvMasterListVService
				.convertProductAttributesToCodeDescriptionDTO(cvProductAttributes, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("Test Attribute", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("Test Attribute", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertProductCategoriesToCodeDescriptionDTO() {

		// Create mock CvProductsCategories
		CvProductsCategories cvProductsCategories = new CvProductsCategories();
		cvProductsCategories.setProductCategoryId(1L);
		cvProductsCategories.setProductCategoryNameEng("ProductCategory Eng");
		cvProductsCategories.setProductCategoryNameFrc("ProductCategory Frc");

		CodeDescriptionDTO actualResultsEng = CvMasterListVService
				.convertProductCategoriesToCodeDescriptionDTO(cvProductsCategories, CommonConstants.ENGLISH);

		CodeDescriptionDTO actualResultsFrc = CvMasterListVService
				.convertProductCategoriesToCodeDescriptionDTO(cvProductsCategories, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("ProductCategory Eng", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("ProductCategory Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertProductSizesToCodeDescriptionDTO() {

		// Create mock CvProductSizes
		CvProductSizes cvProductSizes = new CvProductSizes();
		cvProductSizes.setProductSizeId(1L);
		cvProductSizes.setProductSizeEng("ProductSize Eng");
		cvProductSizes.setProductSizeFrc("ProductSize Frc");

		// Call the service
		CodeDescriptionDTO actualResultsEng = CvMasterListVService
				.convertProductSizesToCodeDescriptionDTO(cvProductSizes, CommonConstants.ENGLISH);

		CodeDescriptionDTO actualResultsFrc = CvMasterListVService
				.convertProductSizesToCodeDescriptionDTO(cvProductSizes, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("ProductSize Eng", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("ProductSize Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertToAssetTypeToCodeDescriptionDTO() {

		// Create mock CvAssetTypes
		CvAssetTypes cvAssetTypes = new CvAssetTypes();
		cvAssetTypes.setAssetTypeId(1L);
		cvAssetTypes.setAssetTypeEng("AssetType Eng");
		cvAssetTypes.setAssetTypeFrc("AssetType Frc");

		// Call the service
		CodeDescriptionDTO actualResultsEng = CvMasterListVService.convertToAssetTypeToCodeDescriptionDTO(cvAssetTypes,
				CommonConstants.ENGLISH);

		CodeDescriptionDTO actualResultsFrc = CvMasterListVService.convertToAssetTypeToCodeDescriptionDTO(cvAssetTypes,
				CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals("1", actualResultsEng.getCode());
		assertEquals("AssetType Eng", actualResultsEng.getDescription());

		assertNotNull(actualResultsFrc);
		assertEquals("1", actualResultsFrc.getCode());
		assertEquals("AssetType Frc", actualResultsFrc.getDescription());
	}

	@Test
	void testConvertToProductDTO() {

		// Create mock CvAssetTypes and CvMasterListV
		CvAssetTypes cvAssetTypes = new CvAssetTypes();
		cvAssetTypes.setAssetTypeId(123L);
		cvAssetTypes.setAssetTypeEng("AssetType Eng");
		cvAssetTypes.setAssetTypeFrc("AssetType Frc");

		CvMasterListV cvMasterListV = new CvMasterListV();
		cvMasterListV.setCvAssetTypes(cvAssetTypes);

		// Call the service
		ProductDTO actualResultsEng = CvMasterListVService.convertToProductDTO(cvMasterListV, CommonConstants.ENGLISH);
		ProductDTO actualResultsFrc = CvMasterListVService.convertToProductDTO(cvMasterListV, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals("at~123-", actualResultsEng.getCombinedId());
		assertEquals("at~123-", actualResultsFrc.getCombinedId());
		assertEquals("AssetType Eng", actualResultsEng.getProductType());
		assertEquals("AssetType Frc", actualResultsFrc.getProductType());
	}

	@Test
	void testConvertToProductDTOList() {

		// Create mock CvAssetTypes and CvMasterListV
		CvAssetTypes cvAssetTypesEng = new CvAssetTypes();
		cvAssetTypesEng.setAssetTypeId(123L);
		cvAssetTypesEng.setAssetTypeEng("AssetType Eng");

		CvAssetTypes cvAssetTypesFrc = new CvAssetTypes();
		cvAssetTypesFrc.setAssetTypeId(456L);
		cvAssetTypesFrc.setAssetTypeFrc("AssetType Frc");

		CvMasterListV cvMasterListVEng = new CvMasterListV();
		cvMasterListVEng.setCvAssetTypes(cvAssetTypesEng);
		CvMasterListV cvMasterListVFrc = new CvMasterListV();
		cvMasterListVFrc.setCvAssetTypes(cvAssetTypesFrc);

		// Set as ArrayList
		ArrayList<CvMasterListV> cvMasterListVs = new ArrayList<>();
		cvMasterListVs.add(cvMasterListVEng);
		cvMasterListVs.add(cvMasterListVFrc);

		// Call the service
		ArrayList<ProductDTO> actualResultsEng = CvMasterListVService.convertToProductDTOList(cvMasterListVs,
				CommonConstants.ENGLISH);
		ArrayList<ProductDTO> actualResultsFrc = CvMasterListVService.convertToProductDTOList(cvMasterListVs,
				CommonConstants.FRENCH);

		// // Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals("at~123-", actualResultsEng.get(0).getCombinedId());
		assertEquals("at~456-", actualResultsFrc.get(1).getCombinedId());
		assertEquals("AssetType Eng", actualResultsEng.get(0).getProductType());
		assertEquals("AssetType Frc", actualResultsFrc.get(1).getProductType());
	}

	@Test
	void testConvertToProductGroupDTOList() {

		// Create mock CvProductsCategories and CvMasterListV
		CvProductsCategories cvProductsCategories = new CvProductsCategories();
		cvProductsCategories.setProductCategoryNameEng("ProductCategory Eng");

		CvMasterListV cvMasterListV = new CvMasterListV();
		cvMasterListV.setCvProductsCategories(cvProductsCategories);

		// Set as ArrayList
		ArrayList<CvMasterListV> cvMasterListVs = new ArrayList<>();
		cvMasterListVs.add(cvMasterListV);

		// Call the service
		ArrayList<ProductGroupDTO> actualResults = cvMasterListVService.convertToProductGroupDTOList(cvMasterListVs,
				CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("ProductCategory Eng", actualResults.get(0).getCategory().getDescription());
		assertEquals("0", actualResults.get(0).getCategory().getCode());
	}

	@Test
	void testFindAllPPEProducts() {

		// Create mock CvProductsCategories and CvMasterListV
		CvProductsCategories cvProductsCategories = new CvProductsCategories();
		cvProductsCategories.setProductCategoryId(987L);
		cvProductsCategories.setProductCategoryNameEng("ProductCategory Eng");
		cvProductsCategories.setProductCategoryNameFrc("ProductCategory Frc");

		CvMasterListV cvMasterListV = new CvMasterListV();
		cvMasterListV.setCvProductsCategories(cvProductsCategories);

		// Set as ArrayList
		ArrayList<CvMasterListV> cvMasterListVs = new ArrayList<>();
		cvMasterListVs.add(cvMasterListV);

		// Mock the repository
		when(iCvMasterListVRepository.getCvEnglishMasterList()).thenReturn(cvMasterListVs);
		when(iCvMasterListVRepository.getCvFrenchMasterList()).thenReturn(cvMasterListVs);

		// Call the service
		ArrayList<CvMasterListV> actualResultsEng = cvMasterListVService.findAllPPEProducts(CommonConstants.ENGLISH);
		ArrayList<CvMasterListV> actualResultsFrc = cvMasterListVService.findAllPPEProducts(CommonConstants.FRENCH);

		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
		assertEquals(987L, actualResultsEng.get(0).getCvProductsCategories().getProductCategoryId());
		assertEquals("ProductCategory Eng",
				actualResultsEng.get(0).getCvProductsCategories().getProductCategoryNameEng());
		assertEquals("ProductCategory Frc",
				actualResultsFrc.get(0).getCvProductsCategories().getProductCategoryNameFrc());
	}

	@Test
	void testFindMasterLists() {

		// Create requestParams
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("productTypeId", "123");

		// Mock Service entities
		when(entityManager.createQuery(any(String.class))).thenAnswer(invocation -> {
			when(query.toString()).thenReturn(invocation.getArgument(0));
			return query;
		});
		when(query.getResultList()).thenReturn(List.of());

		// Call the service method
		List<?> actualResults = cvMasterListVService.findMasterLists(requestParams, CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResults);
		assertTrue(actualResults.isEmpty());
		assertNotNull(query);
	}

	@Test
	void testGetProductGroupListResponse() {

		// Create Mock CodeDescriptionDTO and ProductGroupDTO
		CodeDescriptionDTO codeDescriptionDTO = new CodeDescriptionDTO();
		codeDescriptionDTO.setCode("123");
		codeDescriptionDTO.setDescription("Desc 1");

		ProductGroupDTO productGroupDTO = new ProductGroupDTO();
		productGroupDTO.setCategory(codeDescriptionDTO);
		productGroupDTO.setType(codeDescriptionDTO);

		// Set as ArrayList
		ArrayList<ProductGroupDTO> productGroupDTOS = new ArrayList<>();
		productGroupDTOS.add(productGroupDTO);

		// Call the service method
		ResponseEntity<?> actualResults = CvMasterListVService.getProductGroupListResponse(productGroupDTOS);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
		assertNotNull(actualResults.getBody());
	}

	@Test
	void testGetProductListResponse() {

		// Create mock productDTO
		ProductDTO productDTO = new ProductDTO();
		productDTO.setAttribute("Attribute 1");

		// Set as ArrayList
		ArrayList<ProductDTO> productDTOS = new ArrayList<>();
		productDTOS.add(productDTO);

		// Call the service methods
		ResponseEntity<?> actualResults = CvMasterListVService.getProductListResponse(productDTOS);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
		assertNotNull(actualResults.getBody());
	}

	@Test
	void testGroupProductsByCategories() {

		// Create mock CvManufacturers, CvProductsCategories, CvMasterListV
		CvManufacturers cvManufacturers = new CvManufacturers();
		cvManufacturers.setManufacturerId(1L);

		CvProductsCategories cvProductsCategories = new CvProductsCategories();
		cvProductsCategories.setProductCategoryId(987L);

		CvMasterListV cvMasterListV = new CvMasterListV();
		cvMasterListV.setCvManufacturers(cvManufacturers);
		cvMasterListV.setMasterListId(123L);
		cvMasterListV.setCvProductsCategories(cvProductsCategories);

		// Set as ArrayList
		ArrayList<CvMasterListV> cvMasterListVS = new ArrayList<>();
		cvMasterListVS.add(cvMasterListV);

		// Call the service method
		LinkedHashMap<Long, ProductGroupDTO> actualResults = CvMasterListVService
				.groupProductsByCategories(cvMasterListVS, CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResults);
		assertNotNull(actualResults.get(987L));
		assertEquals("987", actualResults.get(987L).getCategory().getCode());
	}
}
