package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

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
import javax.persistence.criteria.Root;
import javax.persistence.criteria.Predicate;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import ca.gc.hc.sdp.api.repository.CvRepositorySpecification;
import ca.gc.hc.sdp.api.repository.ICvStopshipRequestsVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.StopShipRequestsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentsFieldsDTO;

public class CvStopshipRequestsVServiceTest {

	@Mock
	private EntityManager entityManager;
	@Mock
	private CriteriaBuilder criteriaBuilder;
	@Mock
	private CriteriaQuery<String> query;
	@Mock
	private Root<CvStopshipRequestsV> root;
	@Mock
	private Predicate predicate;
	@Mock
	private TypedQuery<String> typedQuery;
	@Mock
	private ICvStopshipRequestsVRepository iCvStopshipRequestsVRepository;
	@Mock
	private CvRepositorySpecification cvRepositorySpecification;

	@InjectMocks
	private CvStopshipRequestsVService cvStopshipRequestsVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToStopshipRequestsDTOs() {

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(
				new Object[]{"John Doe", "Pending", "Type1", "Category1", "Large", "High", "Supplier1", "Manufacturer1",
						"Attribute1", "en"},
				new Object[]{"Jean Dupont", "En attente", "Type1F", "Category1F", "Grand", "Haute", "Fournisseur1",
						"Fabricant1", "Attribut1", "fr"});

		// Loop through each test case
		for (Object[] testCase : testCases) {

			String language = (String) testCase[9];

			// Create cvStopshipRequestsV based on the language
			CvStopshipRequestsV cvStopshipRequestsV = new CvStopshipRequestsV();

			if (language.equals("ENGLISH")) {
				cvStopshipRequestsV.setRequestorEng((String) testCase[0]);
				cvStopshipRequestsV.setRequestStatusEng((String) testCase[1]);
				cvStopshipRequestsV.setProductTypeEng((String) testCase[2]);
				cvStopshipRequestsV.setProductCategoryEng((String) testCase[3]);
				cvStopshipRequestsV.setSizeEng((String) testCase[4]);
				cvStopshipRequestsV.setQualityEng((String) testCase[5]);
				cvStopshipRequestsV.setSupplierEng((String) testCase[6]);
				cvStopshipRequestsV.setManufacturerEng((String) testCase[7]);
				cvStopshipRequestsV.setProductAttributeEng((String) testCase[8]);
			} else if (language.equals("FRENCH")) {
				cvStopshipRequestsV.setRequestorFrc((String) testCase[0]);
				cvStopshipRequestsV.setRequestStatusFrc((String) testCase[1]);
				cvStopshipRequestsV.setProductTypeFrc((String) testCase[2]);
				cvStopshipRequestsV.setProductCategoryFrc((String) testCase[3]);
				cvStopshipRequestsV.setSizeFrc((String) testCase[4]);
				cvStopshipRequestsV.setQualityFrc((String) testCase[5]);
				cvStopshipRequestsV.setSupplierFrc((String) testCase[6]);
				cvStopshipRequestsV.setManufacturerFrc((String) testCase[7]);
				cvStopshipRequestsV.setProductAttributeFrc((String) testCase[8]);
			}

			// Call the service method
			List<StopShipRequestsDTO> actualResult = cvStopshipRequestsVService
					.convertEntityToStopshipRequestsDTOs(new ArrayList<>(List.of(cvStopshipRequestsV)), language);

			// Validate the results
			assertNotNull(actualResult);
			assertEquals(1, actualResult.size());
		}
	}

	@Test
	void testCountAllByRequestorId() {
		// Mock the repository method
		when(iCvStopshipRequestsVRepository.countByRequestorId(anyLong())).thenReturn(42L);

		// Call the service
		Long actualResult = cvStopshipRequestsVService.countAllByRequestorId(432L);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(42L, actualResult);
	}

