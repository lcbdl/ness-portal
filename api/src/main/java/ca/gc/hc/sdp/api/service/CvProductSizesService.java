package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductSizes;
import ca.gc.hc.sdp.api.repository.ICvProductSizesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvProductSizesService extends BaseService implements ICvProductSizesService {

	@Autowired
	private ICvProductSizesRepository iCvProductSizesRepository;

	@Override
	public Optional<CvProductSizes> findById(final Long id) {
		return this.iCvProductSizesRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductSizes(Map<String, String> requestParams, String language) {

		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);

		if (manufacturerId != null) {
			if (productCategoryId == null && productTypeId == null) {
				return CommonConstants.FRENCH.equals(language)
						? iCvProductSizesRepository.findProductSizesByManufacturerFrc(Long.parseLong(manufacturerId))
						: iCvProductSizesRepository.findProductSizesByManufacturerEng(Long.parseLong(manufacturerId));
			} else if (productTypeId != null) {
				return CommonConstants.FRENCH.equals(language)
						? iCvProductSizesRepository.findProductSizesByProductTypeAndManufacturerFrc(
								Long.parseLong(productTypeId), Long.parseLong(manufacturerId))
						: iCvProductSizesRepository.findProductSizesByProductTypeAndManufacturerEng(
								Long.parseLong(productTypeId), Long.parseLong(manufacturerId));
			} else if (productCategoryId != null) {
				return CommonConstants.FRENCH.equals(language)
						? iCvProductSizesRepository.findProductSizesByProductCategoryAndManufacturerFrc(
								Long.parseLong(productCategoryId), Long.parseLong(manufacturerId))
						: iCvProductSizesRepository.findProductSizesByProductCategoryAndManufacturerEng(
								Long.parseLong(productCategoryId), Long.parseLong(manufacturerId));
			}
		}

		if (productCategoryId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductSizesRepository
						.findProductSizesByProductCategoryFrc(Long.parseLong(productCategoryId));
			} else {
				return iCvProductSizesRepository
						.findProductSizesByProductCategoryEng(Long.parseLong(productCategoryId));
			}
		} else if (productTypeId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductSizesRepository.findProductSizesByProductTypeFrc(Long.parseLong(productTypeId));
			} else {
				return iCvProductSizesRepository.findProductSizesByProductTypeEng(Long.parseLong(productTypeId));
			}
		} else {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductSizesRepository.findProductSizesFrc();
			} else {
				return iCvProductSizesRepository.findProductSizesEng();
			}
		}

	}
}
