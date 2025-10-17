package ca.gc.hc.sdp.forms;

import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.webflow.FileDescriptor;
import ca.gc.hc.sdp.services.SanitizationService;
//import lombok.Data;
//import lombok.EqualsAndHashCode;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;
import org.springframework.web.multipart.MultipartFile;

import java.util.List;

import javax.validation.constraints.NotBlank;
import javax.validation.constraints.NotEmpty;
import javax.validation.constraints.NotNull;
import javax.validation.constraints.Pattern;
import javax.validation.constraints.Size;

//@Data
//@EqualsAndHashCode(callSuper=false)
public class ContactInformationForm {

	// private static final String EMAIL_PATTERN =
	// "^(?=.{1,50}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-](\\S+)(\\.\\S+)*(\\.[A-Za-z]{2,})$";
	private static final String EMAIL_PATTERN = "^(?=.{1,50}@)[A-Za-z0-9_-]+(\\.[A-Za-z0-9_-]+)*@[^-](\\S+)$";
	private static final String POSTAL_PATTERN = "^([ABCEGHJKLMNPRSTVXY]\\d[ABCEGHJKLMNPRSTVWXYZ]) ?(\\d[ABCEGHJKLMNPRSTVWXYZ]\\d)$";
	private static final String NUMBER_PATTERN = "^([0-9]\\d{0,49})$";
	private static final String PHONE_PATTERN = "^\\(?([0-9]{3})\\)?[- ]?([0-9]{3})[- ]?([0-9]{4})$";

	private static SanitizationService sanitizationService;

	static {
		ServletRequestAttributes attr = (ServletRequestAttributes) RequestContextHolder.currentRequestAttributes();
		sanitizationService = (SanitizationService) attr.getRequest().getSession()
				.getAttribute(Constants.SERVICE_SANITIZATION);
	}

	@NotBlank(message = "error.msg.rfa.contactinfo.request.date.not.blank")
	@DateTimeFormat(pattern = "yyyy-mm-dd")
	private String suppliesRequestForDate;

	@NotBlank(message = "error.msg.rfa.contactinfo.request.date.not.blank")
	@DateTimeFormat(pattern = "yyyy-mm-dd")
	private String rfaDate;

	@NotNull(message = "error.msg.rfa.contactinfo.predetermined.question.not.null")
	private Boolean predeterminedQuestions;

	private Boolean fileScanError = false;

	@NotEmpty(message = "error.msg.rfa.contactinfo.request.authority.not.empty")
	private String[] provincialAuthority;

	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.request.name.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.request.name.not.null")
	@NotNull(message = "error.msg.rfa.contactinfo.request.name.not.null")
	private String requestorName;

	@NotBlank(message = "error.msg.rfa.contactinfo.request.user_authority.not.blank")
	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.request.user_authority.size")
	private String requestorAuthority;

	@NotBlank(message = "error.msg.rfa.contactinfo.request.email.not.null")
	@NotNull(message = "error.msg.rfa.contactinfo.request.email.not.null")
	@Pattern(regexp = EMAIL_PATTERN, message = "error.msg.rfa.contactinfo.request.email.regex")
	private String requestorEmailAddress;

	@NotBlank(message = "error.msg.rfa.contactinfo.location.phone_number.not.null")
	@Pattern(regexp = PHONE_PATTERN, message = "error.msg.rfa.contactinfo.request.phone_number.regex")
	private String requestorPhoneNumber;

	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.location.name.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.location.name.not.null")
	@NotNull(message = "error.msg.rfa.contactinfo.location.name.not.null")
	private String deliveryName;

	@NotBlank(message = "error.msg.rfa.contactinfo.location.phone_number.not.null")
	@Pattern(regexp = PHONE_PATTERN, message = "error.msg.rfa.contactinfo.request.phone_number.regex")
	private String deliveryPhoneNumber;

	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.location.street_number.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.location.street_number.not.null")
	@Pattern(regexp = NUMBER_PATTERN, message = "error.msg.rfa.contactinfo.request.street_number.regex")
	private String streetNumber;

	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.location.street_name.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.location.street_name.not.null")
	private String streetName;

	@NotNull(message = "error.msg.rfa.contactinfo.location.city.not.null")
	@Size(min = 1, max = 50, message = "error.msg.rfa.contactinfo.location.city.size")
	private String city;

	@NotBlank(message = "error.msg.rfa.contactinfo.location.province.not.blank")
	private String province;

	private long provinceId;

	@Size(min = 6, max = 7, message = "error.msg.rfa.contactinfo.location.postal_code.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.location.postal_code.not.null")
	@Pattern(regexp = POSTAL_PATTERN, message = "error.msg.rfa.contactinfo.request.postal_code.regex")
	private String postalCode;

	@Size(min = 1, max = 100, message = "error.msg.rfa.contactinfo.location.spec.size")
	@NotBlank(message = "error.msg.rfa.contactinfo.location.spec.not.null")
	@NotNull(message = "error.msg.rfa.contactinfo.location.spec.not.null")
	private String deliverySpecification;

	private MultipartFile[] file;

	// private String[] attachmentFilenames;

	// private String[] attachmentUUIDs;

	private List<String> fileNames;
	private List<String> fileUUIDs;

	private String attachmentFilenameList;

	private String attachmentUUIDList;

	private List<FileDescriptor> attachments;

	public String getSuppliesRequestForDate() {
		return suppliesRequestForDate;
	}

	public void setSuppliesRequestForDate(String suppliesRequestForDate) {
		this.suppliesRequestForDate = suppliesRequestForDate;
	}

	public List<String> getFileUUIDs() {
		return fileUUIDs;
	}

	public void setFileUUIDs(List<String> fileUUIDs) {
		this.fileUUIDs = fileUUIDs;
	}

