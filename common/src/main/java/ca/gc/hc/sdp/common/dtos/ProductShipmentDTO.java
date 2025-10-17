package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class ProductShipmentDTO extends DashboardCommonDTO {

	private String source;
	private String expiryDate;
	private String lot;
	private String sku;
	private String shipDate;
	private String trackingIdentifier;
	private String shipUnits;
	private String unitsPerPackage;
	private String supplier;
	private String carrier;
}