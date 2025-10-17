package ca.gc.hc.sdp.validator;

import javax.validation.ConstraintValidator;
import javax.validation.ConstraintValidatorContext;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import ca.gc.hc.sdp.services.SanitizationService;

@Component
public class XssValidator implements ConstraintValidator<XssConstraint, String> {

	@Autowired
	private SanitizationService sanitizationService;

	@Override
	public void initialize(XssConstraint constraintAnnotation) {
		ConstraintValidator.super.initialize(constraintAnnotation);
	}

	@Override
	public boolean isValid(String value, ConstraintValidatorContext context) {
		return sanitizationService.validateXssString(value);
	}

}