	@Test
	void testFindAllStopshipRequestsByRequestorId() {

		// Create test cases
		List<Object[]> testCases = Arrays.asList(
				new Object[]{1L, 0, 10, Optional.of(new String[]{"requestStatus,asc"}), new Date(), new Date(), true,
						"Pending", "Electronics", "Gadgets", "Large", "ABC Corp", "en"},
				new Object[]{2L, 1, 20, Optional.empty(), new Date(), new Date(), false, "Approved", "Furniture",
						"Appliances", "Medium", "XYZ Ltd", "fr"});

		for (Object[] testCase : testCases) {
			Long requestorId = (Long) testCase[0];
			int pageNo = (Integer) testCase[1];
			int pageSize = (Integer) testCase[2];
			Optional<String[]> sortBy = (Optional<String[]>) testCase[3];
			Date startDate = (Date) testCase[4];
			Date endDate = (Date) testCase[5];
			Boolean findAll = (Boolean) testCase[6];
			Map<String, String> requestParams = new HashMap<>();
			requestParams.put(CommonConstants.FIELD_REQUEST_STATUS, (String) testCase[7]);
			requestParams.put(CommonConstants.FIELD_PRODUCT_TYPE, (String) testCase[8]);
			requestParams.put(CommonConstants.FIELD_PRODUCT_CATEGORY, (String) testCase[9]);
			requestParams.put(CommonConstants.FIELD_SIZE, (String) testCase[10]);
			requestParams.put(CommonConstants.FIELD_SUPPLIER, (String) testCase[11]);
			String language = (String) testCase[12];
			Page<CvStopshipRequestsV> mockPage = new PageImpl<>(List.of(new CvStopshipRequestsV()));

			// Mock the repository methods
			when(cvRepositorySpecification.findAllBetweenDates(any(), any(), anyString(), any()))
					.thenReturn(mock(Specification.class));

			when(cvRepositorySpecification.getStopShipSpecFromDatesAndExample(any(), any(), any()))
					.thenReturn(mock(Specification.class));

			when(iCvStopshipRequestsVRepository.findAll(any(Specification.class), any(Pageable.class)))
					.thenReturn(mockPage);

			// Call the service method
			Page<CvStopshipRequestsV> actualResults = cvStopshipRequestsVService.findAllStopshipRequestsByRequestorId(
					requestorId, pageNo, pageSize, sortBy, startDate, endDate, findAll, requestParams, language);

			// Validate the result
			assertNotNull(actualResults);
			assertEquals(mockPage.getTotalElements(), actualResults.getTotalElements());
		}
	}

	@Test
	void testFindAllStopshipRequestsByRequestorId2() {
		// Create mock CvStopshipRequestsV
		CvStopshipRequestsV cvStopshipRequestsV = new CvStopshipRequestsV();
		cvStopshipRequestsV.setId(954L);

		// Mock the repository
		when(iCvStopshipRequestsVRepository.findStopshipRequestsByRequestorId(anyLong()))
				.thenReturn(new ArrayList<>(List.of(cvStopshipRequestsV)));

		// Call the service method
		ArrayList<CvStopshipRequestsV> actualResults = cvStopshipRequestsVService
				.findAllStopshipRequestsByRequestorId(454L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(954L, actualResults.get(0).getId());
	}

	@Test
	void testFindDistinctFields() {

		// Create the test cases
		List<Object[]> testCases = Arrays.asList(
				new Object[]{1L, "Pending", "Electronics", "Gadgets", "Large", "ABC Corp", CommonConstants.ENGLISH},
				new Object[]{1L, "En attente", "Électronique", "Gadgets", "Grand", "ABC Corp", CommonConstants.FRENCH});

		// Loop through each test case
		for (Object[] testCase : testCases) {

			Long requestorId = (Long) testCase[0];
			String requestStatus = (String) testCase[1];
			String productType = (String) testCase[2];
			String productCategory = (String) testCase[3];
			String size = (String) testCase[4];
			String supplier = (String) testCase[5];
			String language = (String) testCase[6];

			// Set requestParams values
			Map<String, String> requestParams = new HashMap<>();
			requestParams.put(CommonConstants.FIELD_REQUEST_STATUS, requestStatus);
			requestParams.put(CommonConstants.FIELD_PRODUCT_TYPE, productType);
			requestParams.put(CommonConstants.FIELD_PRODUCT_CATEGORY, productCategory);
			requestParams.put(CommonConstants.FIELD_SIZE, size);
			requestParams.put(CommonConstants.FIELD_SUPPLIER, supplier);

			when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
			when(criteriaBuilder.createQuery(String.class)).thenReturn(query);
			when(query.from(CvStopshipRequestsV.class)).thenReturn(root);
			when(entityManager.createQuery(any(CriteriaQuery.class))).thenReturn(typedQuery);
			when(criteriaBuilder.equal(any(), any())).thenReturn(predicate);

			// Call the service method
			StopShipmentsFieldsDTO actualResults = cvStopshipRequestsVService.findDistinctFields(requestorId,
					requestParams, language);

			// Validate the results
			assertNotNull(actualResults);
			assertEquals(productType, actualResults.getProductTypes().get(0));
			assertEquals(productCategory, actualResults.getProductCategories().get(0));
			assertEquals(size, actualResults.getSizes().get(0));
			assertEquals(supplier, actualResults.getSuppliers().get(0));
		}
	}

	@Test
	void testGetStopshipRequestsResponse() {

		// Create mock CvStopshipRequestsV
		CvStopshipRequestsV cvStopshipRequestsV = new CvStopshipRequestsV();
		cvStopshipRequestsV.setId(897L);

		// Mock the repository
		when(iCvStopshipRequestsVRepository.findStopshipRequestsByRequestorId(anyLong()))
				.thenReturn(new ArrayList<>(List.of(cvStopshipRequestsV)));

		// Call the service method
		ArrayList<CvStopshipRequestsV> actualResults = cvStopshipRequestsVService
				.findAllStopshipRequestsByRequestorId(897L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(cvStopshipRequestsV, actualResults.get(0));

	}
}
