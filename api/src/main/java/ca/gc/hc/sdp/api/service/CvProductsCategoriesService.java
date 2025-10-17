package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductsCategories;
import ca.gc.hc.sdp.api.repository.ICvProductsCategoriesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvProductsCategoriesService extends BaseService implements ICvProductsCategoriesService {

	@Autowired
	private ICvProductsCategoriesRepository iCvProductsCategoriesRepository;

	@Override
	public Optional<CvProductsCategories> findById(final Long id) {
		return this.iCvProductsCategoriesRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductCategories(Map<String, String> requestParams, String language) {
		// List<CvAssetTypes> cvAssetTypesList
		// =iCvMasterListVRepository.findProductTypesEng();
		// System.out.println(cvAssetTypesList.size());
		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);

		if (productTypeId != null && manufacturerId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductsCategoriesRepository.findProductCategoriesByProductTypeAndManufacturerFrc(
						Long.parseLong(productTypeId), Long.parseLong(manufacturerId));
			} else {
				return iCvProductsCategoriesRepository.findProductCategoriesByProductTypeAndManufacturerEng(
						Long.parseLong(productTypeId), Long.parseLong(manufacturerId));
			}
		} else if (productTypeId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductsCategoriesRepository
						.findProductCategoriesByProductTypeFrc(Long.parseLong(productTypeId));
			} else {
				return iCvProductsCategoriesRepository
						.findProductCategoriesByProductTypeEng(Long.parseLong(productTypeId));
			}
		} else if (manufacturerId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvProductsCategoriesRepository
						.findProductCategoriesByManufacturerFrc(Long.parseLong(manufacturerId));
			} else {
				return iCvProductsCategoriesRepository
						.findProductCategoriesByManufacturerEng(Long.parseLong(manufacturerId));
			}
		}
		if (CommonConstants.FRENCH.equals(language)) {
			return iCvProductsCategoriesRepository.findProductCategoriesFrc();
		} else {
			return iCvProductsCategoriesRepository.findProductCategoriesEng();
		}
	}
}
