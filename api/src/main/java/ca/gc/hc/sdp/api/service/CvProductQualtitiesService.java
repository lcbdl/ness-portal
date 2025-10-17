package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvProductQualtities;
import ca.gc.hc.sdp.api.repository.ICvProductQualtitiesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

@Service
public class CvProductQualtitiesService extends BaseService implements ICvProductQualtitiesService {

	@Autowired
	private ICvProductQualtitiesRepository iCvProductQualtitiesRepository;

	@Override
	public Optional<CvProductQualtities> findById(final Long id) {
		return this.iCvProductQualtitiesRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductQualities(Map<String, String> requestParams, String language) {

		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productSizeId = requestParams.get(CommonConstants.FIELD_PRODUCT_SIZE_ID);
		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);

		System.out.println("category id: " + productCategoryId);
		System.out.println("type id: " + productTypeId);
		System.out.println("size id: " + productSizeId);
		System.out.println("manufacturer id: " + manufacturerId);

		List<Long> productSizeIdList = new ArrayList<>();
		if (productSizeId != null) {
			String[] productSizeIds = productSizeId.split(",");
			for (String productSizeIdItem : productSizeIds) {
				productSizeIdList.add(Long.valueOf(productSizeIdItem));
			}
		}

		if (manufacturerId != null && productCategoryId != null && productSizeId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategorySizesFrc(
							Long.parseLong(manufacturerId), Long.parseLong(productCategoryId), productSizeIdList)
					: iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategorySizesEng(
							Long.parseLong(manufacturerId), Long.parseLong(productCategoryId), productSizeIdList);
		}

		if (manufacturerId != null && productTypeId != null && productSizeId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeSizesFrc(
							Long.parseLong(manufacturerId), Long.parseLong(productTypeId), productSizeIdList)
					: iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeSizesEng(
							Long.parseLong(manufacturerId), Long.parseLong(productTypeId), productSizeIdList);
		}

		if (manufacturerId != null && productCategoryId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategoryFrc(
							Long.parseLong(manufacturerId), Long.parseLong(productCategoryId))
					: iCvProductQualtitiesRepository.findProductQualitiesByManufacturerCategoryEng(
							Long.parseLong(manufacturerId), Long.parseLong(productCategoryId));
		}

		if (manufacturerId != null && productTypeId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeFrc(
							Long.parseLong(manufacturerId), Long.parseLong(productTypeId))
					: iCvProductQualtitiesRepository.findProductQualitiesByManufacturerTypeEng(
							Long.parseLong(manufacturerId), Long.parseLong(productTypeId));
		}

		if (manufacturerId != null && productSizeId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository.findProductQualitiesByManufacturerSizesFrc(
							Long.parseLong(manufacturerId), productSizeIdList)
					: iCvProductQualtitiesRepository.findProductQualitiesByManufacturerSizesEng(
							Long.parseLong(manufacturerId), productSizeIdList);
		}

		if (manufacturerId != null) {
			return CommonConstants.FRENCH.equals(language)
					? iCvProductQualtitiesRepository
							.findProductQualitiesByManufacturerFrc(Long.parseLong(manufacturerId))
					: iCvProductQualtitiesRepository
							.findProductQualitiesByManufacturerEng(Long.parseLong(manufacturerId));
		}

		if (productCategoryId != null) {

			if (productSizeId != null) {
				if (CommonConstants.FRENCH.equals(language)) {
					return iCvProductQualtitiesRepository.findProductQualitiesByProductCategoryAndProductSizesFrc(
							Long.parseLong(productCategoryId), productSizeIdList);
				} else {
					return iCvProductQualtitiesRepository.findProductQualitiesByProductCategoryAndProductSizesEng(
							Long.parseLong(productCategoryId), productSizeIdList);
				}
			} else {

				if (CommonConstants.FRENCH.equals(language)) {
					return iCvProductQualtitiesRepository
							.findProductQualitiesByProductCategoryFrc(Long.parseLong(productCategoryId));
				} else {
					return iCvProductQualtitiesRepository
							.findProductQualitiesByProductCategoryEng(Long.parseLong(productCategoryId));
				}

			}
		} else {

			if (productTypeId != null) {

				if (productSizeId != null) {
					if (CommonConstants.FRENCH.equals(language)) {
						return iCvProductQualtitiesRepository.findProductQualitiesByProductTypeAndProductSizesFrc(
								Long.parseLong(productTypeId), productSizeIdList);
					} else {
						return iCvProductQualtitiesRepository.findProductQualitiesByProductTypeAndProductSizesEng(
								Long.parseLong(productTypeId), productSizeIdList);
					}
				} else {

					if (CommonConstants.FRENCH.equals(language)) {
						return iCvProductQualtitiesRepository
								.findProductQualitiesByProductTypeFrc(Long.parseLong(productTypeId));
					} else {
						return iCvProductQualtitiesRepository
								.findProductQualitiesByProductTypeEng(Long.parseLong(productTypeId));
					}

				}
			} else {
				if (productSizeId != null) {
					if (CommonConstants.FRENCH.equals(language)) {
						return iCvProductQualtitiesRepository.findProductQualitiesByProductSizesFrc(productSizeIdList);
					} else {
						return iCvProductQualtitiesRepository.findProductQualitiesByProductSizesEng(productSizeIdList);
					}
				} else {

					if (CommonConstants.FRENCH.equals(language)) {
						return iCvProductQualtitiesRepository.findProductQualitiesFrc();
					} else {
						return iCvProductQualtitiesRepository.findProductQualitiesEng();
					}
				}
			}
		}

	}
}
