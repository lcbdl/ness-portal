package ca.gc.hc.sdp.models.webflow;

import javax.servlet.http.HttpServletRequest;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.context.annotation.Scope;
import org.springframework.web.context.WebApplicationContext;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;

import ca.gc.hc.sdp.constants.Constants;

@EnableWebMvc
@Configuration
public class FormControlConfig {
	@Bean
	@Scope(WebApplicationContext.SCOPE_SESSION)
	public FormsControl formsControl(HttpServletRequest request) {
		FormPage formPage_0 = new FormPage(Constants.VIEW_RFA_AUTHORIZATION, 0, true);
		FormPage formPage_1 = new FormPage(Constants.VIEW_RFA_CONTACT_INFORMATION, 1, false);
		FormPage formPage_2 = new FormPage(Constants.VIEW_RFA_REQUEST_FORM, 2, true);
		FormPage formPage_3 = new FormPage(Constants.VIEW_RFA_REVIEW, 3, true);
		return new FormsControl(new FormPage[]{formPage_0, formPage_1, formPage_2, formPage_3});
	}
}