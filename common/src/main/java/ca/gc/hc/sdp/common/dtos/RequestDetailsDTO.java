package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class RequestDetailsDTO {
	// some of the fields are used in ssgroup.js
	private String assetTypeId;
	private String productCategoryId;
	private List<String> productSizeId;
	private List<String> productQualityId;
	private String manufacturerId;
	private String productModelId;
	private List<String> productAttributeId;
	private String statusId;

}
