package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class SearchCritiaDTO {

	private String type;
	private Boolean hasAccount;
	private String searchString;
}