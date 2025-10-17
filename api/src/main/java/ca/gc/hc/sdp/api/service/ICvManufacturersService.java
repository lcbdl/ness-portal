package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvManufacturers;

import java.util.List;
import java.util.Map;
import java.util.Optional;

public interface ICvManufacturersService {

	Optional<CvManufacturers> findById(Long id);

	List<Map<String, Object>> findManufacturers(Map<String, String> requestParams, String language);
}
