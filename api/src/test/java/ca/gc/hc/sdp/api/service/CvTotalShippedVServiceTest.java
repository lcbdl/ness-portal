package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import java.util.*;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageImpl;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;

import ca.gc.hc.sdp.api.entity.CvTotalShippedV;
import ca.gc.hc.sdp.api.repository.ICvTotalShippedVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.TotalShippedDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedFieldsDTO;
import ca.gc.hc.sdp.common.dtos.TotalShippedTableDTO;

public class CvTotalShippedVServiceTest {

	@Mock
	private ICvTotalShippedVRepository iCvTotalShippedVRepository;

	@InjectMocks
	private CvTotalShippedVService cvTotalShippedVService;

	private CvTotalShippedV cvTotalShippedV;
	private ArrayList<CvTotalShippedV> expectedList;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);

		// Create mock CvTotalShippedV
		cvTotalShippedV = new CvTotalShippedV();
		cvTotalShippedV.setRequestorId(1L);
		expectedList = new ArrayList<>(List.of(cvTotalShippedV));
	}

	@Test
	void testConvertEntityToTotalShippedDTO() {

		// Call the service
		TotalShippedDTO actualResults = cvTotalShippedVService.convertEntityToTotalShippedDTO(expectedList,
				"Description", "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("Description", actualResults.getFtpDescription());
	}

	@Test
	void testConvertEntityToTotalShippedTableDTOs() {

		// Call the service
		ArrayList<TotalShippedTableDTO> actualResults = cvTotalShippedVService
				.convertEntityToTotalShippedTableDTOs(expectedList, "en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testFindAllTotalShippedByRequestorId() {

		// Mock the repository method
		when(iCvTotalShippedVRepository.findTotalShippedByRequestorId(anyLong())).thenReturn(expectedList);

		// Call the service
		ArrayList<CvTotalShippedV> actualResults = cvTotalShippedVService.findAllTotalShippedByRequestorId(1L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(expectedList, actualResults);
		verify(iCvTotalShippedVRepository, times(1)).findTotalShippedByRequestorId(anyLong());
	}

	@Test
	void testFindAllTotalShippedByRequestorId2() {

		// Create Mock Pageable and Page
		Pageable pageable = PageRequest.of(0, 10, Sort.by(Sort.Direction.DESC, CommonConstants.FIELD_BP));
		Page<CvTotalShippedV> expectedPage = new PageImpl<>(Collections.singletonList(cvTotalShippedV));

		// Mock the repository method
		when(iCvTotalShippedVRepository.findAll(any(), eq(pageable))).thenReturn(expectedPage);

		// Set requestParams
		Map<String, String> requestParams = new HashMap<>();
		requestParams.put(CommonConstants.FIELD_PRODUCT_TYPE, "Product A");

		// Call the service method
		Page<CvTotalShippedV> actualResultsEng = cvTotalShippedVService.findAllTotalShippedByRequestorId(1L, 0, 10,
				Optional.empty(), requestParams, "en");
		Page<CvTotalShippedV> actualResultsFrc = cvTotalShippedVService.findAllTotalShippedByRequestorId(1L, 0, 10,
				Optional.empty(), requestParams, "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals(1, actualResultsEng.getTotalElements());
		assertEquals(cvTotalShippedV, actualResultsEng.getContent().get(0));

		assertNotNull(actualResultsFrc);
		assertEquals(1, actualResultsFrc.getTotalElements());
		assertEquals(cvTotalShippedV, actualResultsFrc.getContent().get(0));

		verify(iCvTotalShippedVRepository, times(2)).findAll(any(), eq(pageable));
	}

	@Test
	void testFindDistinctProductTypeByRequestorId() {

		List<String> productTypes = Arrays.asList("Product A", "Product B");

		// Mock the repository methods
		when(iCvTotalShippedVRepository.findDistinctProductTypeEngByRequestorId(anyLong())).thenReturn(productTypes);
		when(iCvTotalShippedVRepository.findDistinctProductTypeFrcByRequestorId(anyLong())).thenReturn(productTypes);

		// Call the service
		TotalShippedFieldsDTO actualResultsEng = cvTotalShippedVService.findDistinctProductTypeByRequestorId(1L, "en");
		TotalShippedFieldsDTO actualResultsFrc = cvTotalShippedVService.findDistinctProductTypeByRequestorId(1L, "fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertEquals(productTypes, actualResultsEng.getProductTypes());
		verify(iCvTotalShippedVRepository, times(1)).findDistinctProductTypeEngByRequestorId(anyLong());

		assertNotNull(actualResultsFrc);
		assertEquals(productTypes, actualResultsFrc.getProductTypes());
		verify(iCvTotalShippedVRepository, times(1)).findDistinctProductTypeFrcByRequestorId(anyLong());
	}

	@Test
	void testGetTotalShippedResponse() {

		// Call the service
		ResponseEntity<?> actualResults = cvTotalShippedVService.getTotalShippedResponse(expectedList, "Description",
				"en");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());

	}
}
