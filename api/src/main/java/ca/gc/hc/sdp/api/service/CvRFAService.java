package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvMasterListV;
import ca.gc.hc.sdp.api.entity.CvRequestHeaders;
import ca.gc.hc.sdp.api.entity.CvRequestors;
import ca.gc.hc.sdp.api.entity.CvRequests;
import ca.gc.hc.sdp.api.repository.ICvRequestHeadersRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestorsRepository;
import ca.gc.hc.sdp.api.repository.ICvRequestsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.RFAAssetDTO;
import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.text.ParseException;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;

@Service
public class CvRFAService extends BaseService implements ICvRFAService {

	@Autowired
	ICvRequestHeadersRepository iCvRequestHeadersRepository;

	@Autowired
	ICvRequestsRepository iCvRequestsRepository;

	@Autowired
	ICvRequestorsRepository iCvRequestorsRepository;

	@Override
	@Transactional
	public RFAResponseDTO save(RFASubmissionDTO rFASubmissionDTO) throws ParseException {
		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		cvRequestHeaders.setContactName(rFASubmissionDTO.getContactName());
		cvRequestHeaders.setContactEmail(rFASubmissionDTO.getContactEmail());
		cvRequestHeaders.setContactPhoneNumber(rFASubmissionDTO.getContactPhoneNumber());
		cvRequestHeaders.setContactAuthority(rFASubmissionDTO.getRequestoriProvinceAuthority());
		cvRequestHeaders.setReceiverName(rFASubmissionDTO.getReceiverName());
		cvRequestHeaders.setReceiverPhoneNumber(rFASubmissionDTO.getReceiverPhoneNumber());
		cvRequestHeaders.setStreetNumber(rFASubmissionDTO.getStreetNumber());
		cvRequestHeaders.setStreetName(rFASubmissionDTO.getStreetName());
		cvRequestHeaders.setCity(rFASubmissionDTO.getCity());
		cvRequestHeaders.setProvinceId(rFASubmissionDTO.getProvinceId());
		cvRequestHeaders.setPostalCode(rFASubmissionDTO.getPostalCode());
		cvRequestHeaders.setNeedDate(CommonConstants.dateFormatter.parse(rFASubmissionDTO.getNeedDate()));

		cvRequestHeaders.setContactPhoneNumber(rFASubmissionDTO.getContactPhoneNumber());
		CvRequestors cvRequestors = new CvRequestors();
		cvRequestors.setRequestorId(Long.parseLong(rFASubmissionDTO.getRequestorId()));
		cvRequestHeaders.setCvRequestors(cvRequestors);
		iCvRequestHeadersRepository.save(cvRequestHeaders);
		List<RFAAssetDTO> assetDTOs = rFASubmissionDTO.getAssetDTOs();

		RFAResponseDTO rfaResponseDTO = new RFAResponseDTO();
		rfaResponseDTO.setRequestHeaderId(cvRequestHeaders.getRequestHeaderId());
		rfaResponseDTO.setRequestIds(new ArrayList<>());
		if (assetDTOs != null && assetDTOs.size() > 0) {
			// Set<CvRequests> cvRequestsSet= new HashSet<>();
			for (RFAAssetDTO rFAAssetDTO : assetDTOs) {
				CvRequests cvRequests = new CvRequests();
				CvMasterListV cvMasterListV = new CvMasterListV();
				cvMasterListV.setMasterListId(rFAAssetDTO.getMasterListId());
				cvRequests.setCvMasterListV(cvMasterListV);
				cvRequests.setCvRequestHeaders(cvRequestHeaders);
				iCvRequestsRepository.save(cvRequests);
				rfaResponseDTO.getRequestIds().add(cvRequests.getRequestId());
			}
		}
		return rfaResponseDTO;
	}

	@Override
	@Transactional
	public RFAResponseDTO save(Long requestorId, RFASubmissionDTO rFASubmissionDTO) throws ParseException {
		CvRequests cvRequests = new CvRequests();
		CvRequestHeaders cvRequestHeaders = new CvRequestHeaders();
		cvRequestHeaders.setContactName(rFASubmissionDTO.getContactName());
		cvRequestHeaders.setContactEmail(rFASubmissionDTO.getContactEmail());
		cvRequestHeaders.setContactPhoneNumber(rFASubmissionDTO.getContactPhoneNumber());
		cvRequestHeaders.setReceiverName(rFASubmissionDTO.getReceiverName());
		cvRequestHeaders.setReceiverPhoneNumber(rFASubmissionDTO.getReceiverPhoneNumber());
		cvRequestHeaders.setContactAuthority(rFASubmissionDTO.getRequestoriProvinceAuthority());
		cvRequestHeaders.setStreetNumber(rFASubmissionDTO.getStreetNumber());
		cvRequestHeaders.setStreetName(rFASubmissionDTO.getStreetName());
		cvRequestHeaders.setCity(rFASubmissionDTO.getCity());
		cvRequestHeaders.setProvinceId(rFASubmissionDTO.getProvinceId());
		cvRequestHeaders.setPostalCode(rFASubmissionDTO.getPostalCode());
		Date needDate = (rFASubmissionDTO.getNeedDate() == null)
				? null
				: CommonConstants.dateFormatter.parse(rFASubmissionDTO.getNeedDate());
		cvRequestHeaders.setNeedDate(needDate);
		cvRequestHeaders.setContactPhoneNumber(rFASubmissionDTO.getContactPhoneNumber());
		CvRequestors cvRequestors = iCvRequestorsRepository.findById(requestorId).get();
		cvRequestHeaders.setCvRequestors(cvRequestors);
		iCvRequestHeadersRepository.save(cvRequestHeaders);
		List<RFAAssetDTO> assetDTOs = rFASubmissionDTO.getAssetDTOs();
		RFAResponseDTO rfaResponseDTO = new RFAResponseDTO();
		rfaResponseDTO.setRequestHeaderId(cvRequestHeaders.getRequestHeaderId());
		rfaResponseDTO.setRequestIds(new ArrayList<>());
		if (assetDTOs != null && assetDTOs.size() > 0) {
			for (RFAAssetDTO rFAAssetDTO : assetDTOs) {
				CvMasterListV cvMasterListV = new CvMasterListV();
				cvMasterListV.setMasterListId(rFAAssetDTO.getMasterListId());
				cvRequests.setCvMasterListV(cvMasterListV);
				cvRequests.setCvRequestHeaders(cvRequestHeaders);
				iCvRequestsRepository.save(cvRequests);
				rfaResponseDTO.getRequestIds().add(cvRequests.getRequestId());
			}
		}
		return rfaResponseDTO;
	}
}
