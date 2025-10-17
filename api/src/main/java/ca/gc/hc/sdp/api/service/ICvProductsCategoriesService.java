package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductsCategories;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvProductsCategoriesService {

	Optional<CvProductsCategories> findById(Long id);

	List<Map<String, Object>> findProductCategories(Map<String, String> requestParams, String language);
}
