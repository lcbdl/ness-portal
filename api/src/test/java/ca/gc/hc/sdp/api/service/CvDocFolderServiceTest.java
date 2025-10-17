package ca.gc.hc.sdp.api.service;

import static org.junit.Assert.assertEquals;
import static org.junit.jupiter.api.Assertions.assertNotNull;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.ArgumentMatchers.anyIterable;
import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.times;
import static org.mockito.Mockito.verify;
import static org.mockito.Mockito.when;

import java.text.ParseException;
import java.util.List;
import java.util.Optional;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.MockitoAnnotations;

import ca.gc.hc.sdp.api.entity.CvDocFolders;
import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvDocFoldersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorProfilesRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.dtos.DocMgrFoldersDTO;

public class CvDocFolderServiceTest {

	@Mock
	private ICvDocFoldersRepository iCvDocFoldersRepository;
	@Mock
	private ICvRequestorsRepository iCvRequestorsRepository;
	@Mock
	private ICvRequestorProfilesRepository iCvRequestorProfilesRepository;

	@InjectMocks
	private CvDocFolderService cvDocFolderService;

	@BeforeEach
	void setUp() {
		MockitoAnnotations.openMocks(this);
	}

	@Test
	void testDelete() {

		// Create mock DocMgrFoldersDTO
		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderId(1L);

		// Call the Service
		cvDocFolderService.delete(docMgrFoldersDTO.getFolderId());

		// Verify the repository method was called
		verify(iCvDocFoldersRepository, times(1)).deleteById(anyLong());
	}

	@Test
	void testGetAllByStatus() {

		// Create variables
		int[] ints = {1, 2};

		// Mock cvDocFolder
		CvDocFolders cvDocFolder1 = new CvDocFolders();
		cvDocFolder1.setDocmgrFolderId(1L);
		CvDocFolders cvDocFolder2 = new CvDocFolders();
		cvDocFolder2.setDocmgrFolderId(2L);

		List<CvDocFolders> CvDocFolderList = List.of(cvDocFolder1, cvDocFolder2);

		// Mock the repository call
		when(iCvDocFoldersRepository.findAllByStatus(any())).thenReturn(CvDocFolderList);

		// Call the Service
		List<DocMgrFoldersDTO> actualResult = cvDocFolderService.getAllByStatus(ints);

		// Validate the results
		assertNotNull(actualResult);
		assertEquals(Long.valueOf(1), actualResult.get(0).getFolderId());
		assertEquals(Long.valueOf(2), actualResult.get(1).getFolderId());

		// Verify the repository method was called once
		verify(iCvDocFoldersRepository, times(1)).findAllByStatus(any());
	}

	@Test
	void testSave() throws ParseException {

		// Create mock DocMgrFoldersDTO & CvRequestors
		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderId(12L);
		docMgrFoldersDTO.setFolderNameEng("Folder1");

		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(1L);
		cvRequestors.setRequestorNameEng("CDCP");

		// Mock the repository calls
		when(iCvRequestorsRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestors));
		when(iCvDocFoldersRepository.save(any(CvDocFolders.class))).thenAnswer(invocation -> invocation.getArgument(0));

		// Call the Service
		CvDocFolders actualResults = cvDocFolderService.save(cvRequestors.getRequestorId(), docMgrFoldersDTO);

		// Validate the results
		assertNotNull(actualResults);
		assertEquals("Folder1", actualResults.getDocmgrFolderNameEng());
		assertEquals(Long.valueOf(1L), actualResults.getCvRequestors().getRequestorId());
		assertEquals("CDCP", actualResults.getCvRequestors().getRequestorNameEng());

		// Verify the Repository was called once
		verify(iCvRequestorsRepository, times(1)).findById(anyLong());
		verify(iCvDocFoldersRepository, times(1)).save(any(CvDocFolders.class));
	}

	@Test
	void testSave2() throws ParseException {
		// Create a initialized DTO
		DocMgrFoldersDTO docMgrFoldersDTO = new DocMgrFoldersDTO();
		docMgrFoldersDTO.setFolderId(12L);
		docMgrFoldersDTO.setFolderNameEng("Folder1");
		docMgrFoldersDTO.setFolderNameFrc("Dossier1");
		docMgrFoldersDTO.setStatus(1);
		docMgrFoldersDTO.setEventType(99L);
		docMgrFoldersDTO.setParentFolderId(0L);

		// Create profile
		CvRequestorProfiles cvRequestorProfiles = new CvRequestorProfiles();
		cvRequestorProfiles.setRequestorProfileId(1L);

		// Mock repo behavior
		when(iCvRequestorProfilesRepository.findById(anyLong())).thenReturn(Optional.of(cvRequestorProfiles));
		when(iCvDocFoldersRepository.save(any(CvDocFolders.class))).thenAnswer(invocation -> invocation.getArgument(0));

		// Call service
		CvDocFolders actualResults = cvDocFolderService.save(12L, cvRequestorProfiles.getRequestorProfileId(),
				docMgrFoldersDTO);

		// Validate result
		assertNotNull(actualResults);
		assertEquals("Folder1", actualResults.getDocmgrFolderNameEng());
		assertEquals(Long.valueOf(12L), actualResults.getCvRequestors().getRequestorId());
		assertEquals(1L, actualResults.getCvRequestorProfiles().getRequestorProfileId());

		// Verify calls
		verify(iCvRequestorProfilesRepository, times(1)).findById(anyLong());
		verify(iCvDocFoldersRepository, times(1)).save(any(CvDocFolders.class));
	}

	@Test
	void testUpdateStatusByIds() {

		// Create mock CvDocFolder and docFolderIds
		List<Long> docFolderIds = List.of(1L, 2L);

		CvDocFolders cvDocFolder1 = new CvDocFolders();
		cvDocFolder1.setDocmgrFolderId(docFolderIds.get(0));

		CvDocFolders cvDocFolder2 = new CvDocFolders();
		cvDocFolder2.setDocmgrFolderId(docFolderIds.get(1));

		// Set them to list
		List<CvDocFolders> cvDocFolderList = List.of(cvDocFolder1, cvDocFolder2);

		// Mock the repository call
		when(iCvDocFoldersRepository.findAllById(anyIterable())).thenReturn(cvDocFolderList);

		// Call the Service
		int actualResult = cvDocFolderService.updateStatusByIds(1, docFolderIds);

		// Validate the result
		assertNotNull(actualResult);
		assertEquals(2, actualResult);

		// Verify the Repository was called once
		verify(iCvDocFoldersRepository, times(1)).findAllById(anyIterable());

	}
}
