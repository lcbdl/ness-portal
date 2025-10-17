package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class RFAAssetDTO {
	private Long masterListId;
	private Long quantity;
	private String assetType;
	private String productCategory;
	private String productSize;
	private String productQuality;
	private String supplier;
	private String manufacturer;
	private String productAttribute;
	private String productModel;
}
