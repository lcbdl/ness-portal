package ca.gc.hc.sdp.common.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

@Data
@NoArgsConstructor
@AllArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class ProductShipmentFieldsDTO {

	public List<String> productTypes;
	public List<String> productCategories;
	public List<String> suppliers;
	public List<String> sizes;
	public List<String> qualities;

}
