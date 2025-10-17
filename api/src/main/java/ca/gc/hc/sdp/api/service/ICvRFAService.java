package ca.gc.hc.sdp.api.service;

import java.text.ParseException;

import ca.gc.hc.sdp.common.dtos.RFAResponseDTO;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;

@Service
public interface ICvRFAService {

	RFAResponseDTO save(RFASubmissionDTO rFASubmissionDTO) throws ParseException;

	RFAResponseDTO save(Long requestorId, RFASubmissionDTO rFASubmissionDTO) throws ParseException;

}
