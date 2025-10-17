package ca.gc.hc.sdp.audit;

public @interface AuditRequest {
	boolean enabled() default false;

	boolean url() default true;

	AuditHeader header();

	boolean body() default false;

	boolean method() default false;
}
