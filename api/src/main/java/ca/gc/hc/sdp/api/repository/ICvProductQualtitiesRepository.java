package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import ca.gc.hc.sdp.api.entity.CvProductQualtities;

public interface ICvProductQualtitiesRepository extends CrudRepository<CvProductQualtities, Long> {

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesEng();

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesFrc();

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductTypeAndProductSizesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductTypeAndProductSizesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductTypeEng(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductTypeFrc(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductCategoryAndProductSizesEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductCategoryAndProductSizesFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductCategoryEng(
			@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductCategoryFrc(
			@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductSizesEng(@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByProductSizesFrc(@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerCategorySizesEng(
			@Param("manufacturerId") Long manufacturerId, @Param("productCategoryId") Long productCategoryId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerCategorySizesFrc(
			@Param("manufacturerId") Long manufacturerId, @Param("productCategoryId") Long productCategoryId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvAssetTypes.assetTypeId = :productTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerTypeSizesEng(
			@Param("manufacturerId") Long manufacturerId, @Param("productTypeId") Long productTypeId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvAssetTypes.assetTypeId = :productTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerTypeSizesFrc(
			@Param("manufacturerId") Long manufacturerId, @Param("productTypeId") Long productTypeId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerCategoryEng(
			@Param("manufacturerId") Long manufacturerId, @Param("productCategoryId") Long productCategoryId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerCategoryFrc(
			@Param("manufacturerId") Long manufacturerId, @Param("productCategoryId") Long productCategoryId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvAssetTypes.assetTypeId = :productTypeId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerTypeEng(@Param("manufacturerId") Long manufacturerId,
			@Param("productTypeId") Long productTypeId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvAssetTypes.assetTypeId = :productTypeId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerTypeFrc(@Param("manufacturerId") Long manufacturerId,
			@Param("productTypeId") Long productTypeId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerSizesEng(@Param("manufacturerId") Long manufacturerId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerSizesFrc(@Param("manufacturerId") Long manufacturerId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameEng as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId ORDER BY t.productQualityNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerEng(@Param("manufacturerId") Long manufacturerId);

	@Query("SELECT distinct new map(t.productQualityId as id, t.productQualityNameFrc as value) FROM CvProductQualtities t, CvMasterListV m where t.productQualityId = m.cvProductQualtities.productQualityId and m.cvManufacturers.manufacturerId = :manufacturerId ORDER BY t.productQualityNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductQualitiesByManufacturerFrc(@Param("manufacturerId") Long manufacturerId);

}
