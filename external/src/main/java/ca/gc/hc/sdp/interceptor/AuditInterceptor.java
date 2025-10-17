package ca.gc.hc.sdp.interceptor;

import java.lang.annotation.Annotation;
import java.lang.reflect.Type;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Map;
import java.util.Optional;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.sleuth.Tracer;
import org.springframework.context.ApplicationEventPublisher;
import org.springframework.stereotype.Component;
import org.springframework.web.method.HandlerMethod;
import org.springframework.web.servlet.HandlerInterceptor;
import org.springframework.web.servlet.ModelAndView;

import com.google.gson.Gson;
import com.google.gson.reflect.TypeToken;

import ca.gc.hc.sdp.audit.AuditFields;
import ca.gc.hc.sdp.audit.AuditLog;
import ca.gc.hc.sdp.audit.AuditLog.AuditLogBuilder;
import ca.gc.hc.sdp.audit.AuditRequest;
import ca.gc.hc.sdp.audit.AuditResponse;
import ca.gc.hc.sdp.audit.Auditable;
import ca.gc.hc.sdp.common.dtos.AuditLogType;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@Component
public class AuditInterceptor implements HandlerInterceptor {

	private Logger logger = LoggerFactory.getLogger(AuditInterceptor.class);

	@Autowired
	Tracer tracer;
	@Autowired
	UserProfileBusinessService userProfileBusinessService;

	@Autowired
	private ApplicationEventPublisher applicationEventPublisher;

	@Override
	public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler)
			throws Exception {

		Auditable auditable = isAudited(handler);
		if (auditable != null && auditable.enabled() && auditable.auditRequest() != null
				&& auditable.auditRequest().enabled()) {

			CustomUserDetails currentUser = userProfileBusinessService.getCurrentUserDetails();
			if (currentUser != null) {
				AuditLog auditLog = new AuditLogBuilder(this).traceId(tracer.currentTraceContext().context().traceId())
						.userIdAndUsername(currentUser.getUserProfileId(), currentUser.getUsername())
						.log(parseRequest(request, auditable.auditRequest())).type(AuditLogType.REQUEST).build();

				applicationEventPublisher.publishEvent(auditLog);
			}
		}
		return true;
	}

	@Override
	public void postHandle(HttpServletRequest request, HttpServletResponse response, Object handler,
			ModelAndView modelAndView) throws Exception {

		Auditable auditable = isAudited(handler);
		if (auditable != null && auditable.enabled() && auditable.auditResponse() != null
				&& auditable.auditResponse().enabled()) {
			CustomUserDetails currentUser = userProfileBusinessService.getCurrentUserDetails();
			if (currentUser != null) {
				AuditLog auditLog = new AuditLogBuilder(this).traceId(tracer.currentTraceContext().context().traceId())
						.userIdAndUsername(currentUser.getUserProfileId(), currentUser.getUsername())
						.log(parseResponse(response, auditable.auditResponse())).type(AuditLogType.RESPONSE).build();
				applicationEventPublisher.publishEvent(auditLog);
			}
		}
	}

	private Auditable isAudited(Object handler) {

		if (handler instanceof HandlerMethod) {
			HandlerMethod handlerMethod = (HandlerMethod) handler;
			Auditable methodAnnotation = handlerMethod.getMethodAnnotation(Auditable.class);

			Optional<Annotation> beanAnnotation = Arrays.stream(handlerMethod.getBean().getClass().getAnnotations())
					.filter(a -> a.annotationType().getName().equals(Auditable.class.getName())
							&& ((Auditable) a).enabled())
					.findFirst();
			if (beanAnnotation.isPresent()) {
				if (methodAnnotation != null) {
					if (!methodAnnotation.enabled()) {
						// Method is explictly disabled
						return null;
					} else {
						// Use method annotation if the method has active auditable annotation
						return methodAnnotation;
					}
				} else {
					// Use bean annotation if there is no method annotation.
					return (Auditable) beanAnnotation.get();
				}
			} else {
				// There is no bean level annotation
				if (methodAnnotation != null && methodAnnotation.enabled()) {
					return methodAnnotation;
				}
			}
		}
		return null;
	}

	private String parseRequest(HttpServletRequest request, AuditRequest auditRequest) {
		Map<String, Object> auditAttributes = new HashMap<String, Object>();

		if (auditRequest.url()) {
			auditAttributes.put(AuditFields.URL.name(), request.getRequestURI());
		}
		/*
		 * if(auditRequest.body()) { auditAttributes.put(AuditFields.BODY.name(), ) }
		 */
		return getGsonData(auditAttributes);
	}

	private String parseResponse(HttpServletResponse response, AuditResponse auditResponse) {
		Map<String, Object> auditAttributes = new HashMap<String, Object>();

		if (auditResponse.statusCode()) {
			auditAttributes.put(AuditFields.STATUS_CODE.name(), response.getStatus());
		}
		return getGsonData(auditAttributes);
	}

	private String getGsonData(Map<String, Object> auditAttributes) {
		Gson gson = new Gson();
		Type typeObject = new TypeToken<HashMap>() {
		}.getType();
		String gsonData = gson.toJson(auditAttributes, typeObject);
		return gsonData;
	}
}
