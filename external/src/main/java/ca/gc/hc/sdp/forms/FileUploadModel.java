package ca.gc.hc.sdp.forms;

import lombok.Data;
import lombok.EqualsAndHashCode;
import org.springframework.web.multipart.MultipartFile;

import javax.validation.constraints.NotNull;
import javax.validation.constraints.Size;

@Data
@EqualsAndHashCode(callSuper = false)
public class FileUploadModel extends BaseForm {
	@NotNull
	@Size(min = 2, max = 30, message = "Invalid length for First Name")
	private String firstName;
	@NotNull
	@Size(min = 2, max = 30, message = "Invalid length for Last Name")
	private String lastName;
	@NotNull
	@Size(min = 2, max = 30, message = "Invalid length for Email Address")
	private String emailAddress;
	@NotNull
	@Size(min = 2, max = 30, message = "Invalid length for Jurisdiction Field")
	private String jurisdiction;
	private String notes;
	private MultipartFile[] files;
}
