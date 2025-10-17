package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class CurrentAllocationsFieldsDTO {

	public List<String> statuses;
	public List<String> models;
	public List<String> productCategories;
	public List<String> sizes;
	public List<String> suppliers;

}
