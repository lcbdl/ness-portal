package ca.gc.hc.sdp.api;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.Mockito.when;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.http.ResponseEntity;
import org.springframework.mock.web.MockHttpServletRequest;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import ca.gc.hc.sdp.api.controller.ProductShippedController;
import ca.gc.hc.sdp.api.service.CvCurrentAllocationsVService;
import ca.gc.hc.sdp.api.service.CvDashboardKpisVService;
import ca.gc.hc.sdp.api.service.CvFutureShipmentsVService;
import ca.gc.hc.sdp.api.service.CvPortalActivitiesService;
import ca.gc.hc.sdp.api.service.CvProductShipmentsVService;
import ca.gc.hc.sdp.api.service.CvRequestAttachmentsService;
import ca.gc.hc.sdp.api.service.CvRequestHeaderAttachmentsService;
import ca.gc.hc.sdp.api.service.CvRequestorsService;
import ca.gc.hc.sdp.api.service.CvStopshipRequestsVService;
import ca.gc.hc.sdp.api.service.CvTotalShippedVService;
import ca.gc.hc.sdp.common.dtos.ProductShipmentFieldsDTO;

@ExtendWith(MockitoExtension.class)
public class PPEDashboardControllerUnitTests {
	@InjectMocks
	ProductShippedController productShippedController;
	@Mock
	CvProductShipmentsVService cvProductShipmentsVService;

	@Mock
	CvTotalShippedVService cvTotalShippedVService;

	@Mock
	CvCurrentAllocationsVService cvCurrentAllocationsVService;

	@Mock
	CvStopshipRequestsVService cvStopshipRequestsVService;

	@Mock
	CvFutureShipmentsVService cvFutureShipmentsVService;

	@Mock
	CvDashboardKpisVService cvDashboardKpisVService;

	@Mock
	CvRequestorsService cvRequestorsService;

	@Mock
	CvRequestAttachmentsService cvRequestAttachmentsService;

	@Mock
	CvRequestHeaderAttachmentsService cvRequestHeaderAttachmentsService;

	@Mock
	CvPortalActivitiesService cvPortalActivitiesService;

	@Test
	public void testProductsShippedDistinctFields() {

		MockHttpServletRequest request = new MockHttpServletRequest();
		RequestContextHolder.setRequestAttributes(new ServletRequestAttributes(request));
		List<String> productTypes = new ArrayList<>();
		List<String> productCategories = new ArrayList<>();
		List<String> suppliers = new ArrayList<>();
		List<String> sizes = new ArrayList<>();
		List<String> qualities = new ArrayList<>();
		ProductShipmentFieldsDTO productShipmentFieldsDTO = new ProductShipmentFieldsDTO(productTypes,
				productCategories, suppliers, sizes, qualities);
		Long requestorId = 4L;
		Map<String, String> requestParams = new HashMap<>();
		String language = "en";
		when(cvProductShipmentsVService.findDistinctFieldsByRequestorId(requestorId, requestParams, language))
				.thenReturn(productShipmentFieldsDTO);
		ResponseEntity<?> result = productShippedController
				.getDistinctProductFieldsForProductsShipped(requestorId.toString(), requestParams, language);
		assertThat(result.getStatusCode().value()).isEqualTo(200);
	}

}
