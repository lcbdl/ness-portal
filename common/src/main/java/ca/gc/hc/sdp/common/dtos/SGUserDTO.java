package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

import java.io.Serializable;

@Data
public class SGUserDTO implements Serializable {
	private static final long serialVersionUID = 6695071626959915110L;

	private Long requestorProfileId;
	private String userId;
}
