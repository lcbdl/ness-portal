package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import java.util.List;
import java.util.Optional;

public interface ICvRequestorsService {

	CodeDescriptionDTO convertToCodeDescriptionDTO(CvRequestors cvRequestors, String language);

	Optional<CvRequestors> findById(Long id);

	List<RequestorsDTO> findAll(String language);
}
