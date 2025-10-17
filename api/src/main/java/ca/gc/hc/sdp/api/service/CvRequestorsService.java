package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.RequestorsDTO;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvRequestorsService extends BaseService implements ICvRequestorsService {

	@Autowired
	private ICvRequestorsRepository iCvRequestorsRepository;

	@Override
	public CodeDescriptionDTO convertToCodeDescriptionDTO(final CvRequestors cvRequestors, final String language) {
		final CodeDescriptionDTO cvRequestorsDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvRequestorsDTO.setDescription(cvRequestors.getRequestorNameFrc());
		} else {
			cvRequestorsDTO.setDescription(cvRequestors.getRequestorNameEng());
		}
		cvRequestorsDTO.setCode(Long.toString(cvRequestors.getRequestorId()));
		return cvRequestorsDTO;
	}

	@Override
	public Optional<CvRequestors> findById(final Long id) {
		return this.iCvRequestorsRepository.findById(id);
	}

	@Override
	public List<RequestorsDTO> findAll(String language) {
		List<RequestorsDTO> requestorsDTOList = new ArrayList<>();
		List<CvRequestors> cvRequestorsList = null;
		if (CommonConstants.FRENCH.equals(language)) {
			cvRequestorsList = iCvRequestorsRepository.findAllVisibleByOrderByRequestorNameFrcAsc();
		} else {
			cvRequestorsList = iCvRequestorsRepository.findAllVisibleByOrderByRequestorNameEngAsc();
		}
		if (cvRequestorsList != null) {
			cvRequestorsList.forEach(CvRequestors -> {
				RequestorsDTO requestorsDTO = new RequestorsDTO();
				requestorsDTO.setRequestorId(Long.toString(CvRequestors.getRequestorId()));
				if (CommonConstants.FRENCH.equals(language)) {
					requestorsDTO.setRequestorName(CvRequestors.getRequestorNameFrc());
					requestorsDTO.setShortName(CvRequestors.getShortNameFrc());

				} else {
					requestorsDTO.setRequestorName(CvRequestors.getRequestorNameEng());
					requestorsDTO.setShortName(CvRequestors.getShortNameEng());
				}
				requestorsDTOList.add(requestorsDTO);
			});
		}
		return requestorsDTOList;

	}

}
