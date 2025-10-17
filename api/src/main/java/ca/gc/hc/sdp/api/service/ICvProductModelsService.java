package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductModels;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvProductModelsService {

	Optional<CvProductModels> findById(Long id);

	List<Map<String, Object>> findProductModels(Map<String, String> requestParams, String language);
}
