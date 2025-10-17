package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class SgBmaDTO {

	private String sgAccountId;
	private String requestorPortalId;
	private String firstName;
	private String lastName;
	private String telephone;
	private String phoneExt = "5";
	private String email;
	private String countryCode = "1";
	private String prefCorrespondenceLang = "ENGLISH";
	private String displayInfo;
	private SgBmaClaimDTO claimDTO;

}
