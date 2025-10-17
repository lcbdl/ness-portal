package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.*;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.sql.Date;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.CriteriaBuilder;
import javax.persistence.criteria.CriteriaQuery;
import javax.persistence.criteria.Order;
import javax.persistence.criteria.Predicate;
import javax.persistence.criteria.Root;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.Mockito;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.PageImpl;

import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;
import ca.gc.hc.sdp.api.repository.ICvFutureShipmentsVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentDTO;
import ca.gc.hc.sdp.common.dtos.FutureExpectedShippmentFieldsDTO;

public class CvFutureShipmentsVServiceTest {

	@Mock
	private ICvFutureShipmentsVRepository iCvFutureShipmentsVRepository;
	@Mock
	private EntityManager entityManager;
	@Mock
	private CriteriaBuilder criteriaBuilder;
	@Mock
	private CriteriaQuery<String> criteriaQuery;
	@Mock
	private Predicate predicate;
	@Mock
	private Root<CvFutureShipmentsV> root;
	@Mock
	private TypedQuery<String> typedQuery;
	@InjectMocks
	private CvFutureShipmentsVService cvFutureShipmentsVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertEntityToCvFutureShipmentsDTOs() {

		// Create mock CvFutureShipmentsV. Set them as List
		CvFutureShipmentsV cvFutureShipmentsV1 = new CvFutureShipmentsV();
		cvFutureShipmentsV1.setSupplierEng("Supplier Eng");
		cvFutureShipmentsV1.setShipmentStatusEng("Active");
		cvFutureShipmentsV1.setRowUid("1");
		cvFutureShipmentsV1.setShippedDate(Date.valueOf("2025-03-01"));
		cvFutureShipmentsV1.setExpectedUnits(123L);
		cvFutureShipmentsV1.setExpectedPallets(12L);
		cvFutureShipmentsV1.setProductCategoryEng("PPE");
		cvFutureShipmentsV1.setSizeEng("Size 1");
		cvFutureShipmentsV1.setQualityEng("Good");
		cvFutureShipmentsV1.setModel("Model 1");

		CvFutureShipmentsV cvFutureShipmentsV2 = new CvFutureShipmentsV();
		cvFutureShipmentsV2.setSupplierFrc("Supplier Frc");
		cvFutureShipmentsV2.setShipmentStatusFrc("Packaging");
		cvFutureShipmentsV2.setRowUid("2");
		cvFutureShipmentsV2.setShippedDate(Date.valueOf("2025-03-01"));
		cvFutureShipmentsV2.setExpectedUnits(12L);
		cvFutureShipmentsV2.setExpectedPallets(1L);
		cvFutureShipmentsV2.setProductCategoryFrc("Mask");
		cvFutureShipmentsV2.setSizeFrc("Size 2");
		cvFutureShipmentsV2.setQualityFrc("Poor");
		cvFutureShipmentsV2.setModel("Model 2");

		ArrayList<CvFutureShipmentsV> cvFutureShipmentsVList = new ArrayList<CvFutureShipmentsV>();
		cvFutureShipmentsVList.add(cvFutureShipmentsV1);
		cvFutureShipmentsVList.add(cvFutureShipmentsV2);

		// Call the Service
		ArrayList<FutureExpectedShippmentDTO> actualResultEng = cvFutureShipmentsVService
				.convertEntityToCvFutureShipmentsDTOs(cvFutureShipmentsVList, CommonConstants.ENGLISH);
		ArrayList<FutureExpectedShippmentDTO> actualResultFrc = cvFutureShipmentsVService
				.convertEntityToCvFutureShipmentsDTOs(cvFutureShipmentsVList, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals("Supplier Eng", actualResultEng.get(0).getSupplier());
		assertEquals("Active", actualResultEng.get(0).getShipmentStatus());
		assertEquals("1", actualResultEng.get(0).getRowUId());
		assertEquals("2025-03-01", actualResultEng.get(0).getShippedDate());
		assertEquals("123", actualResultEng.get(0).getExpUnits());
		assertEquals("12", actualResultEng.get(0).getEstPallets());

		assertNotNull(actualResultFrc);
		assertEquals("Supplier Frc", actualResultFrc.get(1).getSupplier());
		assertEquals("Packaging", actualResultFrc.get(1).getShipmentStatus());
		assertEquals("2", actualResultFrc.get(1).getRowUId());
		assertEquals("2025-03-01", actualResultFrc.get(1).getShippedDate());
		assertEquals("12", actualResultFrc.get(1).getExpUnits());
		assertEquals("1", actualResultFrc.get(1).getEstPallets());
	}

	@Test
	void testCountAllByRequestorId() {

		// Set variables
		Long requestorId = 1L;

		// Mock the repository call
		when(iCvFutureShipmentsVRepository.countByRequestorId(anyLong())).thenReturn(requestorId);

		// Call the Service
		Long actualResult = cvFutureShipmentsVService.countAllByRequestorId(requestorId);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(Long.valueOf(1L), actualResult);

		// Verify the Repository was called once
		verify(iCvFutureShipmentsVRepository, times(1)).countByRequestorId(anyLong());
	}

	@Test
	void testFindAllFutureShipmentsByRequestorId() {

		// Create mock CvFutureShipmentsVs
		CvFutureShipmentsV cvFutureShipmentsV1 = new CvFutureShipmentsV();
		cvFutureShipmentsV1.setId(1L);
		cvFutureShipmentsV1.setRequestorId(1L);

		CvFutureShipmentsV cvFutureShipmentsV2 = new CvFutureShipmentsV();
		cvFutureShipmentsV2.setId(2L);
		cvFutureShipmentsV2.setRequestorId(1L);

		// Add them to list
		ArrayList<CvFutureShipmentsV> cvFutureShipmentsVList = new ArrayList<CvFutureShipmentsV>();
		cvFutureShipmentsVList.add(cvFutureShipmentsV1);
		cvFutureShipmentsVList.add(cvFutureShipmentsV2);

		// Mock Repository call
		when(iCvFutureShipmentsVRepository.findFutureShipmentsByRequestorId(anyLong()))
				.thenReturn(cvFutureShipmentsVList);

		// Call the service
		ArrayList<CvFutureShipmentsV> actualResult = cvFutureShipmentsVService.findAllFutureShipmentsByRequestorId(1L);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(Long.valueOf(1), actualResult.get(0).getId());
		assertEquals(Long.valueOf(1), actualResult.get(0).getRequestorId());
		assertEquals(Long.valueOf(2), actualResult.get(1).getId());
		assertEquals(Long.valueOf(1), actualResult.get(1).getRequestorId());

	}

	@Test
	void testFindAllFutureShipmentsByRequestorIdWithParams2() {

		// Set mock variables
		int pageNo = 0;
		int pageSize = 5;
		Optional<String[]> sortBy = Optional.of(new String[]{"supplierEng", "supplierFrc"});
		// Optional<String[]> sortByEmpty = Optional.empty();

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("status", "Inactive");
		requestParams.put("category", "Category 2");
		requestParams.put("size", "Size 2");
		requestParams.put("supplier", "Supplier 2");
		requestParams.put("searchBy", "supplier");
		requestParams.put("searchStringEng", "supplier");
		requestParams.put("searchStringFrc", "supplier");

		// Create mock CvFutureShipmentsVs
		CvFutureShipmentsV cvFutureShipmentsV1 = new CvFutureShipmentsV();
		cvFutureShipmentsV1.setId(1L);
		cvFutureShipmentsV1.setRequestorId(1L);

		List<CvFutureShipmentsV> cvFutureShipmentsVList = List.of(cvFutureShipmentsV1);

		Page<CvFutureShipmentsV> page = new PageImpl<CvFutureShipmentsV>(cvFutureShipmentsVList);

		// Mock the Repository call
		when(iCvFutureShipmentsVRepository.findAll(any(), any(Pageable.class))).thenReturn(page);

		// Call the Service
		Page<CvFutureShipmentsV> actualResultEng = cvFutureShipmentsVService.findAllFutureShipmentsByRequestorId(1L,
				pageNo, pageSize, sortBy, requestParams, CommonConstants.ENGLISH);
		Page<CvFutureShipmentsV> actualResultFrc = cvFutureShipmentsVService.findAllFutureShipmentsByRequestorId(1L,
				pageNo, pageSize, sortBy, requestParams, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals(Long.valueOf(1), actualResultEng.getContent().get(0).getRequestorId());
		assertEquals(Long.valueOf(1L), actualResultEng.getContent().get(0).getId());
		assertEquals(1, actualResultEng.getSize());

		assertNotNull(actualResultFrc);
		assertEquals(Long.valueOf(1), actualResultFrc.getContent().get(0).getRequestorId());
		assertEquals(Long.valueOf(1L), actualResultFrc.getContent().get(0).getId());
		assertEquals(1, actualResultFrc.getSize());
	}

	@Test
	void testFindAllFutureShipmentsByRequestorIdWithoutParams2() {

		// Set mock variables
		int pageNo = 0;
		int pageSize = 5;
		Optional<String[]> sortBy = Optional.empty();
		Map<String, String> requestParams = new HashMap<>();

		// Create mock CvFutureShipmentsVs
		CvFutureShipmentsV cvFutureShipmentsV1 = new CvFutureShipmentsV();
		cvFutureShipmentsV1.setId(1L);
		cvFutureShipmentsV1.setRequestorId(1L);

		// Set as List and set List to Page
		List<CvFutureShipmentsV> cvFutureShipmentsVList = List.of(cvFutureShipmentsV1);
		Page<CvFutureShipmentsV> page = new PageImpl<CvFutureShipmentsV>(cvFutureShipmentsVList);

		// Mock the Repository call
		when(iCvFutureShipmentsVRepository.findAll(any(), any(Pageable.class))).thenReturn(page);

		// Call the Service
		Page<CvFutureShipmentsV> actualResult = cvFutureShipmentsVService.findAllFutureShipmentsByRequestorId(1L,
				pageNo, pageSize, sortBy, requestParams, CommonConstants.ENGLISH);

		assertNotNull(actualResult);
		assertEquals(Long.valueOf(1), actualResult.getContent().get(0).getRequestorId());
		assertEquals(Long.valueOf(1), actualResult.getContent().get(0).getId());
	}

	@Test
	void testFindDistinctFieldsWithoutParams() {

		// Create mock requestParams
		Map<String, String> requestParams = new HashMap<>();

		// Mock the Repository calls
		when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
		when(entityManager.createQuery(Mockito.<CriteriaQuery<String>>any()))
				.thenReturn((TypedQuery<String>) typedQuery);

		when(criteriaBuilder.createQuery(String.class)).thenReturn(criteriaQuery);
		when(criteriaBuilder.equal(any(), any())).thenReturn(predicate);

		when(criteriaQuery.from(CvFutureShipmentsV.class)).thenReturn(root);
		when(criteriaQuery.select(any())).thenReturn(criteriaQuery);
		when(criteriaQuery.distinct(anyBoolean())).thenReturn(criteriaQuery);
		when(criteriaQuery.orderBy(any(Order.class))).thenReturn(criteriaQuery);

		when(typedQuery.setHint(anyString(), any())).thenReturn(typedQuery);
		when(typedQuery.getResultList()).thenReturn(Arrays.asList());

		// Call the Service
		FutureExpectedShippmentFieldsDTO actualResultEng = cvFutureShipmentsVService.findDistinctFields(1L,
				requestParams, CommonConstants.ENGLISH);
		FutureExpectedShippmentFieldsDTO actualResultFrc = cvFutureShipmentsVService.findDistinctFields(1L,
				requestParams, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertNotNull(actualResultFrc);
	}

	@Test
	void testFindDistinctFieldsWithParams() {

		// Create mock variables
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("status", "Inactive");
		requestParams.put("productType", "productType 1");
		requestParams.put("category", "Category 1");
		requestParams.put("size", "Size 1");
		requestParams.put("supplier", "Supplier 1");

		// Mock the repository calls
		when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
		when(criteriaBuilder.createQuery(String.class)).thenReturn(criteriaQuery);
		when(criteriaBuilder.equal(any(), any())).thenReturn(predicate);
		when(criteriaQuery.from(CvFutureShipmentsV.class)).thenReturn(root);

		// Call the Service (End and Frc)
		FutureExpectedShippmentFieldsDTO actualResultEng = cvFutureShipmentsVService.findDistinctFields(1L,
				requestParams, CommonConstants.ENGLISH);
		FutureExpectedShippmentFieldsDTO actualResultFrc = cvFutureShipmentsVService.findDistinctFields(1L,
				requestParams, CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals("Inactive", actualResultEng.statuses.get(0));
		assertEquals("productType 1", actualResultEng.productTypes.get(0));
		assertEquals("Category 1", actualResultEng.productCategories.get(0));
		assertEquals("Size 1", actualResultEng.sizes.get(0));
		assertEquals("Supplier 1", actualResultEng.suppliers.get(0));

		assertNotNull(actualResultFrc);
		assertEquals("Inactive", actualResultFrc.statuses.get(0));
		assertEquals("productType 1", actualResultFrc.productTypes.get(0));
		assertEquals("Category 1", actualResultFrc.productCategories.get(0));
		assertEquals("Size 1", actualResultFrc.sizes.get(0));
		assertEquals("Supplier 1", actualResultFrc.suppliers.get(0));
	}

	@Test
	void testGetFutureShipmentsResponse() {

		// Create mock CvFutureShipmentsVs
		CvFutureShipmentsV cvFutureShipmentsV1 = new CvFutureShipmentsV();
		cvFutureShipmentsV1.setId(1L);
		cvFutureShipmentsV1.setRequestorId(1L);

		ArrayList<CvFutureShipmentsV> cvFutureShipmentsVList = new ArrayList<>(List.of(cvFutureShipmentsV1));

		// Call the Service
		ResponseEntity<?> actualResultEng = cvFutureShipmentsVService.getFutureShipmentsResponse(cvFutureShipmentsVList,
				CommonConstants.ENGLISH);
		ResponseEntity<?> actualResultFrc = cvFutureShipmentsVService.getFutureShipmentsResponse(cvFutureShipmentsVList,
				CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals(200, actualResultEng.getStatusCodeValue());

		assertNotNull(actualResultFrc);
		assertEquals(200, actualResultFrc.getStatusCodeValue());
	}
}
