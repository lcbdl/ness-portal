package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProvinces;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;

import java.util.List;

public interface ICvProvincesService {
	List<CvProvinces> findAllProvinces();

	CodeDescriptionDTO convertToCodeDescriptionDTO(CvProvinces cvProvinces, String language);

	List<CodeDescriptionDTO> convertToDTOList(List<CvProvinces> cvProvinces, String language);

	String getProvinceName(CvProvinces cvProvinces, String language);
}
