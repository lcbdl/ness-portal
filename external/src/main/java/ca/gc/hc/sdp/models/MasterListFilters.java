package ca.gc.hc.sdp.models;

import lombok.AllArgsConstructor;
import lombok.NoArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class MasterListFilters {
	public List<String> assetType;
	public List<String> productCategory;
	public List<String> productSize;
	public List<String> productQuality;
	public List<String> manufacturer;
	public List<String> productAttribute;
	public List<String> productModel;
}