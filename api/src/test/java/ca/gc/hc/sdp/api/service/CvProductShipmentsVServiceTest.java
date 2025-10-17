package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Date;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Predicate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.ArgumentMatchers;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.ResponseEntity;

import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.api.repository.CvRepositorySpecification;
import ca.gc.hc.sdp.api.repository.ICvProductShipmentsRepository;
import ca.gc.hc.sdp.common.dtos.ProductShipmentDTO;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;

public class CvProductShipmentsVServiceTest {

	@Mock
	private ICvProductShipmentsRepository iCvProductShipmentsRepository;
	@Mock
	private CvRepositorySpecification cvRepositorySpecification;
	@Mock
	private EntityManager entityManager;
	@Mock
	private CriteriaBuilder criteriaBuilder;
	@Mock
	private CriteriaQuery<String> criteriaQuery;
	@Mock
	private Root<CvProductShipmentsV> root;
	@Mock
	private Predicate predicate;
	@Mock
	private TypedQuery<String> typedQuery;

	@InjectMocks
	private CvProductShipmentsVService cvProductShipmentsVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToProductShipmentDTOs() {
		// Create mock CvProductShipmentsV
		CvProductShipmentsV cvProductShipmentsV = new CvProductShipmentsV();
		cvProductShipmentsV.setShippedDate(new Date(2023 - 04 - 04));
		cvProductShipmentsV.setExpiryDate(new Date(2028 - 04 - 04));
		cvProductShipmentsV.setShippedUnits(12L);
		cvProductShipmentsV.setLotNumber("987");
		cvProductShipmentsV.setSku("CSK29345");
		cvProductShipmentsV.setTrackingIdentifier("STI123");
		cvProductShipmentsV.setUnitsPerPackage(6L);

		ArrayList<CvProductShipmentsV> cvProductShipmentsVS = new ArrayList<>();
		cvProductShipmentsVS.add(cvProductShipmentsV);

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{"en", cvProductShipmentsVS},
				new Object[]{"fr", cvProductShipmentsVS}, new Object[]{"en", new ArrayList<CvProductShipmentsV>()});

