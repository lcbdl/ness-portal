package ca.gc.hc.sdp.common.dtos;

import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class FileUploadResponseDTO {
	private String message;
	private List<String> fileIds;
}
