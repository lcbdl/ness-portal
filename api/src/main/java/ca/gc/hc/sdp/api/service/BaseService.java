package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvRequestorProfiles;
import ca.gc.hc.sdp.api.entity.RequestorProfiles;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.SgBmaClaimDTO;
import ca.gc.hc.sdp.common.dtos.SgBmaDTO;
import java.text.DateFormat;
import java.text.NumberFormat;
import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Locale;
import java.util.stream.Collectors;
import org.apache.commons.lang3.StringUtils;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.MessageSource;
import org.springframework.context.support.MessageSourceAccessor;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

public class BaseService {

	protected static final Logger log = LoggerFactory.getLogger(BaseService.class);

	@Autowired
	private MessageSource messageSource;
	private String language = "en";

	protected String getResourceMessage(String code) {
		MessageSourceAccessor accessor;
		try {
			if ("fr".equalsIgnoreCase(language)) {
				accessor = new MessageSourceAccessor(messageSource, Locale.CANADA_FRENCH);
			} else {
				accessor = new MessageSourceAccessor(messageSource, Locale.CANADA);
			}
			return accessor.getMessage(code);
		} catch (Exception ex) {
			BaseService.log.error(
					getClass().getName() + "::getResourceMessage: Unable to get resource string for code: " + code);
			return null;
		}
	}

	protected String getResourceMessage(String code, Object[] args) {
		MessageSourceAccessor accessor;
		try {
			if ("fr".equalsIgnoreCase(language)) {
				accessor = new MessageSourceAccessor(messageSource, Locale.CANADA_FRENCH);
			} else {
				accessor = new MessageSourceAccessor(messageSource, Locale.CANADA);
			}
			return accessor.getMessage(code, args);
		} catch (Exception ex) {
			BaseService.log
					.error(getClass().getName() + "::getResourceMessage: Unable to get resource string for code: "
							+ code + " and args " + args.toString());
			return null;
		}
	}

	protected String getLanguage() {
		return language;
	}

	protected void setLanguage(String language) {
		this.language = language;
	}

	protected void resetLanguage() {
		language = "en";
	}

	public static ResponseEntity<?> getCodeDescriptionDTOListResponse(
			ArrayList<CodeDescriptionDTO> codeDescriptionDTOS) {
		return new ResponseEntity<ArrayList<CodeDescriptionDTO>>(codeDescriptionDTOS, HttpStatus.OK);
	}

	public static SgBmaDTO convertToDTO(RequestorProfiles requestorProfiles) {
		SgBmaDTO sgBmaDTO = new SgBmaDTO();
		if (requestorProfiles instanceof CvRequestorProfiles) {
			sgBmaDTO.setRequestorPortalId(
					String.valueOf(((CvRequestorProfiles) requestorProfiles).getRequestorProfileId()));
		}
		sgBmaDTO.setSgAccountId(requestorProfiles.getUserId());
		sgBmaDTO.setFirstName(requestorProfiles.getFirstName());
		sgBmaDTO.setLastName(requestorProfiles.getLastName());
		sgBmaDTO.setEmail(requestorProfiles.getContactEmail());
		sgBmaDTO.setTelephone(requestorProfiles.getContactPhoneNumber());
		sgBmaDTO.setCountryCode(
				StringUtils.isBlank(requestorProfiles.getContryCode()) ? "1" : requestorProfiles.getContryCode());
		sgBmaDTO.setPhoneExt(StringUtils.isBlank(requestorProfiles.getContactPhoneExtension())
				? "5"
				: requestorProfiles.getContactPhoneExtension());
		sgBmaDTO.setPrefCorrespondenceLang(StringUtils.isBlank(requestorProfiles.getPreferredLanguage())
				? "ENGLISH"
				: requestorProfiles.getPreferredLanguage());
		sgBmaDTO.setDisplayInfo(requestorProfiles.getDisplayInfo());

		SgBmaClaimDTO sgBmaClaimDTO = new SgBmaClaimDTO();
		sgBmaClaimDTO.setOutOfBandMethodCode(
				StringUtils.isBlank(requestorProfiles.getMethodCode()) ? "EMAIL" : requestorProfiles.getMethodCode());
		sgBmaClaimDTO.setExpiryDateStamp(requestorProfiles.getExpiryDate() == null
				? ""
				: CommonConstants.dateFormatter.format(requestorProfiles.getExpiryDate()));

		sgBmaDTO.setClaimDTO(sgBmaClaimDTO);

		return sgBmaDTO;
	}

	public static ArrayList<SgBmaDTO> convertToDTOList(List<? extends RequestorProfiles> requestors) {
		// ArrayList<RequestorProfilesDTO> requstorsDTOs = new ArrayList<>();
		ArrayList<SgBmaDTO> sgBmaDTOS = new ArrayList<>();
		requestors.forEach(requestor -> {
			sgBmaDTOS.add(BaseService.convertToDTO(requestor));
		});
		return sgBmaDTOS;
	}

	public static ResponseEntity<?> getDTOListResponse(ArrayList<SgBmaDTO> sgBmaDTOS) {
		return new ResponseEntity<ArrayList<SgBmaDTO>>(sgBmaDTOS, HttpStatus.OK);
	}

	public static String formatNumber(Locale currentLocale, Long number) {

		NumberFormat numberFormatter;

		String formattedNumber;
		numberFormatter = NumberFormat.getNumberInstance(currentLocale);
		formattedNumber = numberFormatter.format(number);
		return formattedNumber;

	}

	public static Sort.Direction getSortDirection(String direction) {
		if (direction.equals("asc")) {
			return Sort.Direction.ASC;
		} else if (direction.equals("desc")) {
			return Sort.Direction.DESC;
		}

		return Sort.Direction.ASC;
	}

	public List<String> removeNullValues(List<String> list) {
		return list.stream().filter(val -> val != null).collect(Collectors.toList());
	}

	public boolean isValidDate(String dateStr) {
		DateFormat sdf = new SimpleDateFormat(CommonConstants.DEFAULT_DATE_FORMAT);
		sdf.setLenient(false);
		try {
			sdf.parse(dateStr);
		} catch (ParseException e) {
			return false;
		}
		return true;
	}

	public String trimDate(String dateStr) {

		SimpleDateFormat parser = new SimpleDateFormat(CommonConstants.DEFAULT_DATE_FORMAT);
		Date date = null;
		try {
			date = parser.parse(dateStr);
		} catch (ParseException e) {
		}
		SimpleDateFormat formatter = new SimpleDateFormat(CommonConstants.TRIM_DATE_FORMAT);
		String trimDate = formatter.format(date);
		return trimDate;

	}

}
