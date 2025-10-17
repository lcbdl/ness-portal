package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestStatuses;
import ca.gc.hc.sdp.api.repository.ICvStopShipmentRequestDetailsRepository;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;
import org.springframework.util.StringUtils;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestDetails;
import ca.gc.hc.sdp.api.entity.CvStopShipmentRequestHeaders;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.RequestDetailsDTO;
import ca.gc.hc.sdp.common.dtos.StopShipmentRequestDTO;

@Service
public class CvStopshipRequestDetailsService extends BaseService implements ICvStopshipRequestDetailsService {

	protected static final Logger logger = LoggerFactory.getLogger(CvStopshipRequestDetailsService.class);

	@Autowired
	private CvProductsCategoriesService cvProductsCategoriesService;

	@Autowired
	private CvAssetTypesService cvAssetTypesService;

	@Autowired
	private CvManufacturersService cvManufacturersService;

	@Autowired
	private CvProductAttributesService cvProductAttributesService;

	@Autowired
	private CvProductModelsService cvProductModelsService;

	@Autowired
	private CvProductQualtitiesService cvProductQualtitiesService;

	@Autowired
	private CvProductSizesService cvProductSizesService;

	@Autowired
	private CvStopshipRequestStatusesService cvStopshipRequestStatusesService;

	@Autowired
	private ICvStopShipmentRequestDetailsRepository iCvStopShipmentRequestDetailsRepository;

	@Override
	public List<CvStopshipRequestDetails> convertDTOtoRequestDetailsEntityList(
			final RequestDetailsDTO requestDetailsDTO) {

		final List<CvStopshipRequestDetails> cvStopshipRequestDetailsList = new ArrayList<>();
		// Since RequestDetailsDTO contains multi-records, we have to parse the
		// RequestDetailsDTO into several SinglarSizeQualityAttributeRequestDetailsDTO
		// before we convert it to cvStopshipRequestDetails.
		final List<String> attributes = requestDetailsDTO.getProductAttributeId();
		final List<String> sizes = requestDetailsDTO.getProductSizeId();
		final List<String> qualities = requestDetailsDTO.getProductQualityId();
		final List<List<String>> lists = new ArrayList<List<String>>();
		lists.add(attributes);
		lists.add(sizes);
		lists.add(qualities);
		final Set<List<String>> combs = getCombinations(lists);

		for (final List<String> list : combs) {
			CvStopshipRequestDetails cvStopshipRequestDetails = new CvStopshipRequestDetails();
			cvStopshipRequestDetails = this.populatePartOfCvStopshipRequestDetails(requestDetailsDTO,
					cvStopshipRequestDetails);
			if (cvStopshipRequestDetails != null) {
				final var cvProductAttribute = this.cvProductAttributesService.findById(Long.parseLong(list.get(0)));
				if (cvProductAttribute.isPresent()) {
					cvStopshipRequestDetails.setCvProductAttributes(cvProductAttribute.get());
				} else {
					logger.error(this.getClass().getName() + "::cvProductAttributesService\n"
							+ "        .findById: Unable to get cvProductAttributes for id: " + list.get(0));
					return null;
				}

				final var cvProducSizes = this.cvProductSizesService.findById(Long.parseLong(list.get(1)));
				if (cvProducSizes.isPresent()) {
					cvStopshipRequestDetails.setCvProductSizes(cvProducSizes.get());
				} else {
					logger.error(this.getClass().getName() + "::cvProductSizesService\n"
							+ "        .findById: Unable to get cvProductSizes for id: " + list.get(1));
					return null;
				}

				final var cvProductQuality = this.cvProductQualtitiesService.findById(Long.parseLong(list.get(2)));
				if (cvProductQuality.isPresent()) {
					cvStopshipRequestDetails.setCvProductQualtities(cvProductQuality.get());
				} else {
					logger.error(this.getClass().getName() + "::cvProductQualtitiesService\n"
							+ "        .findById: Unable to get cvProductQualtities for id: " + list.get(2));
					return null;
				}

			} else {
				return null;
			}
			cvStopshipRequestDetailsList.add(cvStopshipRequestDetails);

		}

		return cvStopshipRequestDetailsList;
	}

