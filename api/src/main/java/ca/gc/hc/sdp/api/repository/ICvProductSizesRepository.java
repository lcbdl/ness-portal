package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;

import ca.gc.hc.sdp.api.entity.CvProductSizes;

public interface ICvProductSizesRepository extends CrudRepository<CvProductSizes, Long> {

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesEng();

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesFrc();

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvProductsCategories.productCategoryId = ?1 ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductCategoryEng(long productCategoryId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvProductsCategories.productCategoryId = ?1 ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductCategoryFrc(long productCategoryId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvAssetTypes.assetTypeId = ?1 ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductTypeEng(long assetTypeId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvAssetTypes.assetTypeId = ?1 ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductTypeFrc(long assetTypeId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByManufacturerEng(long manufacturerId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByManufacturerFrc(long manufacturerId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvAssetTypes.assetTypeId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductTypeAndManufacturerEng(long assetTypeId, long manufacturerId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvAssetTypes.assetTypeId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductTypeAndManufacturerFrc(long assetTypeId, long manufacturerId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeEng as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvProductsCategories.productCategoryId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productSizeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductCategoryAndManufacturerEng(long productCategoryId,
			long manufacturerId);

	@Query("SELECT distinct new map(t.productSizeId as id, t.productSizeFrc as value) FROM CvProductSizes t, CvMasterListV m where t.productSizeId = m.cvProductSizes.productSizeId and m.cvProductsCategories.productCategoryId = ?1 and m.cvManufacturers.manufacturerId = ?2 ORDER BY t.productSizeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductSizesByProductCategoryAndManufacturerFrc(long productCategoryId,
			long manufacturerId);
}
