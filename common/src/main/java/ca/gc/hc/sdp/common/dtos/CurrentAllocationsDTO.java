package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class CurrentAllocationsDTO extends DashboardCommonDTO {

	private String masterListId;
	private Boolean highPriorityItem;
	private String supplier;
	private Boolean manufacturerSpecSheetAvailable;
	private String manufacturerSpecSheetLink;
	private Boolean phacProductInfoSheet;
	private Boolean inPhacPossession;
	private String vaccineSupplies;
	private String uploadedBy;
	private String uploadedDate;
	private String status;
	private String statusUpdateDate;
	private List<MasterListAttachmentsDTO> masterListAttachments;

}
