package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductSizes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvProductSizesService {

	Optional<CvProductSizes> findById(Long id);

	List<Map<String, Object>> findProductSizes(Map<String, String> requestParams, String language);

}
