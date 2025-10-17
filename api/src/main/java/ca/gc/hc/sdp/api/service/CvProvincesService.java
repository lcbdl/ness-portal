package ca.gc.hc.sdp.api.service;

import java.util.List;
import java.util.stream.Collectors;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvProvinces;
import ca.gc.hc.sdp.api.repository.ICvProvincesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;

@Service
public class CvProvincesService extends BaseService implements ICvProvincesService {

	@Autowired
	private ICvProvincesRepository cvProvincesRepository;

	@Override
	public List<CvProvinces> findAllProvinces() {
		List<CvProvinces> provinces = cvProvincesRepository.findAll();
		return provinces;
	}

	@Override
	public CodeDescriptionDTO convertToCodeDescriptionDTO(CvProvinces cvProvinces, String language) {
		CodeDescriptionDTO cvProvincesDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvProvincesDTO.setDescription(cvProvinces.getProvinceFrc());
		} else {
			cvProvincesDTO.setDescription(cvProvinces.getProvinceEng());
		}
		cvProvincesDTO.setCode(Long.toString(cvProvinces.getProvinceId()));
		return cvProvincesDTO;
	}

	@Override
	public List<CodeDescriptionDTO> convertToDTOList(List<CvProvinces> cvProvinces, String language) {
		return cvProvinces.stream().map(cvProvince -> convertToCodeDescriptionDTO(cvProvince, language))
				.collect(Collectors.toList());
	}

	@Override
	public String getProvinceName(CvProvinces cvProvinces, String language) {
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			return cvProvinces.getProvinceFrc();
		} else {
			return cvProvinces.getProvinceEng();
		}
	}
}
