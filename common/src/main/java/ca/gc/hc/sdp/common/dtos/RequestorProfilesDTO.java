package ca.gc.hc.sdp.common.dtos;

import java.io.Serializable;

import lombok.Data;

@Data
public class RequestorProfilesDTO implements Serializable {

	private static final long serialVersionUID = 6476965074569614851L;

	private String requestorProfileId;
	private String requestorId;
	private String requestorProvName;
	private String requestorProvShortName;
	private String profileNumber;
	private String firstName;
	private String lastName;
	private String contactName;
	private String contactAuthority;
	private String contactEmail;
	private String contactPhoneNumber;
	private String receiverName;
	private String receiverPhoneNumber;
	private String streetNumber;
	private String streetName;
	private String city;
	private String postalCode;
	private String sgAccountId;
}
