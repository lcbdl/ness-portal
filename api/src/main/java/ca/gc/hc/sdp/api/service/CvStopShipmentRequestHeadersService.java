package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.api.repository.ICvStopShipmentRequestHeadersRepository;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.RequestHeaderDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;

@Service
public class CvStopShipmentRequestHeadersService extends BaseService implements ICvStopShipmentRequestHeadersService {

	protected static final Logger logger = LoggerFactory.getLogger(CvStopShipmentRequestHeadersService.class);

	@Autowired
	private CvRequestorsService cvRequestorsService;

	@Autowired
	private CvRequestorProfilesService cvRequestorProfilesService;

	@Autowired
	private CvStopshipRequestDetailsService cvStopshipRequestDetailsService;

	@Autowired
	private ICvStopShipmentRequestHeadersRepository iCvStopShipmentRequestHeadersRepository;

	@Override
	public CvStopShipmentRequestHeaders convertDTOtoRequestHeaderEntity(final RequestHeaderDTO requestHeaderDTO) {
		final CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders = new CvStopShipmentRequestHeaders();
		final var cvRequestors = this.cvRequestorsService.findById(Long.parseLong(requestHeaderDTO.getRequestorId()));
		if (cvRequestors.isPresent()) {
			cvStopShipmentRequestHeaders.setCvRequestors(cvRequestors.get());
		} else {
			logger.error(this.getClass().getName() + "::cvRequestorsService\n"
					+ "        .findById: Unable to get cvRequestors for id: " + requestHeaderDTO.getRequestorId());
			return null;
		}

		final var cvRequestorProfiles = this.cvRequestorProfilesService
				.findById(Long.parseLong(requestHeaderDTO.getRequestorProfileId()));
		if (cvRequestorProfiles.isPresent()) {
			cvStopShipmentRequestHeaders.setCvRequestorProfiles(cvRequestorProfiles.get());
		} else {
			logger.error(this.getClass().getName() + "::cvRequestorProfilesService\n"
					+ "        .findById: Unable to get cvRequestorProfiles for id: "
					+ requestHeaderDTO.getRequestorProfileId());
			return null;
		}

		final Set<CvStopshipRequestDetails> cvStopshipRequestDetailsSet = new HashSet<>();
		for (final RequestDetailsDTO requestDetailsDTO : requestHeaderDTO.getRequestDetailsDTOs()) {
			final List<CvStopshipRequestDetails> cvStopshipRequestDetailsList = this.cvStopshipRequestDetailsService
					.convertDTOtoRequestDetailsEntityList(requestDetailsDTO);
			if (cvStopshipRequestDetailsList != null) {
				cvStopshipRequestDetailsSet.addAll(cvStopshipRequestDetailsList);
			} else {
				return null;
			}
		}
		cvStopShipmentRequestHeaders.setCvStopshipRequestDetails(cvStopshipRequestDetailsSet);

		// TODO: need to ask Hurbay for the RequestHeaderNumber
		// cvStopShipmentRequestHeaders.setRequestHeaderNumber();

		return cvStopShipmentRequestHeaders;
	}

	@Override
	public CvStopShipmentRequestHeaders save(final CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders) {
		return this.iCvStopShipmentRequestHeadersRepository.save(cvStopShipmentRequestHeaders);
	}

	@Override
	public ResponseEntity<?> getRequestorDetailsResponse(
			final CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders, final String language) {

		return new ResponseEntity<ArrayList<StopShipmentRequestDTO>>(this.cvStopshipRequestDetailsService
				.convertEntityToStopShipmentRequestDTOs(cvStopShipmentRequestHeaders, language), HttpStatus.CREATED);
	}

	@Override
	public ArrayList<CvStopShipmentRequestHeaders> findAllRequestsForUser(final Long userProfileId) {
		return this.iCvStopShipmentRequestHeadersRepository.findAllRequestsForUser(userProfileId);
	}

}
