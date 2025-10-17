package ca.gc.hc.sdp.interceptor;

import java.io.IOException;
import java.util.Arrays;
import java.util.Locale;
import java.util.Map.Entry;

import javax.servlet.ServletException;
import javax.servlet.http.Cookie;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.springframework.util.ObjectUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.servlet.LocaleResolver;
import org.springframework.web.servlet.i18n.LocaleChangeInterceptor;
import org.springframework.web.servlet.support.RequestContextUtils;

import ca.canada.ised.wet.cdts.components.wet.utils.Language;
import ca.gc.hc.sdp.constants.Constants;

/**
 * The Class NessLocaleChangeInterceptor handles locale changes .
 */
public class NessLocaleChangeInterceptor extends LocaleChangeInterceptor {

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws ServletException {

		try {
			String requestUri = request.getRequestURI();
			if (requestUri.endsWith(".js") || requestUri.endsWith(".css") || requestUri.endsWith(".js.map")) {
				return true;
			}
			String path = request.getServletPath();
			String lang = request.getParameter(getParamName());

			if (lang == null) {
				if (Constants.ROOT_URL_MAPPING.equals(path)) {
					if (request.getCookies() == null || Arrays.stream(request.getCookies())
							.filter(c -> c.getName().equals("lang")).findAny().isEmpty()) {
						Cookie cookie = new Cookie("lang", "en");
						response.addCookie(cookie);
					}
				} else if (Constants.UNILINGUAL_URL_MAPPINGS.containsValue(path)) {
					// If the URL is French unilingual URL, then set locale to French
					Locale newLocale = Language.getLocale("fre");
					changeLocale(request, response, newLocale.getLanguage());
				} else if (Constants.UNILINGUAL_URL_MAPPINGS.containsKey(path)) {
					// If the URL is English unilingual URL, then set locale to French
					Locale newLocale = Language.getLocale("eng");
					changeLocale(request, response, newLocale.getLanguage());
				}
			} else {
				if (Constants.ROOT_URL_MAPPING.equals(path)) {
					Locale newLocale = Language.getLocale(lang);
					changeLocale(request, response, newLocale.getLanguage());
					response.sendRedirect(request.getContextPath());
				} else if (Constants.UNILINGUAL_URL_MAPPINGS.containsValue(path) && "eng".equals(lang)) {
					// If the URL is French unilingual URL, but lang == 'eng'
					Locale newLocale = Language.getLocale("eng");
					changeLocale(request, response, newLocale.getLanguage());
					for (Entry<String, String> entry : Constants.UNILINGUAL_URL_MAPPINGS.entrySet()) {
						if (entry.getValue().equals(path)) {
							response.sendRedirect(request.getContextPath() + entry.getKey());
						}
					}
				} else if (Constants.UNILINGUAL_URL_MAPPINGS.containsKey(path) && !"eng".equals(lang)) {
					// If the URL is English unilingual URL, but lang != 'eng'
					Locale newLocale = Language.getLocale("fre");
					changeLocale(request, response, newLocale.getLanguage());
					response.sendRedirect(request.getContextPath() + Constants.UNILINGUAL_URL_MAPPINGS.get(path));
				} else {
					// other unknown URL
					Locale newLocale = Language.getLocale(lang);
					if (newLocale != null) {
						changeLocale(request, response, newLocale.getLanguage());
					}
				}
			}
			// Proceed in any case.
			return true;
		} catch (IOException ioe) {
			logger.warn(ioe.getMessage(), ioe);
			return true;
		}
	}

	/**
	 * Change locale.
	 *
	 * @param request
	 *            the request
	 * @param response
	 *            the response
	 * @param newLocale
	 *            the new locale
	 */
	private void changeLocale(HttpServletRequest request, HttpServletResponse response, String newLocale) {
		if (checkHttpMethod(request.getMethod())) {
			LocaleResolver localeResolver = RequestContextUtils.getLocaleResolver(request);
			if (localeResolver == null) {
				throw new IllegalStateException("No LocaleResolver found: not in a DispatcherServlet request?");
			}
			try {
				localeResolver.setLocale(request, response, StringUtils.parseLocaleString(newLocale));
				Cookie cookie = new Cookie("lang", newLocale);
				response.addCookie(cookie);
			} catch (IllegalArgumentException ex) {
				if (isIgnoreInvalidLocale()) {
					logger.debug("Ignoring invalid locale value [" + newLocale + "]: " + ex.getMessage());
				} else {
					throw ex;
				}
			}
		}
	}

	/**
	 * Check http method.
	 *
	 * @param currentMethod
	 *            the current method
	 * @return true, if successful
	 */
	private boolean checkHttpMethod(String currentMethod) {
		String[] configuredMethods = getHttpMethods();
		if (ObjectUtils.isEmpty(configuredMethods)) {
			return true;
		}
		for (String configuredMethod : configuredMethods) {
			if (configuredMethod.equalsIgnoreCase(currentMethod)) {
				return true;
			}
		}
		return false;
	}
}
