package ca.gc.hc.sdp.interceptor;

import java.util.Optional;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.handler.HandlerInterceptorAdapter;
import org.springframework.web.servlet.view.RedirectView;
import ca.gc.hc.sdp.constants.Constants;

@Component
public class RedirectInterceptor extends HandlerInterceptorAdapter {
	private static final Logger logger = LoggerFactory.getLogger(RedirectInterceptor.class);

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {

		// if it is a ping request, return "true" without any further process
		if (request.getRequestURI().endsWith("/ping")) {
			try {
				response.getWriter().write("true");
				return false;
			} catch (Exception err) {
				logger.error("Failing to processing ping: ", err);
			}
		}

		// for future release of stop shipment requests
		// String requestUri = request.getServletPath().toLowerCase();
		// String[] urlsAllowedWithoutDisclaimerAgreement = new String[]
		// {Constants.ROOT_URL_MAPPING,
		// Constants.HOME_URL_MAPPING.toLowerCase(),
		// Constants.USER_PROFILE_URL_MAPPING.toLowerCase(),
		// "/sglogin", "/sgloginsubmit", "/sglogout", "/sgclearcookies"};
		// if (requestUri.indexOf(".") == -1
		// &&
		// !Arrays.stream(urlsAllowedWithoutDisclaimerAgreement).anyMatch(requestUri::equals))
		// {
		// // the requested url is a view name, not .css or .js , and it is not the home
		// page
		// Object disclaimerAgreed =
		// request.getSession().getAttribute(Constants.SESSION_DISCLAIMER_AGREED);
		// if (disclaimerAgreed == null || !(boolean) disclaimerAgreed) {
		// try {
		// String redirectPath = request.getContextPath();
		// if (redirectPath == null || redirectPath == "") {
		// redirectPath = "/";
		// }
		// response.sendRedirect(redirectPath);
		// return false;
		// } catch (IOException e) {
		// // TODO Auto-generated catch block
		// e.printStackTrace();
		// return true;
		// }
		// }
		// }

		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) {
		String vn = Optional.ofNullable(modelAndView).map(ModelAndView::getViewName).orElse("");
		if (StringUtils.startsWith(vn, Constants.REDIRECT)) {
			String redirectUrl = null;
			String[] arrOfStr = StringUtils.split(vn, ":");
			if (arrOfStr != null && arrOfStr.length == 2) {
				redirectUrl = arrOfStr[1];
			}
			if (redirectUrl != null) {
				StringBuilder sb = new StringBuilder();
				if (StringUtils.startsWith(redirectUrl, "/")) {
					sb.append(Optional.ofNullable(request).map(HttpServletRequest::getContextPath).orElse(""));
					if (redirectUrl != null) {
						sb.append(redirectUrl);
					}
				}
				String targetUrl = sb.toString();

				logger.debug("---Post Method Execution---postHandle() " + redirectUrl + ", " + targetUrl);

				if (!StringUtils.isBlank(targetUrl)) {
					RedirectView view = new RedirectView(redirectUrl, true);
					view.setExposeModelAttributes(false);
					modelAndView.setView(view);
				}
			}
		}
	}
}
