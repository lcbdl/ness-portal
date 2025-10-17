package ca.gc.hc.sdp.common.dtos;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileDetails {

	private Long fileId;
	private String fileName;
	private String fileType;
	private String owner;

}