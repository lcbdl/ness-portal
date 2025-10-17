package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvMasterListV;
import ca.gc.hc.sdp.common.dtos.ProductGroupDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

public interface ICvMasterListVService {

	ArrayList<CvMasterListV> findAllPPEProducts(final String language);

	ArrayList<ProductGroupDTO> convertToProductGroupDTOList(final ArrayList<CvMasterListV> products,
			final String language);

	List<?> findMasterLists(Map<String, String> requestParams, String language);

}
