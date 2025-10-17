package ca.gc.hc.sdp.common.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class DashboardCommonDTO {

	private String fptName;
	private ProductDTO productDTO;

}