	@Override
	public ArrayList<StopShipmentRequestDTO> convertEntityToStopShipmentRequestDTOs(
			final CvStopShipmentRequestHeaders cvStopShipmentRequestHeaders, final String language) {
		final ArrayList<StopShipmentRequestDTO> stopShipmentRequestDTOS = new ArrayList<>();
		for (final CvStopshipRequestDetails cvStopshipRequestDetails : cvStopShipmentRequestHeaders
				.getCvStopshipRequestDetails()) {
			final StopShipmentRequestDTO stopShipmentRequestDTO = new StopShipmentRequestDTO();
			stopShipmentRequestDTO
					.setRequestHeaderId(String.valueOf(cvStopShipmentRequestHeaders.getRequestHeaderId()));
			stopShipmentRequestDTO.setRequestHeaderNumber(cvStopShipmentRequestHeaders.getRequestHeaderNumber());
			if (cvStopShipmentRequestHeaders.getCvRequestorProfiles() != null) {
				stopShipmentRequestDTO.setRequestorProfileId(
						String.valueOf(cvStopShipmentRequestHeaders.getCvRequestorProfiles().getRequestorProfileId()));
			}
			if (cvStopShipmentRequestHeaders.getCvRequestors() != null) {
				stopShipmentRequestDTO.setRequestorId(
						String.valueOf(cvStopShipmentRequestHeaders.getCvRequestors().getRequestorId()));
			}
			populateStopShipmentRequestDTO(stopShipmentRequestDTO, cvStopshipRequestDetails, language);

			stopShipmentRequestDTOS.add(stopShipmentRequestDTO);
		}
		return stopShipmentRequestDTOS;
	}

	@Override
	public ArrayList<CvStopshipRequestDetails> findAllRequestsForUser(final Long userProfileId) {
		return this.iCvStopShipmentRequestDetailsRepository.findAllRequestsForUser(userProfileId);

	}

	@Override
	public ArrayList<CvStopshipRequestDetails> findAllRequestsForUserandStatus(final Long userProfileId,
			final Long statusId) {
		final ArrayList<CvStopshipRequestDetails> cvStopshipRequestDetails = this.findAllRequestsForUser(userProfileId);
		final ArrayList<CvStopshipRequestDetails> cvStopshipRequestDetailsHasStatusList = new ArrayList<>();
		if (cvStopshipRequestDetails != null) {
			for (final CvStopshipRequestDetails cvStopshipRequestDetails1 : cvStopshipRequestDetails) {
				if (cvStopshipRequestDetails1.getStatuses().size() > 0) {
					final CvStopshipRequestStatuses status = Collections.max(cvStopshipRequestDetails1.getStatuses(),
							Comparator.comparing(CvStopshipRequestStatuses::getLastUpdateDate));
					if (status.getRequestStatusId() == statusId) {
						cvStopshipRequestDetailsHasStatusList.add(cvStopshipRequestDetails1);
					}
				}

			}
		}
		return cvStopshipRequestDetailsHasStatusList;
	}

	@Override
	public ArrayList<StopShipmentRequestDTO> convertEntityToStopShipmentRequestDTOs(
			final List<CvStopshipRequestDetails> cvStopshipRequestDetailsList, final Long requestorProfileId,
			final String language) {
		final ArrayList<StopShipmentRequestDTO> stopShipmentRequestDTOS = new ArrayList<>();
		for (final CvStopshipRequestDetails cvStopshipRequestDetails : cvStopshipRequestDetailsList) {
			final StopShipmentRequestDTO stopShipmentRequestDTO = new StopShipmentRequestDTO();
			stopShipmentRequestDTO.setRequestorProfileId(String.valueOf(requestorProfileId));
			populateStopShipmentRequestDTO(stopShipmentRequestDTO, cvStopshipRequestDetails, language);
			stopShipmentRequestDTOS.add(stopShipmentRequestDTO);
		}
		return stopShipmentRequestDTOS;
	}

