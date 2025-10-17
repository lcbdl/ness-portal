package ca.gc.hc.sdp.config;

import ca.gc.hc.sdp.models.paging.FilterCriterion;
import org.springframework.format.Formatter;

import java.text.ParseException;
import java.util.Locale;

public class FilterCriterionFormatter implements Formatter<FilterCriterion> {
	@Override
	public FilterCriterion parse(String text, Locale locale) throws ParseException {
		// TODO: find a better logic
		if (text.indexOf("=") > 0) {
			String[] values = text.split("=");
			return new FilterCriterion(values[0], "=", values[1]);
		}
		return null;
	}

	@Override
	public String print(FilterCriterion filterCriterion, Locale locale) {
		return filterCriterion.getKey() + filterCriterion.getOperation() + filterCriterion.getHtmlEncodedtValue();
	}
}
