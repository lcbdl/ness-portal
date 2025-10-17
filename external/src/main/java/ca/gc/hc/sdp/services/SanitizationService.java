package ca.gc.hc.sdp.services;

import org.owasp.validator.html.AntiSamy;
import org.owasp.validator.html.CleanResults;
import org.owasp.validator.html.Policy;
import org.owasp.validator.html.PolicyException;
import org.owasp.validator.html.ScanException;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import javax.annotation.PostConstruct;
import java.lang.reflect.Field;

@Service
public class SanitizationService {

	@Autowired
	private AntiSamy antiSamy;
	private Policy policy;

	private static final Logger logger = LoggerFactory.getLogger(SanitizationService.class);

	@PostConstruct
	public void init() throws PolicyException {
		policy = Policy.getInstance(getClass().getResourceAsStream("/antisamy.xml"));
	}

	public boolean validateXssString(final String value) {
		logger.debug("::SantizationService:original value: " + value);
		String stringParameter = value;
		if (stringParameter == null) {
			return false;
		}
		try {
			CleanResults cr = antiSamy.scan(stringParameter, policy);
			return cr.getNumberOfErrors() == 0;
		} catch (Exception e) {
			logger.error("Error while xss processing " + e.getMessage());
			return false;
		}
	}

	public String filterString(final String potentiallyDirtyParameter) {
		logger.debug("::SantizationService:original value: " + potentiallyDirtyParameter);
		String stringParameter = potentiallyDirtyParameter;
		if (stringParameter == null) {
			return null;
		}
		try {
			CleanResults cr = antiSamy.scan(stringParameter, policy);
			if (cr != null && cr.getNumberOfErrors() > 0) {
				printDebug(cr, stringParameter);
			}
			stringParameter = cr.getCleanHTML();
		} catch (Exception e) {
			logger.error("Error while xss processing " + e.getMessage());
		}
		return stringParameter;
	}

	public Object cleanObject(Object modelObject)
			throws IllegalStateException, IllegalAccessException, ScanException, PolicyException {
		logger.debug("::SantizationService:");

		Field[] publicFields = modelObject.getClass().getDeclaredFields();
		for (Field field : publicFields) {
			if (field.getType().equals(String.class)) {
				field.setAccessible(true);
				Object value = field.get(modelObject);
				if (value != null) {
					logger.info("::SantizationService:original value: " + (String) value);
					String cleanValue = antiSamy.scan((String) value, policy).getCleanHTML();
					field.set(modelObject, cleanValue);
					logger.info("::SantizationService:cleaned value: " + (String) cleanValue);
				}
			}
		}
		return modelObject;
	}

	private void printDebug(final CleanResults cr, final String potentiallyDirtyParameter) {
		final StringBuilder builder = new StringBuilder("antisamy encountered problem with input:");
		builder.append(potentiallyDirtyParameter);
		builder.append("\n error");
		builder.append(cr.getErrorMessages());

		logger.debug(builder.toString());
	}

}
