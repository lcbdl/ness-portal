package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvManufacturers;
import ca.gc.hc.sdp.api.repository.ICvManufacturersRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvManufacturersService extends BaseService implements ICvManufacturersService {

	@Autowired
	public ICvManufacturersRepository iCvManufacturersRepository;

	@Override
	public Optional<CvManufacturers> findById(final Long id) {
		return this.iCvManufacturersRepository.findById(id);
	}
	@Override
	public List<Map<String, Object>> findManufacturers(Map<String, String> requestParams, String language) {

		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productSizeId = requestParams.get(CommonConstants.FIELD_PRODUCT_SIZE_ID);
		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String productQualityId = requestParams.get(CommonConstants.FIELD_PRODUCT_QUALITY_ID);
		List<Long> productSizeIdList = new ArrayList<>();
		if (productSizeId != null) {
			String[] productSizeIds = productSizeId.split(",");
			for (String productSizeIdItem : productSizeIds) {
				productSizeIdList.add(Long.valueOf(productSizeIdItem));
			}
		}
		List<Long> productQualityIdList = new ArrayList<>();
		if (productQualityId != null) {
			String[] productQualityIds = productQualityId.split(",");
			for (String productQualityIdItem : productQualityIds) {
				productQualityIdList.add(Long.valueOf(productQualityIdItem));
			}
		}
		if (productQualityId != null) {
			if (productCategoryId != null) {

				if (productSizeId != null) {
					if (CommonConstants.FRENCH.equals(language)) {
						return iCvManufacturersRepository
								.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc(
										Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList);
					} else {
						return iCvManufacturersRepository
								.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng(
										Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList);
					}
				} else {

					if (CommonConstants.FRENCH.equals(language)) {
						return iCvManufacturersRepository.findManufacturersByProductCategoryAndProductQualitiesFrc(
								Long.parseLong(productCategoryId), productQualityIdList);
					} else {
						return iCvManufacturersRepository.findManufacturersByProductCategoryAndProductQualitiesEng(
								Long.parseLong(productCategoryId), productQualityIdList);
					}

				}

			} else {

				if (productTypeId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository
									.findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc(
											Long.parseLong(productTypeId), productSizeIdList, productQualityIdList);
						} else {
							return iCvManufacturersRepository
									.findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng(
											Long.parseLong(productTypeId), productSizeIdList, productQualityIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository.findManufacturersByProductTypeAndProductQualitiesFrc(
									Long.parseLong(productTypeId), productQualityIdList);
						} else {
							return iCvManufacturersRepository.findManufacturersByProductTypeAndProductQualitiesEng(
									Long.parseLong(productTypeId), productQualityIdList);
						}

					}

				} else {
					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository.findManufacturersByProductSizesAndProductQualitiesFrc(
									productSizeIdList, productQualityIdList);
						} else {
							return iCvManufacturersRepository.findManufacturersByProductSizesAndProductQualitiesEng(
									productSizeIdList, productQualityIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository
									.findManufacturersByProductQualitiesFrc(productQualityIdList);
						} else {
							return iCvManufacturersRepository
									.findManufacturersByProductQualitiesEng(productQualityIdList);
						}

					}

				}

			}
		} else {
			if (productCategoryId != null) {

				if (productSizeId != null) {
					if (CommonConstants.FRENCH.equals(language)) {
						return iCvManufacturersRepository.findManufacturersByProductCategoryAndProductSizesFrc(
								Long.parseLong(productCategoryId), productSizeIdList);
					} else {
						return iCvManufacturersRepository.findManufacturersByProductCategoryAndProductSizesEng(
								Long.parseLong(productCategoryId), productSizeIdList);
					}
				} else {

					if (CommonConstants.FRENCH.equals(language)) {
						return iCvManufacturersRepository
								.findManufacturersByProductCategoryFrc(Long.parseLong(productCategoryId));
					} else {
						return iCvManufacturersRepository
								.findManufacturersByProductCategoryEng(Long.parseLong(productCategoryId));
					}

				}

			} else {

				if (productTypeId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesFrc(
									Long.parseLong(productTypeId), productSizeIdList);
						} else {
							return iCvManufacturersRepository.findManufacturersByProductTypeAndProductSizesEng(
									Long.parseLong(productTypeId), productSizeIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository
									.findManufacturersByProductTypeFrc(Long.parseLong(productTypeId));
						} else {
							return iCvManufacturersRepository
									.findManufacturersByProductTypeEng(Long.parseLong(productTypeId));
						}

					}

				} else {
					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository.findManufacturersByProductSizesFrc(productSizeIdList);
						} else {
							return iCvManufacturersRepository.findManufacturersByProductSizesEng(productSizeIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvManufacturersRepository.findManufacturersFrc();
						} else {
							return iCvManufacturersRepository.findManufacturersEng();
						}

					}

				}

			}
		}

	}
}
