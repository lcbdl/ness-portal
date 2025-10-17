package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class ProductDTO {
	private String combinedId;
	private String productType;
	private String productDescription;
	private String productCategory;
	private String size;
	private String quality;
	private String attribute;
	private String manufacturer;
	private String modelNumber;
}
