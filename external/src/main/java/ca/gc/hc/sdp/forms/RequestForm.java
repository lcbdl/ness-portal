package ca.gc.hc.sdp.forms;

import ca.gc.hc.sdp.common.dtos.RFAAssetDTO;

import java.util.List;

import org.apache.commons.lang3.StringUtils;

public class RequestForm {

	private String assistanceTypeCode = null;
	private String productTypeId = null;
	private String productCategoryId = null;

	private String productSizeId = null;
	private String productQualityId = null;
	private String manufacturerId = null;

	private String productModelId = null;
	private String productAttributeId = null;

	private String currentRequestorId = null;
	private String global_filter = null;

	private List<RFAAssetDTO> selectedAssets;

	public void setAssistanceTypeCode(String assistanceTypeCode) {
		this.assistanceTypeCode = assistanceTypeCode;
	}

	public String getAssistanceTypeCode() {
		return this.assistanceTypeCode;
	}

	public boolean isGeneralAssistanceType() {
		return StringUtils.equals("GENERAL", assistanceTypeCode);
	}

	public boolean isManufacturerAssistanceType() {
		return StringUtils.equals("MANUFACTURER", assistanceTypeCode);
	}

	public boolean isModelNumberAssistanceType() {
		return StringUtils.equals("MODEL_NUMBER", assistanceTypeCode);
	}

	public void setProductTypeId(String productTypeId) {
		this.productTypeId = productTypeId;
	}

	public String getProductTypeId() {
		return this.productTypeId;
	}

	public void setProductCategoryId(String productCategoryId) {
		this.productCategoryId = productCategoryId;
	}

	public String getProductCategoryId() {
		return this.productCategoryId;
	}

	public void setProductSizeId(String productSizeId) {
		this.productSizeId = productSizeId;
	}

	public String getProductSizeId() {
		return this.productSizeId;
	}

	public void setProductQualityId(String productQualityId) {
		this.productQualityId = productQualityId;
	}

	public String getProductQualityId() {
		return this.productQualityId;
	}

	public void setManufacturerId(String manufacturerId) {
		this.manufacturerId = manufacturerId;
	}

	public String getManufacturerId() {
		return this.manufacturerId;
	}

	public void setProductModelId(String productModelId) {
		this.productModelId = productModelId;
	}

	public String getProductModelId() {
		return this.productModelId;
	}

	public void setProductAttributeId(String productAttributeId) {
		this.productAttributeId = productAttributeId;
	}

	public String getProductAttributeId() {
		return this.productAttributeId;
	}

	public void setCurrentRequestorId(String currentRequestorId) {
		this.currentRequestorId = currentRequestorId;
	}

	public String getCurrentRequestorId() {
		return this.currentRequestorId;
	}

	public void setGlobal_filter(String global_filter) {
		this.global_filter = global_filter;
	}

	public String getGlobal_filter() {
		return this.global_filter;
	}

	public void setSelectedAssets(List<RFAAssetDTO> selectedAssets) {
		this.selectedAssets = selectedAssets;
	}

	public List<RFAAssetDTO> getSelectedAssets() {
		return this.selectedAssets;
	}

	@Override
	public String toString() {
		StringBuffer sb = new StringBuffer();
		String readLine = "";
		if (selectedAssets != null) {
			int i = 0;
			for (RFAAssetDTO selectedAsset : selectedAssets) {
				readLine = "RFAAssetDTO[" + i + "]{" + "masterListId=" + selectedAsset.getMasterListId()
						+ ", assetType='" + selectedAsset.getAssetType() + '\'' + ", productCategory='"
						+ selectedAsset.getProductCategory() + '\'' + ", productSize='" + selectedAsset.getProductSize()
						+ '\'' + ", productQuality=" + selectedAsset.getProductQuality() + '\'' + ", supplier="
						+ selectedAsset.getSupplier() + '\'' + "}";
				sb.append(readLine);
				i++;
			}
		}
		return sb.toString();
	}
}