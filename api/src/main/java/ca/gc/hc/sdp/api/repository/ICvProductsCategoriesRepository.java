package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvProductsCategories;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;

public interface ICvProductsCategoriesRepository extends CrudRepository<CvProductsCategories, Long> {

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameEng as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId ORDER BY t.productCategoryNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesEng();

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameFrc as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId ORDER BY t.productCategoryNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesFrc();

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameEng as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and t.cvAssetTypes.assetTypeId = ?1 ORDER BY t.productCategoryNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByProductTypeEng(long assetTypeId);

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameFrc as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and t.cvAssetTypes.assetTypeId = ?1 ORDER BY t.productCategoryNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByProductTypeFrc(long assetTypeId);

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameEng as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.productCategoryNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByManufacturerEng(long manufacturerId);

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameFrc as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.productCategoryNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByManufacturerFrc(long manufacturerId);

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameEng as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and m.cvAssetTypes.assetTypeId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productCategoryNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByProductTypeAndManufacturerEng(long assetTypeId,
			long manufacturerId);

	@Query("SELECT distinct new map(t.productCategoryId as id, t.productCategoryNameFrc as value) FROM CvProductsCategories t, CvMasterListV m where t.productCategoryId = m.cvProductsCategories.productCategoryId and m.cvAssetTypes.assetTypeId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productCategoryNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductCategoriesByProductTypeAndManufacturerFrc(long assetTypeId,
			long manufacturerId);
}
