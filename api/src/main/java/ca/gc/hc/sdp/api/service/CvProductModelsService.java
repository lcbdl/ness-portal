package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;

import javax.persistence.EntityManager;
import javax.persistence.Parameter;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvProductModels;
import ca.gc.hc.sdp.api.repository.ICvProductModelsRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

@Service
public class CvProductModelsService extends BaseService implements ICvProductModelsService {

	@Autowired
	private ICvProductModelsRepository iCvProductModelsRepository;

	/*
	 * @Autowired private SessionFactory sessionFactory;
	 */

	@PersistenceContext
	private EntityManager entityManger;

	@Override
	public Optional<CvProductModels> findById(final Long id) {
		return this.iCvProductModelsRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductModels(Map<String, String> requestParams, String language) {
		// SELECT distinct new map(t.productModelId as id, t.model as value) FROM
		// CvProductModels t, CvMasterListV m where t.productModelId =
		// m.cvProductModels.productModelId and m.cvProductsCategories.productCategoryId
		// = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds)
		// ORDER BY t.manufacturerNameEng ASC

		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productSizeId = requestParams.get(CommonConstants.FIELD_PRODUCT_SIZE_ID);
		String productQualityId = requestParams.get(CommonConstants.FIELD_PRODUCT_QUALITY_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);
		String productAttributeId = requestParams.get(CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID);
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

		List<Map<String, Object>> searchedLists = null;
		Map<String, Object> params = new HashMap<String, Object>();
		/*
		 * StringBuilder hql = new StringBuilder(
		 * "SELECT distinct new map(t.productModelId as id, t.model as value) FROM CvProductModels t, CvMasterListV m where t.productModelId = m.cvProductModels.productModelId"
		 * );
		 */
		StringBuilder hql = null;
		if (productAttributeId != null) {
			hql = new StringBuilder(
					"SELECT distinct new map(t.productModelId as id, t.model as value) FROM CvProductModels t join t.cvMasterListV m join m.cvProductAttributes k where 1 = 1");

		} else {
			hql = new StringBuilder(
					"SELECT distinct new map(t.productModelId as id, t.model as value) FROM CvProductModels t join t.cvMasterListV m where 1 = 1");

		}
		if (productTypeId != null) {
			hql.append(" and m.cvAssetTypes.assetTypeId = :assetTypeId");
			params.put("assetTypeId", productTypeId);
		}
		if (productCategoryId != null) {
			hql.append(" and m.cvProductsCategories.productCategoryId = :productCategoryId");
			params.put(CommonConstants.FIELD_PRODUCT_CATEGORY_ID, productCategoryId);
		}
		if (productSizeId != null) {
			hql.append(" and m.cvProductSizes.productSizeId IN (:productSizeId)");
			params.put(CommonConstants.FIELD_PRODUCT_SIZE_ID, productSizeIdList);
		}
		if (productQualityId != null) {
			hql.append(" and m.cvProductQualtities.productQualityId IN (:productQualityId)");
			params.put(CommonConstants.FIELD_PRODUCT_QUALITY_ID, productQualityIdList);
		}
		if (manufacturerId != null) {
			hql.append(" and m.cvManufacturers.manufacturerId IN (:manufacturerId)");
			params.put(CommonConstants.FIELD_MANUFACTURER_ID, manufacturerIdList);
		}
		if (productAttributeId != null) {
			hql.append(" and k.productAttributeId = :productAttributeId");
			params.put(CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID, productAttributeId);
		}
		Query query = entityManger.createQuery(hql.toString());
		// System.out.println(str);
		for (Parameter str : query.getParameters()) {
			if ("assetTypeId".equals(str.getName()) || CommonConstants.FIELD_PRODUCT_CATEGORY_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID.equals(str.getName())) {
				query.setParameter(str.getName(), Long.parseLong((String) params.get(str.getName())));
			} else if (CommonConstants.FIELD_PRODUCT_SIZE_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_QUALITY_ID.equals(str.getName())
					|| CommonConstants.FIELD_MANUFACTURER_ID.equals(str.getName())) {
				query.setParameter(str.getName(), params.get(str.getName()));
			}
		}
		// searchedLists = (List<Plot>) query.list();
		// System.out.println( searchedLists.size() );
		return (List<Map<String, Object>>) query.getResultList();

		// return null;
	}

}
