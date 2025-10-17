package ca.gc.hc.sdp.exception;

import java.util.Locale;
import javax.servlet.http.HttpServletRequest;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.servlet.ModelAndView;
import org.springframework.web.servlet.NoHandlerFoundException;
import ca.canada.ised.wet.cdts.components.wet.config.WETSettings;
import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.models.CustomUserDetails;
import ca.gc.hc.sdp.services.UserProfileBusinessService;

@ControllerAdvice
public class GlobalExceptionHandle {
	private static final Logger logger = LoggerFactory.getLogger(GlobalExceptionHandle.class);

	@Autowired
	private WETSettings defaultCdnSettings;
	@Autowired
	private UserProfileBusinessService userProfileBusinessService;

	@Value("${operation.userNotFoundRedictURL:#{null}}")
	private String userNotFoundRedictUrl;

	@ExceptionHandler(Exception.class)
	public ModelAndView handleAllException(Exception ex) {

		logger.error("A critical exception occurred", ex);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		ModelAndView model = new ModelAndView(Constants.ERROR_500_VIEW);

		// model.addObject("errorMessage", ex.getMessage());
		model.addObject("cdn", defaultCdnSettings);
		// model.addObject(Constants.CSS_INCLUDES, Constants.CSS_INCLUDES_FILE);
		model.addObject("userName", userDetails.getUsername());
		model.addObject("userEmail", userDetails.getEmail());

		return model;
	}

	@ExceptionHandler(UserDetailNotFoundException.class)
	public ModelAndView handleUserDetailNotFoundException(UserDetailNotFoundException udnfe) {

		logger.error("user detail not found exception occurred", udnfe);

		ModelAndView model = new ModelAndView(Constants.ACCESS_ROLE_REQUIRED_VIEW);

		model.addObject("referrerUrl", userNotFoundRedictUrl);

		return model;
	}

	@ExceptionHandler(NoHandlerFoundException.class)
	@ResponseStatus(code = HttpStatus.NOT_FOUND)
	public ModelAndView handleError404(HttpServletRequest request, Exception ex, Locale locale) {
		logger.error("404 exception occurred", ex);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		ModelAndView model = new ModelAndView(Constants.ERROR_404_VIEW);
		model.addObject("errorMessage", ex.getMessage());
		model.addObject("userName", userDetails.getUsername());
		model.addObject("userEmail", userDetails.getEmail());

		return model;
	}

	@ExceptionHandler(ResourceNotFoundException.class)
	public ModelAndView handleResourceNotFoundException(Exception ex) {

		logger.error("ResourceNotFoundException occurred", ex);

		CustomUserDetails userDetails = userProfileBusinessService.getCurrentUserDetails();

		ModelAndView model = new ModelAndView(Constants.ERROR_VIEW);
		model.addObject("errorMessage", ex.getMessage());
		model.addObject("userName", userDetails.getUsername());
		model.addObject("userEmail", userDetails.getEmail());

		return model;
	}

}
