package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductQualtities;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvProductQualtitiesService {

	Optional<CvProductQualtities> findById(Long id);

	List<Map<String, Object>> findProductQualities(Map<String, String> requestParams, String language);
}
