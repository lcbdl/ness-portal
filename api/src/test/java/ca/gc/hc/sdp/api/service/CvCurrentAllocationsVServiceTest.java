package ca.gc.hc.sdp.api.service;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import static org.junit.Assert.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyBoolean;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import org.mockito.*;
import org.springframework.data.domain.*;
import org.springframework.http.ResponseEntity;

import java.util.*;

import javax.persistence.EntityManager;
import javax.persistence.TypedQuery;
import javax.persistence.criteria.*;

import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;
import ca.gc.hc.sdp.api.entity.CvMasterListAttachments;
import ca.gc.hc.sdp.api.repository.ICvCurrentAllocationsVRepository;
import ca.gc.hc.sdp.api.repository.ICvMasterListAttachmentsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsDTO;
import ca.gc.hc.sdp.common.dtos.CurrentAllocationsFieldsDTO;
import ca.gc.hc.sdp.common.dtos.MasterListAttachmentsDTO;

public class CvCurrentAllocationsVServiceTest {

	@Mock
	private ICvCurrentAllocationsVRepository iCvCurrentAllocationsVRepository;
	@Mock
	private ICvMasterListAttachmentsRepository iCvMasterListAttachmentsRepository;
	@Mock
	private EntityManager entityManager;
	@Mock
	private CriteriaBuilder criteriaBuilder;
	@Mock
	private CriteriaQuery<String> criteriaQuery;
	@Mock
	private Root<CvCurrentAllocationsV> root;
	@Mock
	private Path<Object> path;
	@Mock
	private Order order;
	@Mock
	private TypedQuery<String> typedQuery;

