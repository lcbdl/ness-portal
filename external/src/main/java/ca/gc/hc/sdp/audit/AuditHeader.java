package ca.gc.hc.sdp.audit;

public @interface AuditHeader {
	boolean enabled() default false;
}
