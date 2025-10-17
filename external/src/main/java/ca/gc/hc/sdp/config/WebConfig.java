package ca.gc.hc.sdp.config;

import java.util.Locale;
import java.util.TimeZone;

import javax.annotation.PostConstruct;

import org.owasp.validator.html.AntiSamy;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.context.annotation.Configuration;
import org.springframework.scheduling.annotation.EnableScheduling;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.config.annotation.EnableWebMvc;
import org.springframework.web.servlet.config.annotation.InterceptorRegistry;
import org.springframework.web.servlet.config.annotation.ResourceHandlerRegistry;
import org.springframework.web.servlet.config.annotation.WebMvcConfigurer;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.i18n.SessionLocaleResolver;
import org.springframework.web.servlet.resource.WebJarsResourceResolver;

import ca.gc.hc.sdp.interceptor.NessLocaleChangeInterceptor;
import ca.canada.ised.wet.cdts.components.wet.interceptor.WETTemplateInterceptor;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.interceptor.AuditInterceptor;
import ca.gc.hc.sdp.interceptor.RedirectInterceptor;
import ca.gc.hc.sdp.interceptor.UserInterceptor;
import nz.net.ultraq.thymeleaf.layoutdialect.LayoutDialect;

@EnableWebMvc
@Configuration
@ComponentScan("ca.canada.ised.wet.cdts")
@EnableScheduling
public class WebConfig implements WebMvcConfigurer {

	/**
	 * The cdn template interceptor.
	 */

	@Autowired
	private WETTemplateInterceptor cdnTemplateInterceptor;
	@Autowired
	private RedirectInterceptor redirectViewInterceptor;
	@Autowired
	private UserInterceptor userInterceptor;
	@Autowired
	private AuditInterceptor auditInterceptor;

	// adds a template interceptor for the thymeleaf components defined in CDTS

	/**
	 * {@inheritDoc}
	 */
	@Override
	public void addInterceptors(final InterceptorRegistry registry) {
		registry.addInterceptor(WebConfig.localeChangeInterceptor()).excludePathPatterns("/**/fontawesome6.6.0/**",
				"/**/js/**", "/**/css/**", "/**/img/**", "/**/webfonts/**");
		registry.addInterceptor(this.cdnTemplateInterceptor);
		registry.addInterceptor(this.redirectViewInterceptor);
		registry.addInterceptor(this.userInterceptor).excludePathPatterns("/**/fontawesome6.6.0/**", "/**/js/**",
				"/**/css/**", "/**/img/**", "/**/webfonts/**");
		registry.addInterceptor(this.auditInterceptor).excludePathPatterns("/**/fontawesome6.6.0/**", "/**/js/**",
				"/**/css/**", "/**/img/**", "/**/webfonts/**");
	}

	// allows us to serve static assets
	@Override
	public void addResourceHandlers(final ResourceHandlerRegistry registry) {
		final String[] STATIC_RESOURCE = {"/", "classpath:/", "classpath:/META-INF/resources/", "classpath:/resources/",
				"classpath:/static/", "classpath:/public/"};

		if (!registry.hasMappingForPattern("/**")) {
			registry.addResourceHandler("/**").addResourceLocations(STATIC_RESOURCE);
		}

		registry.addResourceHandler("/webjars/**").addResourceLocations("/webjars/").resourceChain(false)
				.addResolver(new WebJarsResourceResolver());;
	}

	/**
	 * LocaleChangeInterceptor.
	 *
	 * @return <code>LocaleChangeInterceptor</code>
	 */
	@Bean
	public static LocaleChangeInterceptor localeChangeInterceptor() {
		final NessLocaleChangeInterceptor lci = new NessLocaleChangeInterceptor();
		lci.setParamName("lang");
		return lci;
	}

	@Bean
	public static LocaleResolver localeResolver() {
		final SessionLocaleResolver slr = new SessionLocaleResolver();
		slr.setLocaleAttributeName(Constants.SESSION_LOCALE);
		slr.setDefaultLocale(Locale.CANADA);
		return slr;
	}

	@Bean
	public static LayoutDialect layoutDialect() {
		return new LayoutDialect();
	}

	@Bean
	public static AntiSamy antiSamy() {
		return new AntiSamy();
	}

	@PostConstruct
	public void init() {
		TimeZone.setDefault(TimeZone.getTimeZone("UTC"));
	}

}
