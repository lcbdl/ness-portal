package ca.gc.hc.sdp.audit;

public @interface AuditResponse {
	boolean enabled() default false;

	AuditHeader header();

	boolean body() default false;

	boolean statusCode() default true;
}
