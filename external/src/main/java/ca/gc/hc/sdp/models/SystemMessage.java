package ca.gc.hc.sdp.models;

import java.io.Serializable;
import lombok.Data;

@Data
public class SystemMessage implements Serializable {

	private static final long serialVersionUID = -7235456896103365927L;

	private String cssClass;
	private String typeDescription; // Important Notice, Outage Information etc
	private String details;

}
