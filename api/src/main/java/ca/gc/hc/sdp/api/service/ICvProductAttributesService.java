package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductAttributes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvProductAttributesService {

	Optional<CvProductAttributes> findById(Long id);

	List<Map<String, Object>> findProductAttributes(Map<String, String> requestParams, String language);
}
