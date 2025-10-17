package ca.gc.hc.sdp.audit;

import java.lang.annotation.*;

/**
 * This annotation is to enable auditing for http request and response. If add
 * this annotation to a controler class leve, all http handling methods will
 * trigger the auditing enless you add this annotation with annotation with
 * enabled = false to specific methods.
 *
 * Here is an example. @Auditable( enabled = true, auditRequest
 * = @AuditRequest(enabled = true, header = @AuditHeader(enabled = false)),
 * auditResponse = @AuditResponse(enabled = true, header = @AuditHeader(enabled
 * = false)) )
 * 
 * @Controller public class ExampleClass() { .... @Auditable( enabled = false,
 *             auditRequest = @AuditRequest(enabled = true, header
 *             = @AuditHeader(enabled = false)), auditResponse
 *             = @AuditResponse(enabled = true, header = @AuditHeader(enabled =
 *             false)) ) @RequestMapping( .... ) public String
 *             displayExamplePage() { .... }
 * 
 *             }
 */
@Target(value = {ElementType.METHOD, ElementType.TYPE})
@Retention(RetentionPolicy.RUNTIME)
public @interface Auditable {
	boolean enabled() default true;

	AuditRequest auditRequest();

	AuditResponse auditResponse();
}
