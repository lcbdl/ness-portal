package ca.gc.hc.sdp.common.dtos;

import java.io.Serializable;
import java.util.List;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.ToString;

@Data
@NoArgsConstructor
@ToString
public class PortalUserDTO implements Serializable {

	private static final long serialVersionUID = -2306404699231328174L;

	private String sgAccountId; // Secure Gateway user account id
	private String userProfileId; // SMS user profile id
	private String name; // SMS user full name
	private String phoneNumber;
	private String email;
	private List<String> roles; // SMS user roles
	private CodeDescriptionDTO fpt;
}
