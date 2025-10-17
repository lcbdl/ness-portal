package ca.gc.hc.sdp.forms;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.multipart.MultipartFile;

import java.util.Date;

@Data
@EqualsAndHashCode(callSuper = false)
public class RFAContactInformationModel extends BaseForm {
	private Date suppliesRequestForDate;
	private Date rfaDate;
	private Boolean predeterminedQuestions;
	private String provincialAuthority;
	private String requestorName;
	private String requestorAuthority;
	private String requestorEmailAddress;
	private String requestorPhoneNumber;
	private String deliveryName;
	private String deliveryPhoneNumber;
	private String streetNumber;
	private String streetName;
	private String city;
	private String province;
	private String postalCode;
	private String deliverySpecification;
	private MultipartFile[] files;
}