	@InjectMocks
	private CvCurrentAllocationsVService cvCurrentAllocationsVService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

	}

	@Test
	void testConvertEntityToCurrentAllocationsDTOs() {

		// Create mock CvCurrentAllocationsV
		Long Id1 = 1L;
		Long Id2 = 2L;
		String language = CommonConstants.ENGLISH;;

		CvCurrentAllocationsV cvCurrentAllocationsV1 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV1.setMasterListId(Id1);
		cvCurrentAllocationsV1.setSupplierEng("Supplier 1");
		cvCurrentAllocationsV1.setStatusEng("Active");
		cvCurrentAllocationsV1.setModel("Model 1");

		CvCurrentAllocationsV cvCurrentAllocationsV2 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV2.setMasterListId(Id2);
		cvCurrentAllocationsV2.setSupplierEng("Supplier 2");
		cvCurrentAllocationsV2.setStatusEng("Inactive");
		cvCurrentAllocationsV2.setModel("Model 2");

		// Add them to an ArrayList
		ArrayList<CvCurrentAllocationsV> mockCurrentAllocationsVList = new ArrayList<>();
		mockCurrentAllocationsVList.add(cvCurrentAllocationsV1);
		mockCurrentAllocationsVList.add(cvCurrentAllocationsV2);

		// Mock the repository call
		when(iCvMasterListAttachmentsRepository.findAllExceptFileByMasterListId(anyLong()))
				.thenReturn(new ArrayList<>());

		// Call the method on service
		ArrayList<CurrentAllocationsDTO> actualResults = cvCurrentAllocationsVService
				.convertEntityToCurrentAllocationsDTOs(mockCurrentAllocationsVList, language);

		// Validate the result
		assertNotNull(actualResults);
		assertEquals("1", actualResults.get(0).getMasterListId());
		assertEquals("Supplier 1", actualResults.get(0).getSupplier());
		assertEquals("Active", actualResults.get(0).getStatus());
		assertEquals("Model 1", actualResults.get(0).getProductDTO().getModelNumber());

		assertEquals("2", actualResults.get(1).getMasterListId());
		assertEquals("Supplier 2", actualResults.get(1).getSupplier());
		assertEquals("Inactive", actualResults.get(1).getStatus());
		assertEquals("Model 2", actualResults.get(1).getProductDTO().getModelNumber());

		// Verify the repository method was called once
		verify(iCvMasterListAttachmentsRepository, times(2)).findAllExceptFileByMasterListId(anyLong());
	}

	@Test
	void testConvertYesNoToBoolean() {

		// Call the service
		Boolean nullResult = CvCurrentAllocationsVService.convertYesNoToBoolean(null);
		Boolean trueResult = CvCurrentAllocationsVService.convertYesNoToBoolean("y");
		Boolean fasleResult = CvCurrentAllocationsVService.convertYesNoToBoolean("n");

		// Validate the result
		assertNull(nullResult);
		assertEquals(null, nullResult);

		assertNotNull(trueResult);
		assertEquals(true, trueResult);

		assertNotNull(fasleResult);
		assertEquals(false, fasleResult);
	}

	@Test
	void testCountAll() {

		// Set expected Result
		Long expectedResult = 2L;

		// Mock the repository call
		when(iCvCurrentAllocationsVRepository.count()).thenReturn(expectedResult);

		// Call the Service method
		Long actualResult = cvCurrentAllocationsVService.countAll();

		// Validate the result
		assertNotNull(actualResult);
		assertEquals(expectedResult, actualResult);

		// Verify the repository method was called
		verify(iCvCurrentAllocationsVRepository, times(1)).count();
	}

	@Test
	void testFindAllCurrentAllocationsByRequestorId() {

		// Create mock CvCurrentAllocationsV
		CvCurrentAllocationsV cvCurrentAllocationsV1 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV1.setId(1L);

		CvCurrentAllocationsV cvCurrentAllocationsV2 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV2.setId(2L);

		// Add them to an ArrayList
		ArrayList<CvCurrentAllocationsV> mockCurrentAllocationsVList = new ArrayList<>();
		mockCurrentAllocationsVList.add(cvCurrentAllocationsV1);
		mockCurrentAllocationsVList.add(cvCurrentAllocationsV2);

		// Mock the repository response
		when(iCvCurrentAllocationsVRepository.findAllCurrentAllocationsV()).thenReturn(mockCurrentAllocationsVList);

		// Call the service
		ArrayList<CvCurrentAllocationsV> actualResult = cvCurrentAllocationsVService
				.findAllCurrentAllocationsByRequestorId();

		// Validate the result
		assertNotNull(actualResult);
		assertEquals(2, actualResult.size());
		assertEquals(Long.valueOf(1L), actualResult.get(0).getId());
		assertEquals(Long.valueOf(2L), actualResult.get(1).getId());

		// Verify the repository was called only once
		verify(iCvCurrentAllocationsVRepository, times(1)).findAllCurrentAllocationsV();
	}

	@Test
	void testFindAllCurrentAllocationsByRequestorId2() {

		// Set mock variables
		int pageNo = 0;
		int pageSize = 5;
		Optional<String[]> sortBy = Optional.of(new String[]{"supplierEng", "supplierFrc"});
		Optional<String[]> sortByEmpty = Optional.empty();

		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("status", "Inactive");
		requestParams.put("model", "Model 2");
		requestParams.put("supplier", "Supplier 2");
		requestParams.put("searchBy", "supplier");
		requestParams.put("searchStringEng", "supplier");
		requestParams.put("searchStringFrc", "supplier");

		// Create mock CvCurrentAllocationsV
		CvCurrentAllocationsV cvCurrentAllocationsV1 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV1.setId(1L);
		cvCurrentAllocationsV1.setSupplierId(1L);
		cvCurrentAllocationsV1.setSupplierEng("HealthTech Supplies Inc.");
		cvCurrentAllocationsV1.setSupplierFrc("Fournitures SantéTech Inc.");
		cvCurrentAllocationsV1.setModelId(45L);
		cvCurrentAllocationsV1.setModel("Model 1");
		cvCurrentAllocationsV1.setStatusEng("Active");
		cvCurrentAllocationsV1.setStatusFrc("Actif");

		CvCurrentAllocationsV cvCurrentAllocationsV2 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV2.setId(2L);
		cvCurrentAllocationsV1.setSupplierId(2L);
		cvCurrentAllocationsV2.setSupplierEng("Supplier 2");
		cvCurrentAllocationsV2.setStatusEng("Inactive");
		cvCurrentAllocationsV2.setSupplierFrc("Supplier 2");
		cvCurrentAllocationsV2.setStatusFrc("Inactif");
		cvCurrentAllocationsV2.setModelId(5L);
		cvCurrentAllocationsV2.setModel("Model 2");

		// Set as List
		List<CvCurrentAllocationsV> mockAllocations = List.of(cvCurrentAllocationsV1, cvCurrentAllocationsV2);

		// Create mock Page
		Page<CvCurrentAllocationsV> mockPage = new PageImpl<>(mockAllocations);

		// Mock repository behavior (Warning due to Example type)
		when(iCvCurrentAllocationsVRepository.findAll(any(), any(Pageable.class))).thenReturn(mockPage);

		Page<CvCurrentAllocationsV> actualResultsFrc = cvCurrentAllocationsVService
				.findAllCurrentAllocationsByRequestorId(pageNo, pageSize, sortBy, requestParams,
						CommonConstants.FRENCH);
		// Call the service (ENG)
		Page<CvCurrentAllocationsV> actualResultsEng = cvCurrentAllocationsVService
				.findAllCurrentAllocationsByRequestorId(pageNo, pageSize, sortByEmpty, requestParams,
						CommonConstants.ENGLISH);

		// Validate the results (FRC and ENG)
		assertNotNull(actualResultsFrc);
		assertEquals(Long.valueOf(1L), actualResultsFrc.getContent().get(0).getId());
		assertEquals("Fournitures SantéTech Inc.", actualResultsFrc.getContent().get(0).getSupplierFrc());
		assertEquals("Actif", actualResultsFrc.getContent().get(0).getStatusFrc());
		assertEquals(Long.valueOf(2L), actualResultsFrc.getContent().get(1).getId());
		assertEquals("Supplier 2", actualResultsFrc.getContent().get(1).getSupplierFrc());
		assertEquals("Inactif", actualResultsFrc.getContent().get(1).getStatusFrc());

		assertNotNull(actualResultsEng);
		assertEquals(Long.valueOf(1L), actualResultsEng.getContent().get(0).getId());
		assertEquals("HealthTech Supplies Inc.", actualResultsEng.getContent().get(0).getSupplierEng());
		assertEquals("Active", actualResultsEng.getContent().get(0).getStatusEng());

		assertEquals(Long.valueOf(2L), actualResultsEng.getContent().get(1).getId());
		assertEquals("Supplier 2", actualResultsEng.getContent().get(1).getSupplierEng());
		assertEquals("Inactive", actualResultsEng.getContent().get(1).getStatusEng());

		// Verify the repository method was called
		verify(iCvCurrentAllocationsVRepository, times(2)).findAll(any(), any(Pageable.class));
	}

	@Test
	void testFindDistinctFields() {

		// Set Mock Params
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put("status", "Inactive");
		requestParams.put("model", "Model 2");
		requestParams.put("supplier", "Supplier 2");
		requestParams.put("category", "Category 1");
		requestParams.put("size", "Size 1");

		// Mock Service calls
		when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
		when(entityManager.createQuery(anyString())).thenReturn(typedQuery);

		when(criteriaBuilder.createQuery(String.class)).thenReturn(criteriaQuery);
		when(criteriaQuery.from(CvCurrentAllocationsV.class)).thenReturn(root);

		// Call the service
		CurrentAllocationsFieldsDTO actualResultEng = cvCurrentAllocationsVService.findDistinctFields(requestParams,
				CommonConstants.ENGLISH);
		CurrentAllocationsFieldsDTO actualResultFrc = cvCurrentAllocationsVService.findDistinctFields(requestParams,
				CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals(actualResultEng.models.get(0), "Model 2");
		assertEquals(actualResultEng.productCategories.get(0), "Category 1");
		assertEquals(actualResultEng.sizes.get(0), "Size 1");
		assertEquals(actualResultEng.statuses.get(0), "Inactive");
		assertEquals(actualResultEng.suppliers.get(0), "Supplier 2");

		assertNotNull(actualResultFrc);
		assertEquals(actualResultFrc.models.get(0), "Model 2");
		assertEquals(actualResultFrc.productCategories.get(0), "Category 1");
		assertEquals(actualResultFrc.sizes.get(0), "Size 1");
		assertEquals(actualResultFrc.statuses.get(0), "Inactive");
		assertEquals(actualResultFrc.suppliers.get(0), "Supplier 2");

	}

	@Test
	void testFindDistinctFieldsWithoutParams() {

		// Set Mock Params
		Map<String, String> requestParamsEmpty = new HashMap<>();

		// Mock Service calls
		when(root.get(anyString())).thenReturn(path);

		when(entityManager.getCriteriaBuilder()).thenReturn(criteriaBuilder);
		when(entityManager.createQuery(Mockito.<CriteriaQuery<String>>any())).thenReturn(typedQuery);

		when(criteriaBuilder.createQuery(String.class)).thenReturn(criteriaQuery);
		when(criteriaBuilder.asc(path)).thenReturn(order);

		when(criteriaQuery.from(CvCurrentAllocationsV.class)).thenReturn(root);
		when(criteriaQuery.select(any())).thenReturn(criteriaQuery);
		when(criteriaQuery.distinct(anyBoolean())).thenReturn(criteriaQuery);
		when(criteriaQuery.orderBy(any(Order.class))).thenReturn(criteriaQuery);

		when(typedQuery.setHint(anyString(), any())).thenReturn(typedQuery);
		when(typedQuery.getResultList()).thenReturn(Arrays.asList());

		// Call the service
		CurrentAllocationsFieldsDTO actualResultEng = cvCurrentAllocationsVService
				.findDistinctFields(requestParamsEmpty, CommonConstants.ENGLISH);
		CurrentAllocationsFieldsDTO actualResultFrc = cvCurrentAllocationsVService
				.findDistinctFields(requestParamsEmpty, CommonConstants.FRENCH);

		// Validate the results
		assertNotNull(actualResultEng);
		assertEquals(actualResultEng.models, List.of());
		assertEquals(actualResultEng.productCategories, List.of());
		assertEquals(actualResultEng.sizes, List.of());
		assertEquals(actualResultEng.statuses, List.of());
		assertEquals(actualResultEng.suppliers, List.of());

		// Validate the results
		assertNotNull(actualResultFrc);
		assertEquals(actualResultFrc.models, List.of());
		assertEquals(actualResultFrc.productCategories, List.of());
		assertEquals(actualResultFrc.sizes, List.of());
		assertEquals(actualResultFrc.statuses, List.of());
		assertEquals(actualResultFrc.suppliers, List.of());
	}

	@Test
	void testGetAttachment() {

		// Create mock CvMasterListAttachments
		CvMasterListAttachments cvMasterListAttachments = new CvMasterListAttachments();
		cvMasterListAttachments.setAttachmentId(1L);
		Optional<CvMasterListAttachments> cvMasterListAttachmentsOpt = Optional.of(cvMasterListAttachments);

		// Mock the repository call
		when(iCvMasterListAttachmentsRepository.findById(1L)).thenReturn(cvMasterListAttachmentsOpt);

		// Call the Service
		MasterListAttachmentsDTO actualResult = cvCurrentAllocationsVService.getAttachment(1L, CommonConstants.ENGLISH);

		// Validate the result
		assertNotNull(actualResult);

		System.out.println("actualResult : " + actualResult);
	}

	@Test
	void testGetCurrentAllocationsResponse() {

		// Create mock CvCurrentAllocationsV
		CvCurrentAllocationsV cvCurrentAllocationsV1 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV1.setId(1L);
		cvCurrentAllocationsV1.setMasterListId(1L);

		CvCurrentAllocationsV cvCurrentAllocationsV2 = new CvCurrentAllocationsV();
		cvCurrentAllocationsV2.setId(2L);
		cvCurrentAllocationsV2.setMasterListId(2L);

		// Add to ArrayList
		ArrayList<CvCurrentAllocationsV> cvCurrentAllocationsVList = new ArrayList<CvCurrentAllocationsV>();
		cvCurrentAllocationsVList.add(cvCurrentAllocationsV1);
		cvCurrentAllocationsVList.add(cvCurrentAllocationsV2);

		// Create mock CvMasterListAttachments
		CvMasterListAttachments cvMasterListAttachments = new CvMasterListAttachments();
		cvMasterListAttachments.setMasterListId(1L);

		List<CvMasterListAttachments> cvMasterListAttachmentsList = new ArrayList<>();
		cvMasterListAttachmentsList.add(cvMasterListAttachments);

		// Mock the repository call
		when(iCvMasterListAttachmentsRepository.findAllExceptFileByMasterListId(anyLong()))
				.thenReturn(new ArrayList<>());

		// Call the Service
		ResponseEntity<?> actualResult = cvCurrentAllocationsVService
				.getCurrentAllocationsResponse(cvCurrentAllocationsVList, CommonConstants.ENGLISH);

		// Validate the results
		assertNotNull(actualResult);
		assertNotNull(actualResult.getBody());
		assertEquals(actualResult.getStatusCode().value(), 200);

		// Verify the Repository was called twice
		verify(iCvMasterListAttachmentsRepository, times(2)).findAllExceptFileByMasterListId(anyLong());
	}
}
