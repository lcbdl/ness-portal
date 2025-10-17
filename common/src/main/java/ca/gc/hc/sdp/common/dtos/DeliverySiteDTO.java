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
public class DeliverySiteDTO {

	private Long deliverySiteId;

	private RequestorsDTO requestor;
	private String deliverySiteNameEng;
	private String deliverySiteNameFrc;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date activityEndDate;
	private String ultraLowFlag;
	private String delFacilityFlag;
	private String delFacilityNumber;
	private String address;
	private String address2;
	private String city;
	private String postalCode;

	private ProvincesDTO province;

	private String state;
	private String country;
	private BigDecimal latitude;
	private BigDecimal longitude;
	private String deliveryInstructions;
	private String loadingDockExists;

	private Long orgId;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date creationDate;
	private String createdBy;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date lastUpdateDate;
	private String lastUpdatedBy;
	private String status;

	private String palletRackingFlag;
	private String standardFreezerFlag;
	private String heatingFlag;
	private String coolingFlag;
	private String siteNumber;

	private List<DeliverySiteContactDTO> contacts;

	private List<DeliverySiteAttachmentDTO> attachments;
}
