package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StopShipmentsFieldsDTO {

	public List<String> statuses;
	public List<String> productTypes;
	public List<String> productCategories;
	public List<String> sizes;
	public List<String> suppliers;

}
