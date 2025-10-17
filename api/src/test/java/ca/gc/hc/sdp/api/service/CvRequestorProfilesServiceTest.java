package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;

import javax.persistence.EntityManager;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvPortalRoles;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.common.dtos.RequestorProfilesDTO;

public class CvRequestorProfilesServiceTest {

	@Mock
	private ICvRequestorProfilesRepository iCvRequestorProfilesRepository;
	@Mock
	private EntityManager entityManager;

	@InjectMocks
	private CvRequestorProfilesService cvRequestorProfilesService;

	private CvRequestorProfiles cvRequestorProfiles;
	private CvRequestors cvRequestors;

	@BeforeEach
	void setUp() {
		// Create mock CvRequestors and CvRequestorProfiles
		cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(321L);

		cvRequestorProfiles = new CvRequestorProfiles();
		cvRequestorProfiles.setRequestorProfileId(123L);
		cvRequestorProfiles.setCvRequestors(cvRequestors);

		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testFindById() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestorProfiles));

		// Call the service
		Optional<CvRequestorProfiles> actualResults = cvRequestorProfilesService.findById(123L);

		// Validate the resutls
		assertNotNull(actualResults);
		assertEquals(123L, actualResults.get().getRequestorProfileId());
	}

	@Test
	void testFindCvRequestorProfilesByUserId() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.findRequestorByUserId(anyString())).thenReturn(cvRequestorProfiles);

		// Call the service
		CvRequestorProfiles actualResults = cvRequestorProfilesService.findCvRequestorProfilesByUserId("345");

		// Validate the resutls
		assertNotNull(actualResults);
		assertEquals(123L, actualResults.getRequestorProfileId());
	}

	@Test
	void testFindRequestorProfiles() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsHaveAccountToDisplay())
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		List<RequestorProfilesDTO> actualResultsEng = cvRequestorProfilesService.findRequestorProfiles("en");
		List<RequestorProfilesDTO> actualResultsFrc = cvRequestorProfilesService.findRequestorProfiles("fr");

		// Validate the results
		assertNotNull(actualResultsEng);
		assertNotNull(actualResultsFrc);
	}

	@Test
	void testGetAllRequestors() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.findAll()).thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService.getAllRequestors();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testGetRequestorBySearchString() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsBySearchString(anyString()))
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService
				.getRequestorBySearchString("AnyString");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());

	}

	@Test
	void testGetRequestorsBySearchStringAndHaveAccount() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsBySearchStringAndHaveAccount(anyString()))
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService
				.getRequestorsBySearchStringAndHaveAccount("anyString");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testGetRequestorsBySearchStringAndHaveNoAccount() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsBySearchStringAndHaveNoAccount(anyString()))
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService
				.getRequestorsBySearchStringAndHaveNoAccount("anyString");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());

	}

	@Test
	void testGetRequestorsHaveAccount() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsHaveAccount())
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService.getRequestorsHaveAccount();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testGetRequestorsHaveNoAccount() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.getRequestorsHaveNoAccount())
				.thenReturn(new ArrayList<>(Arrays.asList(cvRequestorProfiles)));

		// Call the service
		ArrayList<CvRequestorProfiles> actualResults = cvRequestorProfilesService.getRequestorsHaveNoAccount();

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
	}

	@Test
	void testGetRoleList() {

		// Create mock CvPortalRoles
		CvPortalRoles cvPortalRoles = new CvPortalRoles();
		cvPortalRoles.setRoleName("Role 21");

		// Call the service method
		List<String> actualResults = cvRequestorProfilesService.getRoleList(Set.of(cvPortalRoles));

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(1, actualResults.size());
		assertEquals("Role 21", actualResults.get(0));
	}

	@Test
	void testSaveUserId() {

		// Mock the repository
		when(iCvRequestorProfilesRepository.save(any(CvRequestorProfiles.class))).thenReturn(cvRequestorProfiles);

		// Call the service method
		CvRequestorProfiles actualResults = cvRequestorProfilesService.saveUserId(cvRequestorProfiles, "UID");

		// Validate the results
		assertNotNull(actualResults);
		assertEquals(123L, actualResults.getRequestorProfileId());
	}
}
