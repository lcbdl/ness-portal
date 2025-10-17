package ca.gc.hc.sdp.services;

import java.util.Locale;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.stereotype.Service;

@Service
public class ScreenDetailBusinessService {

	private static final Logger log = LoggerFactory.getLogger(ScreenDetailBusinessService.class);

	@Autowired
	private MessageSource messageSource;

	public String getResourceMessage(String code, Locale locale, String... args) {
		return messageSource.getMessage(code, args, locale);
	}

	public String getPageTitle(String code, Locale locale) {
		return getResourceMessage(code, locale) + " - " + getResourceMessage("application.title", locale);
	}

}
