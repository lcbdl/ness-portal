package ca.gc.hc.sdp.common.dtos;

import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class MasterListDTO {

	private Long masterListId;
	private String supplier;
	private String assetType;
	private String productCategory;
	private String productSize;
	private String productQuality;
	private String productAttribute;
	private String manufacturer;
	private String productModel;

}
