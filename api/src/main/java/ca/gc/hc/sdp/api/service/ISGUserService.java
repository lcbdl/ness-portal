package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.common.dtos.SGUserDTO;

import java.util.List;

public interface ISGUserService {
	public List<String> validateSGUser(SGUserDTO sgUserDTO);
}
