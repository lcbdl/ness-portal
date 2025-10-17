package ca.gc.hc.sdp.models.paging;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.List;
import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
public class Page<T> {

	public Page(List<T> data) {
		this.data = data;
	}

	private List<T> data;
	private List<FilterCriterion> filters;
	private Map<String, Object> tableFilters;
	private Search search;
	private long recordsFiltered;
	private long recordsTotal;
	private int totalPages;
	private int draw;

}