	public List<String> getFileNames() {
		return fileNames;
	}

	public void setFileNames(List<String> fileNames) {
		this.fileNames = fileNames;
	}

	public String getRfaDate() {
		return rfaDate;
	}

	public void setRfaDate(String rfaDate) {
		this.rfaDate = rfaDate;
	}

	public Boolean getPredeterminedQuestions() {
		return predeterminedQuestions;
	}

	public void setPredeterminedQuestions(Boolean predeterminedQuestions) {
		this.predeterminedQuestions = predeterminedQuestions;
	}

	public Boolean getFileScanError() {
		return fileScanError;
	}

	public void setFileScanError(Boolean fileScanError) {
		this.fileScanError = fileScanError;
	}

	public String[] getProvincialAuthority() {
		return provincialAuthority;
	}

	public void setProvincialAuthority(String[] provincialAuthority) {
		this.provincialAuthority = provincialAuthority;
	}

	public String getRequestorName() {
		return requestorName;
	}

	public void setRequestorName(String requestorName) {
		if (sanitizationService == null)
			this.requestorName = requestorName;
		else
			this.requestorName = sanitizationService.filterString(requestorName);
	}

	public String getRequestorAuthority() {
		return requestorAuthority;
	}

	public void setRequestorAuthority(String requestorAuthority) {
		if (sanitizationService == null)
			this.requestorAuthority = requestorAuthority;
		else
			this.requestorAuthority = sanitizationService.filterString(requestorAuthority);
	}

	public String getRequestorEmailAddress() {
		return requestorEmailAddress;
	}

	public void setRequestorEmailAddress(String requestorEmailAddress) {
		if (sanitizationService == null)
			this.requestorEmailAddress = requestorEmailAddress;
		else
			this.requestorEmailAddress = sanitizationService.filterString(requestorEmailAddress);
	}

	public String getRequestorPhoneNumber() {
		return requestorPhoneNumber;
	}

	public void setRequestorPhoneNumber(String requestorPhoneNumber) {
		if (sanitizationService == null)
			this.requestorPhoneNumber = requestorPhoneNumber;
		else
			this.requestorPhoneNumber = sanitizationService.filterString(requestorPhoneNumber);
	}

	public String getDeliveryName() {
		return deliveryName;
	}

	public void setDeliveryName(String deliveryName) {
		if (sanitizationService == null)
			this.deliveryName = deliveryName;
		else
			this.deliveryName = sanitizationService.filterString(deliveryName);
	}

	public String getDeliveryPhoneNumber() {
		return deliveryPhoneNumber;
	}

	public void setDeliveryPhoneNumber(String deliveryPhoneNumber) {
		if (sanitizationService == null)
			this.deliveryPhoneNumber = deliveryPhoneNumber;
		else
			this.deliveryPhoneNumber = sanitizationService.filterString(deliveryPhoneNumber);
	}

	public String getStreetNumber() {
		return streetNumber;
	}

	public void setStreetNumber(String streetNumber) {
		if (sanitizationService == null)
			this.streetNumber = streetNumber;
		else
			this.streetNumber = sanitizationService.filterString(streetNumber);
	}

	public String getStreetName() {
		return streetName;
	}

	public void setStreetName(String streetName) {
		if (sanitizationService == null)
			this.streetName = streetName;
		else
			this.streetName = sanitizationService.filterString(streetName);
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		if (sanitizationService == null)
			this.city = city;
		else
			this.city = sanitizationService.filterString(city);
	}

	public String getProvince() {
		return province;
	}

	public void setProvince(String province) {
		this.province = province;
		updateProvinceId();
	}

	public long getProvinceId() {
		return provinceId;
	}

	public void setProvinceId(Long provinceId) {
		this.provinceId = provinceId;
	}

	private void updateProvinceId() {
		if (province != null) {
			try {
				this.provinceId = Long.parseLong(province);
			} catch (NumberFormatException e) {
				// Handle the exception if needed
			}
		}
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		if (sanitizationService == null)
			this.postalCode = postalCode;
		else
			this.postalCode = sanitizationService.filterString(postalCode);
	}

	public String getDeliverySpecification() {
		return deliverySpecification;
	}

	public void setDeliverySpecification(String deliverySpecification) {
		if (sanitizationService == null)
			this.deliverySpecification = deliverySpecification;
		else
			this.deliverySpecification = sanitizationService.filterString(deliverySpecification);
	}

	public MultipartFile[] getFile() {
		return file;
	}

	public void setFile(MultipartFile[] file) {
		this.file = file;
	}

	/*
	 * public String[] getAttachmentFilenames() { return attachmentFilenames; }
	 * 
	 * public void setAttachmentFilenames(String[] attachmentFilenames) {
	 * this.attachmentFilenames = attachmentFilenames; }
	 */

	/*
	 * public String[] getAttachmentUUIDs() { return attachmentUUIDs; }
	 * 
	 * public void setAttachmentUUIDs(String[] attachmentUUIDs) {
	 * this.attachmentUUIDs = attachmentUUIDs; }
	 */

	public String getAttachmentFilenameList() {
		return attachmentFilenameList;
	}

	public void setAttachmentFilenameList(String attachmentFilenameList) {
		this.attachmentFilenameList = attachmentFilenameList;
	}

	public String getAttachmentUUIDList() {
		return attachmentUUIDList;
	}

	public void setAttachmentUUIDList(String attachmentUUIDList) {
		this.attachmentUUIDList = attachmentUUIDList;
	}

	public List<FileDescriptor> getAttachments() {
		return attachments;
	}

	public void setAttachments(List<FileDescriptor> attachments) {
		this.attachments = attachments;
	}
}
