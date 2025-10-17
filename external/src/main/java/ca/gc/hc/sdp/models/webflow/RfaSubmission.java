package ca.gc.hc.sdp.models.webflow;

import ca.gc.hc.sdp.common.dtos.RFASubmissionDTO;
import ca.gc.hc.sdp.constants.Constants;

import java.util.ArrayList;
import java.util.List;

import org.springframework.validation.BindingResult;

public class RfaSubmission extends RFASubmissionDTO {
	private String formVersion = Constants.RFA_FORM_VERSION;

	private String formLanguage = Constants.ENGLISH;

	private BindingResult contactInformationBindingResult = null;

	private List<FileDescriptor> attachments = new ArrayList<>();
	private List<String> fileUUIDs = new ArrayList<>();
	private List<String> fileNames = new ArrayList<>();
	private Boolean authorized = null;
	private Boolean fileScanError = false;

	// values that are on the contact form but not in back end
	// used to repopulate page from session
	private Boolean predeterminedQuestions = null;
	private String requestorAuthority = "";
	private String deliverySpecification = "";
	private String rfaDate = "";
	//

	private String[] attachmentFilenames;

	// private String[] attachmentUUIDs;
	private String assistanceType = Constants.ASSISTANCE_TYPE_CODES[0];
	private String productType = "";
	private String productCategory = "";

	private String productSize = "";
	private String productQuality = "";
	private String manufacturer = "";

	private String productModel = "";
	private String productAttribute = "";

	private String searchBy = "";

	public String getFormVersion() {
		return this.formVersion;
	}
	public void setFormVersion(String formVersion) {
		this.formVersion = formVersion;
	}

	public String getFormLanguage() {
		return this.formLanguage;
	}
	public void setFormLanguage(String formLanguage) {
		this.formLanguage = formLanguage;
	}

	public BindingResult getContactInformationBindingResult() {
		return contactInformationBindingResult;
	}

	public void setContactInformationBindingResult(BindingResult contactInformationBindingResult) {
		this.contactInformationBindingResult = contactInformationBindingResult;
	}

	public Boolean getPredeterminedQuestions() {
		return this.predeterminedQuestions;
	};
	public void setPredeterminedQuestions(Boolean predeterminedQuestions) {
		this.predeterminedQuestions = predeterminedQuestions;
	}

	public String getRequestorAuthority() {
		return this.requestorAuthority;
	}
	public void setRequestorAuthority(String requestorAuthority) {
		this.requestorAuthority = requestorAuthority;
	}

	public String getDeliverySpecification() {
		return this.deliverySpecification;
	}
	public void setDeliverySpecification(String deliverySpecification) {
		this.deliverySpecification = deliverySpecification;
	}

	public String getRfaDate() {
		return this.rfaDate;
	}
	public void setRfaDate(String rfaDate) {
		this.rfaDate = rfaDate;
	}

	public Boolean getAuthorized() {
		return this.authorized;
	}
	public void setAuthorized(Boolean authorized) {
		this.authorized = authorized;
	}

	public Boolean getFileScanError() {
		return this.fileScanError;
	}
	public void setFileScanError(Boolean fileScanError) {
		this.fileScanError = fileScanError;
	}

	public void setAssistanceType(String assistanceType) {
		this.assistanceType = assistanceType;
	}

	public String getAssistanceType() {
		return this.assistanceType;
	}

	public void setProductType(String productType) {
		this.productType = productType;
	}

	public String getProductType() {
		return this.productType;
	}

	public void setProductCategory(String productCategory) {
		this.productCategory = productCategory;
	}

	public String getProductCategory() {
		return this.productCategory;
	}

	public void setProductSize(String productSize) {
		this.productSize = productSize;
	}

	public String getProductSize() {
		return this.productSize;
	}

	public void setProductQuality(String productQuality) {
		this.productQuality = productQuality;
	}

	public String getProductQuality() {
		return this.productQuality;
	}

	public void setManufacturer(String manufacturer) {
		this.manufacturer = manufacturer;
	}

	public String getManufacturer() {
		return this.manufacturer;
	}

	public void setProductModel(String productModel) {
		this.productModel = productModel;
	}

	public String getProductModel() {
		return this.productModel;
	}

	public void setProductAttribute(String productAttribute) {
		this.productAttribute = productAttribute;
	}

	public String getProductAttribute() {
		return this.productAttribute;
	}

	public void setSearchBy(String searchBy) {
		this.searchBy = searchBy;
	}

	public String getSearchBy() {
		return this.searchBy;
	}
	public String[] getAttachmentFilenames() {
		return attachmentFilenames;
	}

	public void setAttachmentFilenames(String[] attachmentFilenames) {
		this.attachmentFilenames = attachmentFilenames;
	}

	/*
	 * public String[] getAttachmentUUIDs() { return attachmentUUIDs; }
	 * 
	 * public void setAttachmentUUIDs(String[] attachmentUUIDs) {
	 * this.attachmentUUIDs = attachmentUUIDs; }
	 */

	public List<FileDescriptor> getAttachments() {
		return this.attachments;
	}

	public void setAttachments(List<FileDescriptor> attachments) {
		this.attachments = attachments;
	}

	public List<String> getFileUUIDs() {
		return this.fileUUIDs;
	}

	public void setFileUUIDs(List<String> fileUUIDs) {
		this.fileUUIDs = fileUUIDs;
	}

	public List<String> getFileNames() {
		return this.fileNames;
	}

	public void setFileNames(List<String> fileNames) {
		this.fileNames = fileNames;
	}

}
