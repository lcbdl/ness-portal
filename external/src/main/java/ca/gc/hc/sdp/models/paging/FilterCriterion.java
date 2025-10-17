package ca.gc.hc.sdp.models.paging;

import java.net.URLEncoder;
import java.util.regex.Pattern;

public class FilterCriterion {
	private String key;
	private String operation;
	private Object value;

	public FilterCriterion(String key, String operation, Object value) {
		this.key = key;
		this.operation = operation;
		this.value = value;
	}

	public String getKey() {
		return this.key;
	}

	public String getOperation() {
		return this.operation;
	}

	public Object getValue() {
		return this.value;
	}

	public String getHtmlEncodedtValue() {
		return URLEncoder.encode((String) this.value);
	}
	public String getValueString() {
		return (String) this.value;
	}
	public String getEscapedValue() {
		return Pattern.quote((String) this.value);
	}
}
