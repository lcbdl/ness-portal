package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvAssetTypesService {

	Optional<CvAssetTypes> findById(Long id);

	List<Map<String, Object>> findProductTypes(Map<String, String> requestParams, String language);
}
