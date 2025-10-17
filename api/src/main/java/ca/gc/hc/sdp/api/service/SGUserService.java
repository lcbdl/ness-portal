package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.common.dtos.SGUserDTO;

@Service
public class SGUserService extends BaseService implements ISGUserService {

	@Override
	public List<String> validateSGUser(SGUserDTO sgUserDTO) {
		List<String> errors = new ArrayList<String>();
		if (sgUserDTO.getRequestorProfileId() == null) {
			errors.add("400.requestorProfileId.null");
		}
		if (sgUserDTO.getUserId() == null) {
			errors.add("400.userId.null");
		}
		return errors;
	}

}
