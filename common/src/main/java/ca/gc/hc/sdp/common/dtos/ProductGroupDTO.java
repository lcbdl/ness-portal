package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class ProductGroupDTO {

	private CodeDescriptionDTO type;
	private CodeDescriptionDTO category;
	private List<Other> other;

	@Data
	public static class Other {

		private CodeDescriptionDTO size;
		private CodeDescriptionDTO quality;
		private CodeDescriptionDTO attribute;
		private CodeDescriptionDTO manufacturer;
	}

}
