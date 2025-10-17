package ca.gc.hc.sdp.forms;

import java.util.List;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class StopShipmentRequestForm extends BaseForm {
	private List<String> ids; // selected values
	private String action;
}
