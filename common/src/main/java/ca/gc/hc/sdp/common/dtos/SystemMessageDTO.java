package ca.gc.hc.sdp.common.dtos;

import java.io.Serializable;
import lombok.Data;

@Data
public class SystemMessageDTO implements Serializable {

	private static final long serialVersionUID = -7235456896103365927L;

	private String typeId; // type id for Important Notice, Outage Information etc
	private String typeDescription; // Important Notice, Outage Information etc
	private String details;
	private Integer order = -1; // the order of the message

}
