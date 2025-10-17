package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

import java.util.Date;
import java.util.List;

@Data
public class RFASubmissionRequestDTO {
	private Date requestedDate;
	private Number preDeterminedQuestions;
	private String requestorProvinceAuthority;
	private String requestorName;
	private String requestorEmail;
	private String requestorPhoneNumber;
	private String requestorRole;
	private String deliveryContactName;
	private String deliveryContactPhoneNumber;
	private String deliveryStreetName;
	private String deliveryStreetNumber;
	private String deliveryCity;
	private String deliveryProvince;
	private long deliveryProvinceId;
	private String deliveryPostalCode;
	private String deliverySpecs;
	private List<RFAAssetDTO> assetDTOs;
}
