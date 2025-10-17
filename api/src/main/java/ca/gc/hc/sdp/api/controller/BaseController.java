package ca.gc.hc.sdp.api.controller;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.nio.charset.StandardCharsets;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;

import javax.persistence.EntityNotFoundException;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.data.domain.Page;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.multipart.MaxUploadSizeExceededException;

import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.PageResultDTO;
import ca.gc.hc.sdp.common.exception.RestException;

public class BaseController {

	protected static final Logger log = LoggerFactory.getLogger(BaseController.class);

	@Autowired
	private MessageSource messageSource;

	/**
	 * Retrieves a localized message from the application's message source using the
	 * provided message code.
	 *
	 * @param code
	 *            the message key to resolve from the resource bundle
	 * @return the localized message, or null if not found
	 */
	protected String getResourceMessage(String code) {
		try {
			MessageSourceAccessor accessor = new MessageSourceAccessor(messageSource);
			return accessor.getMessage(code);
		} catch (Exception ex) {
			BaseController.log.error(
					getClass().getName() + "::getResourceMessage: Unable to get resource string for code: " + code);
			return null;
		}
	}

	/**
	 * Handles known exceptions and maps them to appropriate HTTP responses.
	 * 
	 * Converts exceptions into ResponseEntity objects with meaningful HTTP status
	 * codes and localized error messages.
	 *
	 * @param ex
	 *            the exception to handle
	 * @return a ResponseEntity containing a message and status code
	 */
	protected ResponseEntity<String> handleException(Exception ex) {
		BaseController.log.error(getClass().getName() + "::handleException: ", ex);

		if (ex instanceof NumberFormatException) {
			return new ResponseEntity<String>(getResourceMessage("400"), HttpStatus.BAD_REQUEST);
		} else if (ex instanceof NoSuchElementException || ex instanceof EntityNotFoundException) {
			return new ResponseEntity<String>(getResourceMessage("404"), HttpStatus.NOT_FOUND);
		} else if (ex instanceof MaxUploadSizeExceededException) {
			return new ResponseEntity<String>(getResourceMessage("400"), HttpStatus.BAD_REQUEST);
		} else if (ex instanceof RestException) {
			RestException re = (RestException) ex;
			if ("400".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResponseBody(re), HttpStatus.BAD_REQUEST);
			} else if ("409".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResponseBody(re), HttpStatus.CONFLICT);
			} else if ("404".equals(re.getHttpStatus())) {
				return new ResponseEntity<String>(getResourceMessage("404"), HttpStatus.NOT_FOUND);
			}
		}
		return new ResponseEntity<String>(getResourceMessage("500"), HttpStatus.INTERNAL_SERVER_ERROR);
	}

	/**
	 * Constructs a human-readable response body for a RestException.
	 * 
	 * Combines the HTTP status message with individual error details.
	 *
	 * @param re
	 *            the RestException containing error codes
	 * @return a string representation of the error details
	 */
	private String getResponseBody(RestException re) {
		StringBuilder sb = new StringBuilder();
		sb.append(getResourceMessage(re.getHttpStatus()));
		for (String error : re.getErrors()) {
			sb.append("\n  ");
			sb.append(getResourceMessage(error));
		}
		BaseController.log.error(getClass().getName() + "::handleException: " + sb.toString());
		return sb.toString();
	}

	/**
	 * Checks whether a given string represents a valid integer.
	 *
	 * @param number
	 *            the string to check
	 * @return true if the string is a valid integer, false otherwise
	 */
	protected boolean isInteger(String number) {
		try {
			Integer.parseInt(number);
		} catch (NumberFormatException ex) {
			return false;
		}

		return true;
	}

	/**
	 * Converts paginated entity data into a PageResultDTO suitable for client
	 * responses.
	 *
	 * @param pageData
	 *            the original Page returned from the repository
	 * @param data
	 *            the DTO-mapped data for the current page
	 * @param totalFilteredElements
	 *            the number of elements after filtering
	 * @return a populated PageResultDTO with pagination metadata
	 */
	protected PageResultDTO convertEntityToPageResultDTO(Page<?> pageData, List<?> data, long totalFilteredElements) {
		PageResultDTO pageResultDTO = new PageResultDTO();
		pageResultDTO.setTotalElements(pageData.getTotalElements());
		pageResultDTO.setTotalPages(pageData.getTotalPages());
		pageResultDTO.setData(data);
		pageResultDTO.setTotalFilteredElements(totalFilteredElements);
		pageResultDTO.setCurrentPage(pageData.getNumber());
		return pageResultDTO;

	}

	/**
	 * Normalizes the "searchBy" parameter by decoding URL-encoded content.
	 * 
	 * If decoding fails due to a malformed encoding sequence, this method falls
	 * back to replacing '+' with spaces.
	 *
	 * @param requestParams
	 *            a map of request parameters to inspect and normalize
	 */
	protected void normalizeSearchBy(Map<String, String> requestParams) {
		String searchBy = requestParams.get(CommonConstants.SEARCH_BY);
		if (searchBy != null) {
			try {
				searchBy = URLDecoder.decode(searchBy, StandardCharsets.UTF_8.name());
			} catch (UnsupportedEncodingException ex) {
				// Bad encoding sequence, fallback to manual clean
				BaseController.log.warn("Failed to URL decode searchBy, falling back. value=" + searchBy, ex);
				searchBy = searchBy.replace('+', ' ');
			}
			requestParams.put(CommonConstants.SEARCH_BY, searchBy);
		}
	}
}
