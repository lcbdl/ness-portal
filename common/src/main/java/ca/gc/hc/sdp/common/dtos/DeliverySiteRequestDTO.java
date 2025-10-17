package ca.gc.hc.sdp.common.dtos;

import java.math.BigDecimal;
import java.util.Date;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class DeliverySiteRequestDTO {
	private Long deliverySiteId;
	private Long requestorId;
	private Long orgId;
	private String deliverySiteName;
	private String status;
	private String address;
	private String address2;
	private String city;
	private String postalCode;
	private Long provinceId;
	private String country;
	private BigDecimal latitude;
	private BigDecimal longitude;
	private String standardFreezerFlag;
	private String ultraLowFlag;
	private String heatingFlag;
	private String coolingFlag;
	private String loadingDockExists;
	private String palletRackingFlag;
	private String delFacilityFlag;
	private String delFacilityNumber;
	private String siteNumber;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private Date lastUpdateDate;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy/MM/dd")
	private Date activityEndDate;
	private List<ContactRequestDTO> contacts;
	private String deliveryInstructions;
	private String createdBy;
	private String lastUpdatedBy;
	// This is used to pass file IDs from the frontend. The service will load files
	// based on these IDs and convert them to attachments.
	private List<String> fileIds;
	private List<DeliverySiteAttachmentDTO> attachments;
}
