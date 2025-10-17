package ca.gc.hc.sdp.controllers;

import java.util.Locale;

import javax.inject.Provider;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;

import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.webflow.FormsControl;

@Controller
public class WebflowController {
	@Autowired
	private Provider<FormsControl> formsControl;

	private static final Logger log = LoggerFactory.getLogger(WebflowController.class);

	@RequestMapping("/next")
	public String next(Model model, Locale locale) {
		formsControl.get().nextPage();
		return getRedirectPrevNextUrl(locale);
	}

	@RequestMapping("/previous")
	public String previos(Model model, Locale locale) {
		formsControl.get().previousPage();
		return getRedirectPrevNextUrl(locale);
	}

	private String getRedirectPrevNextUrl(Locale locale) {
		return Constants.REDIRECT + "/" + formsControl.get().getPageUrl(formsControl.get().getCurrentPageName());
	}
}