		// Loop through each test case
		for (Object[] testCase : testCases) {

			// Set variables
			String language = (String) testCase[0];
			ArrayList<CvProductShipmentsV> arrayList = (ArrayList<CvProductShipmentsV>) testCase[1];

			// Call the service
			ArrayList<ProductShipmentDTO> actualResults = cvProductShipmentsVService
					.convertEntityToProductShipmentDTOs(arrayList, language);

			// Validate the results
			assertNotNull(actualResults);
		}

	}

	@Test
	void testCountAllByRequestorId() {

		// Mock the reposiltory
		when(iCvProductShipmentsRepository.countByPtOgdId(anyLong())).thenReturn(15L);

		// Call the service
		long actualResults = cvProductShipmentsVService.countAllByRequestorId(789L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(15L, actualResults);
	}

	@Test
	void testFindAllProductShipmentByRequestorId() {

		// Create mock CvProductShipmentsV
		CvProductShipmentsV cvProductShipmentsV = new CvProductShipmentsV();

		// Mock the reposiltory
		when(iCvProductShipmentsRepository.findProductShipmentsVByRequestorId(anyLong()))
				.thenReturn(new ArrayList<>(Arrays.asList(cvProductShipmentsV)));

		// Call the service
		ArrayList<CvProductShipmentsV> actualResults = cvProductShipmentsVService
				.findAllProductShipmentByRequestorId(789L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testFindAllProductShipmentByRequestorId2() {

		// Set mock variables
		int pageNo = 0;
		int pageSize = 5;
		Optional<String[]> sortBy = Optional.of(new String[]{"supplierEng", "supplierFrc"});

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("shippedDate", "2023-04-04");
		requestParams.put("productType", "Type 1");
		requestParams.put("category", "category 2");
		requestParams.put("supplier", "supplier 2");
		requestParams.put("size", "Size 2");
		requestParams.put("quality", "quality 2");
		requestParams.put("searchBy", "2023-02-02");

		// Create mock CvFutureShipmentsVs
		CvProductShipmentsV cvProductShipmentsV = new CvProductShipmentsV();
		cvProductShipmentsV.setId(1L);

		List<CvProductShipmentsV> cvProductShipmentsVList = List.of(cvProductShipmentsV);

		Page<CvProductShipmentsV> page = new PageImpl<CvProductShipmentsV>(cvProductShipmentsVList);

		// Mock the Repository call
		when(iCvProductShipmentsRepository.findAll(ArgumentMatchers.<Specification<CvProductShipmentsV>>any(),
				any(Pageable.class))).thenReturn(page);

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{null, null, false, "fr", new HashMap<>()},
				new Object[]{null, null, true, "en", new HashMap<>()},
				new Object[]{new Date(2025 / 03 / 19), new Date(2025 / 04 / 19), true, "fr", requestParams},
				new Object[]{new Date(2025 / 03 / 19), new Date(2025 / 04 / 19), true, "en", requestParams});

		// Loop through each test case
		for (Object[] testCase : testCases) {

			Date startDate = (Date) testCase[0];
			Date endDate = (Date) testCase[1];
			Boolean findAll = (Boolean) testCase[2];
			String language = (String) testCase[3];
			Map<String, String> params = (Map<String, String>) testCase[4];

			// Call the Service
			Page<CvProductShipmentsV> actualResults = cvProductShipmentsVService.findAllProductShipmentByRequestorId(1L,
					pageNo, pageSize, sortBy, startDate, endDate, findAll, params, language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.getTotalElements());
		}
	}

	@Test
	void testFindAllProductShipmentsByRequestorId() throws ParseException {

		// Set mock variables
		int pageNo = 0;
		int pageSize = 5;
		Optional<String[]> sortBy = Optional.of(new String[]{"supplierEng", "supplierFrc"});

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("productType", "Mask");
		requestParams.put("category", "Category 4");
		requestParams.put("supplier", "Supplier 2");
		requestParams.put("size", "Large");
		requestParams.put("quality", "Good");
		requestParams.put("searchBy", "supplierEng");

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{null, null, "filterAfterStart"},
				new Object[]{null, "2025-03-19", "filterBeforeEnd"},
				new Object[]{"2025-03-19", null, "filterAfterStart"},
				new Object[]{"2025-03-19", "2025-04-19", "filterBetween"});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			String startDate = (String) testCase[0];
			String endDate = (String) testCase[1];
			String expectedMethod = (String) testCase[2];

			requestParams.put("startDate", startDate);
			requestParams.put("endDate", endDate);

			List<CvProductShipmentsV> mockProductShipments = List.of(new CvProductShipmentsV(),
					new CvProductShipmentsV());

			// Mock repository behavior
			switch (expectedMethod) {
				case "filterAfterStart" :
					when(iCvProductShipmentsRepository.filterAfterStart(anyLong(), any(), anyString(), anyString(),
							anyString(), anyString(), anyString(), anyString())).thenReturn(mockProductShipments);
					break;
				case "filterBeforeEnd" :
					when(iCvProductShipmentsRepository.filterBeforeEnd(anyLong(), any(), anyString(), anyString(),
							anyString(), anyString(), anyString(), anyString(), anyBoolean()))
									.thenReturn(mockProductShipments);
					break;
				case "filterBetween" :
					when(iCvProductShipmentsRepository.filterBetween(anyLong(), any(), any(), anyString(), anyString(),
							anyString(), anyString(), anyString(), anyString())).thenReturn(mockProductShipments);
					break;
			}

			// Call the service method
			Page<CvProductShipmentsV> actualResults = cvProductShipmentsVService
					.findAllProductShipmentsByRequestorId(321L, pageNo, pageSize, sortBy, requestParams, "fr");

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(2, actualResults.getTotalElements());
		}
	}

	@Test
	void testFindDistinctFieldsByRequestorId() {

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("productType", "Mask");
		requestParams.put("category", "Category 4");
		requestParams.put("supplier", "Supplier 2");
		requestParams.put("size", "Large");
		requestParams.put("quality", "Good");

		// Mock Service entities
		when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
		when(entityManager.createQuery(criteriaQuery)).thenReturn(typedQuery);

		when(criteriaBuilder.createQuery(String.class)).thenReturn(criteriaQuery);
		when(criteriaBuilder.equal(any(), any())).thenReturn(predicate);

		when(criteriaQuery.from(CvProductShipmentsV.class)).thenReturn(root);
		when(criteriaQuery.select(any())).thenReturn(criteriaQuery);
		when(criteriaQuery.distinct(anyBoolean())).thenReturn(criteriaQuery);
		when(criteriaQuery.orderBy(any(Order.class))).thenReturn(criteriaQuery);

		when(typedQuery.getResultList()).thenReturn(Arrays.asList("Type1"));

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(new Object[]{"fr", requestParams}, new Object[]{"en", requestParams},
				new Object[]{"fr", new HashMap<>()}, new Object[]{"en", new HashMap<>()});

		// Loop through each test case
		for (Object[] testCase : testCases) {
			// Set variables
			String language = (String) testCase[0];
			Map<String, String> params = (Map<String, String>) testCase[1];

			// Call the service
			ProductShipmentFieldsDTO actualResults = cvProductShipmentsVService.findDistinctFieldsByRequestorId(12L,
					params, language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(1, actualResults.getProductTypes().size());

		}
	}

	@Test
	void testGetProductShipmentResponse() {

		// Create mock ArrayList
		ArrayList<CvProductShipmentsV> cvProductShipmentsVS = new ArrayList<CvProductShipmentsV>();

		// Call the service method
		ResponseEntity<?> actualResults = cvProductShipmentsVService.getProductShipmentResponse(cvProductShipmentsVS,
				"en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
	}

	@Test
	void testPopulateProductShipmentDTOBasedOnLanguage() {

		// Create mock CvProductShipmentsV and ProductShipmentDTO
		CvProductShipmentsV cvProductShipmentsV = new CvProductShipmentsV();
		cvProductShipmentsV.setPtOgdFrc("12345-FR");
		cvProductShipmentsV.setPtOgdEng("12345-EN");
		cvProductShipmentsV.setSourceFrc("Fournisseur A");
		cvProductShipmentsV.setSourceEng("Supplier A");
		cvProductShipmentsV.setProductTypeFrc("Type de Produit A");
		cvProductShipmentsV.setProductTypeEng("Product Type A");
		cvProductShipmentsV.setProductCategoryFrc("Catégorie A");
		cvProductShipmentsV.setProductCategoryEng("Category A");
		cvProductShipmentsV.setManufacturerFrc("Fabricant A");
		cvProductShipmentsV.setManufacturerEng("Manufacturer A");
		cvProductShipmentsV.setQualityFrc("Haute Qualité");
		cvProductShipmentsV.setQualityEng("High Quality");
		cvProductShipmentsV.setSizeFrc("Grande");
		cvProductShipmentsV.setSizeEng("Large");
		cvProductShipmentsV.setModel("Model-X");
		cvProductShipmentsV.setCarrierName("CarrierXYZ");
		cvProductShipmentsV.setSupplierFrc("Fournisseur B");
		cvProductShipmentsV.setSupplierEng("Supplier B");

		ProductShipmentDTO productShipmentDTO = new ProductShipmentDTO();

		// Call the service method
		CvProductShipmentsVService.populateProductShipmentDTOBasedOnLanguage(cvProductShipmentsV, productShipmentDTO,
				"en");
		CvProductShipmentsVService.populateProductShipmentDTOBasedOnLanguage(cvProductShipmentsV, productShipmentDTO,
				"fr");
		CvProductShipmentsVService.populateProductShipmentDTOBasedOnLanguage(new CvProductShipmentsV(),
				productShipmentDTO, "en");
	}
}