	public static void populateStopShipmentRequestDTO(final StopShipmentRequestDTO stopShipmentRequestDTO,
			final CvStopshipRequestDetails cvStopshipRequestDetails, final String language) {
		stopShipmentRequestDTO.setRequestDetailId(String.valueOf(cvStopshipRequestDetails.getRequestDetailId()));
		if (cvStopshipRequestDetails.getCvProductAttributes() != null) {
			stopShipmentRequestDTO.setAttribute(cvStopshipRequestDetails.getCvProductAttributes().getAttribute());
		}
		if (cvStopshipRequestDetails.getCvManufacturers() != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipmentRequestDTO
						.setManufacturer(cvStopshipRequestDetails.getCvManufacturers().getManufacturerNameFrc());
			} else {
				stopShipmentRequestDTO
						.setManufacturer(cvStopshipRequestDetails.getCvManufacturers().getManufacturerNameEng());
			}
		}

		if (cvStopshipRequestDetails.getCvProductModels() != null) {
			stopShipmentRequestDTO.setModelNumber(cvStopshipRequestDetails.getCvProductModels().getModel());
		}
		if (cvStopshipRequestDetails.getCvProductsCategories() != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipmentRequestDTO.setProductCategory(
						cvStopshipRequestDetails.getCvProductsCategories().getProductCategoryNameFrc());
			} else {
				stopShipmentRequestDTO.setProductCategory(
						cvStopshipRequestDetails.getCvProductsCategories().getProductCategoryNameEng());
			}
		}
		if (cvStopshipRequestDetails.getCvAssetTypes() != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipmentRequestDTO.setProductType(cvStopshipRequestDetails.getCvAssetTypes().getAssetTypeFrc());
			} else {
				stopShipmentRequestDTO.setProductType(cvStopshipRequestDetails.getCvAssetTypes().getAssetTypeEng());
			}
		}
		if (cvStopshipRequestDetails.getCvProductQualtities() != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipmentRequestDTO
						.setQuality(cvStopshipRequestDetails.getCvProductQualtities().getProductQualityNameFrc());
			} else {
				stopShipmentRequestDTO
						.setQuality(cvStopshipRequestDetails.getCvProductQualtities().getProductQualityNameEng());
			}
		}
		if (cvStopshipRequestDetails.getCvProductSizes() != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				stopShipmentRequestDTO.setSize(cvStopshipRequestDetails.getCvProductSizes().getProductSizeFrc());
			} else {
				stopShipmentRequestDTO.setSize(cvStopshipRequestDetails.getCvProductSizes().getProductSizeEng());
			}
		}
		if (cvStopshipRequestDetails.getStatuses() != null) {
			final CvStopshipRequestStatuses status = Collections.max(cvStopshipRequestDetails.getStatuses(),
					Comparator.comparing(CvStopshipRequestStatuses::getLastUpdateDate));
			stopShipmentRequestDTO.setStatusId(String.valueOf(status.getRequestStatusId()));

			// if (language != null && language.equals(CommonConstants.FRENCH)) {
			// stopShipmentRequestDTO.setStatus(
			// cvStopshipRequestDetails.getCvStopshipRequestStatuses().getRequestStatusFrc());
			// } else {
			// stopShipmentRequestDTO.setStatus(
			// cvStopshipRequestDetails.getCvStopshipRequestStatuses().getRequestStatusEng());
			// }
		}
	}

	public CvStopshipRequestDetails populatePartOfCvStopshipRequestDetails(final RequestDetailsDTO requestDetailsDTO,
			final CvStopshipRequestDetails cvStopshipRequestDetails) {
		if (!StringUtils.isEmpty(requestDetailsDTO.getProductCategoryId())) {
			final var cvProductsCategories = this.cvProductsCategoriesService
					.findById(Long.parseLong(requestDetailsDTO.getProductCategoryId()));
			if (cvProductsCategories.isPresent()) {
				cvStopshipRequestDetails.setCvProductsCategories(cvProductsCategories.get());
			} else {
				logger.error(this.getClass().getName() + "::cvProductsCategoriesService\n"
						+ "        .findById: Unable to get cvProductsCategories for id: "
						+ requestDetailsDTO.getProductCategoryId());
				return null;
			}
		}

		if (!StringUtils.isEmpty(requestDetailsDTO.getAssetTypeId())) {
			final var cvAssetType = this.cvAssetTypesService
					.findById(Long.parseLong(requestDetailsDTO.getAssetTypeId()));
			if (cvAssetType.isPresent()) {
				cvStopshipRequestDetails.setCvAssetTypes(cvAssetType.get());
			} else {
				logger.error(this.getClass().getName() + "::cvAssetTypesService\n"
						+ "        .findById: Unable to get cvAssetTypes for id: "
						+ requestDetailsDTO.getAssetTypeId());
				return null;
			}
		}
		if (!StringUtils.isEmpty(requestDetailsDTO.getManufacturerId())) {
			final var cvManufacturer = this.cvManufacturersService
					.findById(Long.parseLong(requestDetailsDTO.getManufacturerId()));
			if (cvManufacturer.isPresent()) {
				cvStopshipRequestDetails.setCvManufacturers(cvManufacturer.get());
			} else {
				logger.error(this.getClass().getName() + "::cvManufacturersService\n"
						+ "        .findById: Unable to get cvManufacturers for id: "
						+ requestDetailsDTO.getManufacturerId());
				return null;
			}
		}
		if (!StringUtils.isEmpty(requestDetailsDTO.getProductModelId())) {
			final var cvProductModels = this.cvProductModelsService
					.findById(Long.parseLong(requestDetailsDTO.getProductModelId()));
			if (cvProductModels.isPresent()) {
				cvStopshipRequestDetails.setCvProductModels(cvProductModels.get());
			} else {
				logger.error(this.getClass().getName() + "::cvProductModelsService\n"
						+ "        .findById: Unable to get cvProductModels for id: "
						+ requestDetailsDTO.getProductModelId());
				return null;
			}
		}
		if (!StringUtils.isEmpty(requestDetailsDTO.getStatusId())) {
			final var cvRequestStatus = this.cvStopshipRequestStatusesService
					.findById(Long.parseLong(requestDetailsDTO.getStatusId()));
			if (cvRequestStatus.isPresent()) {
				cvStopshipRequestDetails.getStatuses().add(cvRequestStatus.get());
			} else {
				logger.error(this.getClass().getName() + "::cvProductSizesService\n"
						+ "        .findById: Unable to get cvProductSizes for id: "
						+ requestDetailsDTO.getProductSizeId());
				return null;
			}
		}
		return cvStopshipRequestDetails;
	}

	public ResponseEntity<?> getRequestorDetailsResponse(
			final ArrayList<CvStopshipRequestDetails> cvStopshipRequestDetailsList, final Long requestorProfileId,
			final String language) {

		return new ResponseEntity<ArrayList<StopShipmentRequestDTO>>(
				this.convertEntityToStopShipmentRequestDTOs(cvStopshipRequestDetailsList, requestorProfileId, language),
				HttpStatus.OK);
	}

	public static <T> Set<List<T>> getCombinations(final List<List<T>> lists) {
		Set<List<T>> combinations = new HashSet<List<T>>();
		Set<List<T>> newCombinations;

		int index = 0;

		// extract each of the integers in the first list
		// and add each to ints as a new list
		for (final T i : lists.get(0)) {
			final List<T> newList = new ArrayList<T>();
			newList.add(i);
			combinations.add(newList);
		}
		index++;
		while (index < lists.size()) {
			final List<T> nextList = lists.get(index);
			newCombinations = new HashSet<List<T>>();
			for (final List<T> first : combinations) {
				for (final T second : nextList) {
					final List<T> newList = new ArrayList<T>();
					newList.addAll(first);
					newList.add(second);
					newCombinations.add(newList);
				}
			}
			combinations = newCombinations;

			index++;
		}

		return combinations;
	}
}
