package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvTotalShippedV;
import ca.gc.hc.sdp.api.repository.ICvTotalShippedVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Example;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.domain.Sort.Order;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

@Service
public class CvTotalShippedVService implements ICvTotalShippedVService {

	@Autowired
	public ICvTotalShippedVRepository iCvTotalShippedVRepository;

	@Override
	public ArrayList<CvTotalShippedV> findAllTotalShippedByRequestorId(Long requestorId) {
		return (ArrayList<CvTotalShippedV>) iCvTotalShippedVRepository.findTotalShippedByRequestorId(requestorId);
	}

	@Override
	public Page<CvTotalShippedV> findAllTotalShippedByRequestorId(Long requestorId, int pageNo, int pageSize,
			Optional<String[]> sortBy, Map<String, String> requestParams, String language) {
		List<Order> orders = new ArrayList<Order>();

		if (sortBy.isPresent()) {
			String[] sortArray = sortBy.get();
			if (sortArray[0].contains(",")) {

				for (String sortOrder : sortArray) {
					String[] _sort = sortOrder.split(",");
					orders.add(getOrderForTotalShipped(_sort[0], _sort[1], language));
				}
			} else {
				orders.add(getOrderForTotalShipped(sortArray[0], sortArray[1], language));
			}

		} else {
			orders.add(new Order(Sort.Direction.DESC, CommonConstants.FIELD_BP));
		}

		Sort sortP = Sort.by(orders);

		Pageable pageable = PageRequest.of(pageNo, pageSize, sortP);
		CvTotalShippedV cvTotalShippedV = new CvTotalShippedV();

		cvTotalShippedV.setRequestorId(requestorId);
		String productType = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE);
		if (productType != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				cvTotalShippedV.setProductTypeFrc(productType);
			} else {
				cvTotalShippedV.setProductTypeEng(productType);
			}

		}

		Example<CvTotalShippedV> exCvTotalShippedV = Example.of(cvTotalShippedV);

		return iCvTotalShippedVRepository.findAll(exCvTotalShippedV, pageable);
	}

	private Order getOrderForTotalShipped(String field, String direction, String language) {
		Order order = null;
		if (CommonConstants.FIELD_PRODUCT_TYPE.equals(field)) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_FRC);
			} else {
				order = new Order(BaseService.getSortDirection(direction), CommonConstants.FIELD_PRODUCT_TYPE_ENG);
			}

		} else {
			order = new Order(BaseService.getSortDirection(direction), field);
		}
		return order;
	}

	@Override
	public TotalShippedFieldsDTO findDistinctProductTypeByRequestorId(Long requestorId, String language) {
		List<String> productShipped = new ArrayList<>();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			productShipped = iCvTotalShippedVRepository.findDistinctProductTypeFrcByRequestorId(requestorId);
		} else {
			productShipped = iCvTotalShippedVRepository.findDistinctProductTypeEngByRequestorId(requestorId);
		}
		return new TotalShippedFieldsDTO(productShipped);

	}

	@Override
	public ResponseEntity<?> getTotalShippedResponse(ArrayList<CvTotalShippedV> cvTotalShippedVS, String ftpDescription,
			String language) {
		TotalShippedDTO totalShippedDTO = convertEntityToTotalShippedDTO(cvTotalShippedVS, ftpDescription, language);
		PageResultDTO pageResultDTO = new PageResultDTO();
		pageResultDTO.setElement(totalShippedDTO);
		return new ResponseEntity<PageResultDTO>(pageResultDTO, HttpStatus.OK);
	}

	@Override
	public TotalShippedDTO convertEntityToTotalShippedDTO(ArrayList<CvTotalShippedV> cvTotalShippedVS,
			String ftpDescription, String language) {
		TotalShippedDTO totalShippedDTO = new TotalShippedDTO();
		totalShippedDTO.setTotalShippedTableDTOList(convertEntityToTotalShippedTableDTOs(cvTotalShippedVS, language));
		totalShippedDTO.setFtpDescription(ftpDescription);
		return totalShippedDTO;
	}

	@Override
	public ArrayList<TotalShippedTableDTO> convertEntityToTotalShippedTableDTOs(
			ArrayList<CvTotalShippedV> cvTotalShippedVS, String language) {
		ArrayList<TotalShippedTableDTO> totalShippedDTOS = new ArrayList<>();
		for (CvTotalShippedV cvTotalShippedV : cvTotalShippedVS) {
			TotalShippedTableDTO totalShippedDTO = new TotalShippedTableDTO();
			if (language == null) {
				language = CommonConstants.ENGLISH;
			}
			Locale locale = new Locale(language, "CA");
			if (cvTotalShippedV.getBp() != null) {
				totalShippedDTO.setBp(BaseService.formatNumber(locale, cvTotalShippedV.getBp()));
			}
			if (cvTotalShippedV.getRfa() != null) {
				totalShippedDTO.setRfa(BaseService.formatNumber(locale, cvTotalShippedV.getRfa()));
			}
			totalShippedDTO.setDonation(cvTotalShippedV.getDonation());
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				totalShippedDTO.setFptName(cvTotalShippedV.getRequestorFrc());
			} else {
				totalShippedDTO.setFptName(cvTotalShippedV.getRequestorEng());
			}
			ProductDTO productDTO = new ProductDTO();
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				productDTO.setProductType(cvTotalShippedV.getProductTypeFrc());
			} else {
				productDTO.setProductType(cvTotalShippedV.getProductTypeEng());
			}
			totalShippedDTO.setProductDTO(productDTO);
			totalShippedDTOS.add(totalShippedDTO);
		}
		return totalShippedDTOS;
	}

}
