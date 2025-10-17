package ca.gc.hc.sdp.services;

import ca.gc.hc.sdp.common.dtos.DataRoot;
import ca.gc.hc.sdp.models.paging.FilterCriterion;
import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

@Service
public class JSonBusinessService {

	private static final Logger log = LoggerFactory.getLogger(JSonBusinessService.class);

	public String serializeObjectToJsonString(Object object) {
		Gson gson = new Gson();
		return gson.toJson(object);
	}

	public <T> T deserializeJsonStringToObject(String jsonStr, Class<T> clazz) {
		Gson gson = new Gson();
		return gson.fromJson(jsonStr, clazz);
	}

	public <T> List<T> deserializeJsonStringToObjectList(String jsonStr, Class<T[]> clazz) {
		Gson gson = new Gson();
		T[] array = gson.fromJson(jsonStr, clazz);
		return Arrays.asList(array);
	}

	public <T> List<T> deserializeJsonStringToObjectList(String jsonStr, FilterCriterion filterCriterion,
			Class<T[]> clazz) {
		Pattern pattern = Pattern.compile("\\{((?:[^{}]*)*)\\}", Pattern.UNICODE_CHARACTER_CLASS);
		Matcher matcher = pattern.matcher(jsonStr);
		String jsonObject = "[";
		int i = 0;
		while (matcher.find()) {
			String foundStr = searchFromJsonObject(matcher.group(),
					"(?i)[:]\\s*\\\"[^\\\"]*(" + filterCriterion.getEscapedValue() + ")[^\\\"]*");
			if (!StringUtils.isBlank(foundStr)) {
				if (i == 0)
					jsonObject = jsonObject + foundStr;
				else
					jsonObject = jsonObject + "," + foundStr;
				i++;
			}
		}
		jsonObject = jsonObject + "]";
		Gson gson = new Gson();
		T[] array = gson.fromJson(jsonObject, clazz);
		return Arrays.asList(array);
	}

	public <T> DataRoot<T> deserializeJsonStringToDataCollection(String jsonStr, Class<T> type) {
		Gson gson = new Gson();
		Type collectionType = TypeToken.getParameterized(DataRoot.class, type).getType();
		DataRoot<T> dataCollection = gson.fromJson(jsonStr, collectionType);

		return dataCollection;
	}

	private String searchFromJsonObject(String jsonObject, String re) {
		Pattern pattern = Pattern.compile(re, Pattern.UNICODE_CHARACTER_CLASS);
		Matcher matcher = pattern.matcher(jsonObject);
		if (matcher.find()) {
			return jsonObject;
		}
		return "";
	}

}
