package ca.gc.hc.sdp.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.function.Function;

import org.jetbrains.annotations.NotNull;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import ca.gc.hc.sdp.api.controller.ResponseHubController;
import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.api.service.ICvDocFolderService;
import ca.gc.hc.sdp.api.service.ICvResponseHubAttachmentsService;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;

@ExtendWith(MockitoExtension.class)
public class ResponseHubUnitTests {
	@InjectMocks
	ResponseHubController responseHubController;
	@Mock
	ICvResponseHubAttachmentsService cvResponseHubAttachmentsService;
	@Mock
	ICvDocFolderService cvDocFolderService;

	@Test
	public void testGetAttachments() {
		MockHttpServletRequest request = new MockHttpServletRequest();
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
		Integer pageNo = 0;
		Integer pageSize = 10;
		Optional<String[]> sortBy = Optional.empty();
		Map<String, String> requestParams = new HashMap<>();
		String language = "en";
		Page<CvResponseHubAttachments> pageData = new Page<CvResponseHubAttachments>() {
			@Override
			public int getTotalPages() {
				return 0;
			}

			@Override
			public long getTotalElements() {
				return 0;
			}

			@Override
			public <U> Page<U> map(Function<? super CvResponseHubAttachments, ? extends U> converter) {
				return null;
			}

			@Override
			public int getNumber() {
				return 0;
			}

			@Override
			public int getSize() {
				return 0;
			}

			@Override
			public int getNumberOfElements() {
				return 0;
			}

			@Override
			public List<CvResponseHubAttachments> getContent() {
				return List.of();
			}

			@Override
			public boolean hasContent() {
				return false;
			}

			@Override
			public Sort getSort() {
				return null;
			}

			@Override
			public boolean isFirst() {
				return false;
			}

			@Override
			public boolean isLast() {
				return false;
			}

			@Override
			public boolean hasNext() {
				return false;
			}

			@Override
			public boolean hasPrevious() {
				return false;
			}

			@Override
			public Pageable nextPageable() {
				return null;
			}

			@Override
			public Pageable previousPageable() {
				return null;
			}

			@NotNull
			@Override
			public Iterator<CvResponseHubAttachments> iterator() {
				return null;
			}
		};
		when(cvResponseHubAttachmentsService.findAllAttachmentsByFolderId(pageNo, pageSize, sortBy, requestParams,
				language)).thenReturn(pageData);

		ResponseEntity<?> result = responseHubController.getResponseHubAttachments(Optional.of(pageNo.toString()),
				Optional.of(pageSize.toString()), sortBy, requestParams, language);
		assertThat(result.getStatusCode().value()).isEqualTo(200);
	}

	@Test
	public void testGetEventFolder() {

		MockHttpServletRequest request = new MockHttpServletRequest();
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
		Long folderId = 1L;
		List<DocMgrFilesDTO> list = new ArrayList<>();
		when(cvResponseHubAttachmentsService.getEventFolderById(folderId)).thenReturn(list);
		ResponseEntity<?> result = responseHubController.getEventFolder(folderId.toString());
		assertThat(result.getStatusCode().value()).isEqualTo(200);
	}

	@Test
	public void testDeleteEventFolder() {
		MockHttpServletRequest request = new MockHttpServletRequest();
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
		Long folderId = 1L;
		cvDocFolderService.delete(folderId);
		ResponseEntity<?> result = responseHubController.deleteEventFolder(folderId.toString());
		assertThat(result.getStatusCode().value()).isEqualTo(200);
	}
}
