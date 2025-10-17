package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvProductAttributes;
import ca.gc.hc.sdp.api.repository.ICvProductAttributesRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvProductAttributesService extends BaseService implements ICvProductAttributesService {

	@Autowired
	private ICvProductAttributesRepository iCvProductAttributesRepository;

	@Override
	public Optional<CvProductAttributes> findById(final Long id) {
		return this.iCvProductAttributesRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductAttributes(Map<String, String> requestParams, String language) {

		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productSizeId = requestParams.get(CommonConstants.FIELD_PRODUCT_SIZE_ID);
		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String productQualityId = requestParams.get(CommonConstants.FIELD_PRODUCT_QUALITY_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);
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
		List<Long> manufacturerIdList = new ArrayList<>();
		if (manufacturerId != null) {
			String[] manufacturerIds = manufacturerId.split(",");
			for (String manufacturerIdItem : manufacturerIds) {
				manufacturerIdList.add(Long.valueOf(manufacturerIdItem));
			}
		}
		if (manufacturerId != null) {
			if (productQualityId != null) {
				if (productCategoryId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc(
											Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList,
											manufacturerIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersEng(
											Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList,
											manufacturerIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersFrc(
											Long.parseLong(productCategoryId), productQualityIdList,
											manufacturerIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersEng(
											Long.parseLong(productCategoryId), productQualityIdList,
											manufacturerIdList);
						}

					}

				} else {

					if (productTypeId != null) {

						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersFrc(
												Long.parseLong(productTypeId), productSizeIdList, productQualityIdList,
												manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersEng(
												Long.parseLong(productTypeId), productSizeIdList, productQualityIdList,
												manufacturerIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersFrc(
												Long.parseLong(productTypeId), productQualityIdList,
												manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersEng(
												Long.parseLong(productTypeId), productQualityIdList,
												manufacturerIdList);
							}

						}

					} else {
						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersFrc(
												productSizeIdList, productQualityIdList, manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersEng(
												productSizeIdList, productQualityIdList, manufacturerIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductQualitiesAndManufacturersFrc(
												productQualityIdList, manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductQualitiesAndManufacturersEng(
												productQualityIdList, manufacturerIdList);
							}

						}

					}

				}
			} else {
				if (productCategoryId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndManufacturersFrc(
											Long.parseLong(productCategoryId), productSizeIdList, manufacturerIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndManufacturersEng(
											Long.parseLong(productCategoryId), productSizeIdList, manufacturerIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndManufacturersFrc(
											Long.parseLong(productCategoryId), manufacturerIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndManufacturersEng(
											Long.parseLong(productCategoryId), manufacturerIdList);
						}

					}

				} else {

					if (productTypeId != null) {

						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndManufacturersFrc(
												Long.parseLong(productTypeId), productSizeIdList, manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndManufacturersEng(
												Long.parseLong(productTypeId), productSizeIdList, manufacturerIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndManufacturersFrc(
												Long.parseLong(productTypeId), manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndManufacturersEng(
												Long.parseLong(productTypeId), manufacturerIdList);
							}

						}

					} else {
						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndManufacturersFrc(productSizeIdList,
												manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndManufacturersEng(productSizeIdList,
												manufacturerIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByManufacturersFrc(manufacturerIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByManufacturersEng(manufacturerIdList);
							}

						}

					}

				}
			}
		} else {
			if (productQualityId != null) {
				if (productCategoryId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesFrc(
											Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesEng(
											Long.parseLong(productCategoryId), productSizeIdList, productQualityIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductQualitiesFrc(
											Long.parseLong(productCategoryId), productQualityIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductQualitiesEng(
											Long.parseLong(productCategoryId), productQualityIdList);
						}

					}

				} else {

					if (productTypeId != null) {

						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesFrc(
												Long.parseLong(productTypeId), productSizeIdList, productQualityIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesEng(
												Long.parseLong(productTypeId), productSizeIdList, productQualityIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductQualitiesFrc(
												Long.parseLong(productTypeId), productQualityIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductQualitiesEng(
												Long.parseLong(productTypeId), productQualityIdList);
							}

						}

					} else {
						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndProductQualitiesFrc(productSizeIdList,
												productQualityIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesAndProductQualitiesEng(productSizeIdList,
												productQualityIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductQualitiesFrc(productQualityIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductQualitiesEng(productQualityIdList);
							}

						}

					}

				}
			} else {
				if (productCategoryId != null) {

					if (productSizeId != null) {
						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesFrc(
											Long.parseLong(productCategoryId), productSizeIdList);
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryAndProductSizesEng(
											Long.parseLong(productCategoryId), productSizeIdList);
						}
					} else {

						if (CommonConstants.FRENCH.equals(language)) {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryFrc(Long.parseLong(productCategoryId));
						} else {
							return iCvProductAttributesRepository
									.findProductAttributesByProductCategoryEng(Long.parseLong(productCategoryId));
						}

					}

				} else {

					if (productTypeId != null) {

						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesFrc(
												Long.parseLong(productTypeId), productSizeIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeAndProductSizesEng(
												Long.parseLong(productTypeId), productSizeIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeFrc(Long.parseLong(productTypeId));
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductTypeEng(Long.parseLong(productTypeId));
							}

						}

					} else {
						if (productSizeId != null) {
							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesFrc(productSizeIdList);
							} else {
								return iCvProductAttributesRepository
										.findProductAttributesByProductSizesEng(productSizeIdList);
							}
						} else {

							if (CommonConstants.FRENCH.equals(language)) {
								return iCvProductAttributesRepository.findProductAttributesFrc();
							} else {
								return iCvProductAttributesRepository.findProductAttributesEng();
							}

						}

					}

				}
			}
		}

	}
}
