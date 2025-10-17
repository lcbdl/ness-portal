package ca.gc.hc.sdp.common.dtos;

import java.text.SimpleDateFormat;
import java.util.List;

import lombok.Data;

@Data
public class RFASubmissionDTO {
	private String requestorId;
	private String requestorProfileId;
	private String requestorName;
	private String requestoriProvinceAuthority;
	private String contactName;
	private String contactEmail;
	private String contactPhoneNumber;
	private String receiverName;
	private String receiverPhoneNumber;
	private String streetNumber;
	private String streetName;
	private String city;
	private Long provinceId;
	private String province;
	private String postalCode;
	private String needDate;
	private List<RFAAssetDTO> assetDTOs;

	public RFASubmissionDTO() {

	}

	public RFASubmissionDTO(RFASubmissionRequestDTO rfaSubmissionRequestDTO) {
		this.requestorId = "4"; // hardcoded value until Schema is updated
		this.requestorProfileId = "1"; // hardcoded value until Schema is updated

		this.requestorName = rfaSubmissionRequestDTO.getRequestorName();
		this.requestoriProvinceAuthority = rfaSubmissionRequestDTO.getRequestorProvinceAuthority();
		this.contactEmail = rfaSubmissionRequestDTO.getRequestorEmail();
		this.receiverName = rfaSubmissionRequestDTO.getDeliveryContactName();
		this.contactName = rfaSubmissionRequestDTO.getDeliveryContactName();
		this.contactPhoneNumber = rfaSubmissionRequestDTO.getDeliveryContactPhoneNumber();
		this.receiverPhoneNumber = rfaSubmissionRequestDTO.getDeliveryContactPhoneNumber();
		this.streetName = rfaSubmissionRequestDTO.getDeliveryStreetName();
		this.streetNumber = rfaSubmissionRequestDTO.getDeliveryStreetNumber();
		this.city = rfaSubmissionRequestDTO.getDeliveryCity();
		this.province = rfaSubmissionRequestDTO.getDeliveryProvince();
		this.provinceId = rfaSubmissionRequestDTO.getDeliveryProvinceId();
		this.postalCode = rfaSubmissionRequestDTO.getDeliveryPostalCode();
		this.needDate = new SimpleDateFormat("yyyy-MM-dd").format(rfaSubmissionRequestDTO.getRequestedDate());
		this.assetDTOs = rfaSubmissionRequestDTO.getAssetDTOs();
	}
}
