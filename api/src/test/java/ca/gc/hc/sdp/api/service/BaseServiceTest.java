package ca.gc.hc.sdp.api.service;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.eq;
import static org.mockito.Mockito.*;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.RequestorProfiles;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.SgBmaDTO;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;
import org.springframework.context.MessageSource;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.Sort;

import java.text.SimpleDateFormat;
import java.util.*;

public class BaseServiceTest {

	@InjectMocks
	private BaseService baseService;

	@Mock
	private MessageSource messageSource;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testConvertToDTO() {
		// Create mock RequestorProfiles
		RequestorProfiles requestorProfiles = new CvRequestorProfiles();
		requestorProfiles.setUserId("123");
		requestorProfiles.setFirstName("John");
		requestorProfiles.setLastName("Doe");
		requestorProfiles.setContactEmail("john.doe@example.com");
		requestorProfiles.setContactPhoneNumber("5551234");
		requestorProfiles.setPreferredLanguage("ENGLISH");
		requestorProfiles.setMethodCode("EMAIL");
		requestorProfiles.setExpiryDate(new Date());

		// Call the service
		SgBmaDTO actualResults = BaseService.convertToDTO(requestorProfiles);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("123", actualResults.getSgAccountId());
		assertEquals("John", actualResults.getFirstName());
	}

	@Test
	void testConvertToDTOList() {
		// Create mock RequestorProfiles
		List<RequestorProfiles> requestorProfiles = new ArrayList<>();
		requestorProfiles.add(new CvRequestorProfiles());
		requestorProfiles.add(new CvRequestorProfiles());

		// Call the service
		List<SgBmaDTO> actualResults = BaseService.convertToDTOList(requestorProfiles);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(2, actualResults.size());
	}

	@Test
	void testFormatNumber() {
		// Call the service
		String actualResults = BaseService.formatNumber(Locale.US, 1000L);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("1,000", actualResults);
	}

	@Test
	void testGetCodeDescriptionDTOListResponse() {
		// Create mock CodeDescriptionDTO list
		ArrayList<CodeDescriptionDTO> codeDescriptionDTO = new ArrayList<>();

		// Call the service
		ResponseEntity<?> actualResults = BaseService.getCodeDescriptionDTOListResponse(codeDescriptionDTO);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
	}

	@Test
	void testGetDTOListResponse() {
		// Create mock CodeDescriptionDTO list
		ArrayList<SgBmaDTO> sgBmaDTOs = new ArrayList<>();

		// Call the service
		ResponseEntity<?> actualResults = BaseService.getDTOListResponse(sgBmaDTOs);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(200, actualResults.getStatusCodeValue());
	}

	@Test
	void testGetLanguage() {
		// Call the service and validate the results
		assertEquals("en", baseService.getLanguage());
	}

	@Test
	void testGetResourceMessage() {
		// Mock the service entity
		when(messageSource.getMessage(eq("test.code"), any(), any())).thenReturn("Test Message");

		// Call the service and validate the results
		assertEquals("Test Message", baseService.getResourceMessage("test.code"));
	}

	@Test
	void testGetResourceMessage2() {
		// Mock the service entity
		when(messageSource.getMessage(eq("test.code"), any(), any())).thenReturn("Test Message");
		// Call the service and validate the results
		assertEquals("Test Message", baseService.getResourceMessage("test.code", new Object[]{}));
	}

	@Test
	void testGetSortDirection() {
		// Call the service and validate the results
		assertEquals(Sort.Direction.ASC, BaseService.getSortDirection("asc"));
		assertEquals(Sort.Direction.DESC, BaseService.getSortDirection("desc"));
	}

	@Test
	void testIsValidDate() {
		// Create date variables
		String invalidDate = "2025-13-01";
		String validDate = "2025-04-01";

		// Call the service and validate the results
		assertTrue(baseService.isValidDate(validDate));
		assertFalse(baseService.isValidDate(invalidDate));
	}

	@Test
	void testRemoveNullValues() {
		// Set list variable
		List<String> list = Arrays.asList("a", null, "b", null, "c");

		// Call the service
		List<String> actualResults = baseService.removeNullValues(list);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(3, actualResults.size());
	}

	@Test
	void testResetLanguage() {
		// Change current language to fr
		baseService.setLanguage("fr");

		// Call the service method
		baseService.resetLanguage();

		// Validate the results
		assertEquals("en", baseService.getLanguage());
	}

	@Test
	void testSetLanguage() {
		// Call the service method
		baseService.setLanguage("fr");

		// Validate the results
		assertEquals("fr", baseService.getLanguage());
	}

	@Test
	void testTrimDate() {
		// Set date variables
		String dateStr = new SimpleDateFormat("yyyy-MM-dd").format(new Date());
		String expectedTrimmedDate = new SimpleDateFormat(CommonConstants.TRIM_DATE_FORMAT).format(new Date());

		// Call the service and validate the results
		assertNotNull(baseService.trimDate(dateStr));
		assertEquals(expectedTrimmedDate, baseService.trimDate(dateStr));

	}
}