package ca.gc.hc.sdp.forms;

import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import lombok.Data;
import lombok.EqualsAndHashCode;

@Data
@EqualsAndHashCode(callSuper = false)
public class StopShipmentRequestByProductGroupForm extends BaseForm {
	private RequestDetailsDTO dto;
}
