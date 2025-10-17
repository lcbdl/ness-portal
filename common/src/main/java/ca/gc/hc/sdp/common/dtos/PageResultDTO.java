package ca.gc.hc.sdp.common.dtos;

import java.io.Serializable;
import java.util.List;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;

import lombok.Data;

@Data
@JsonIgnoreProperties(ignoreUnknown = true)
public class PageResultDTO implements Serializable {
	int currentPage;
	long totalElements;
	long totalFilteredElements;
	int totalPages;
	// ArrayList<?> result;
	List<?> data;
	Object element;
}
