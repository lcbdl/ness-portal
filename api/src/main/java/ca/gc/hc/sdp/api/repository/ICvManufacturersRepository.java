package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import ca.gc.hc.sdp.api.entity.CvManufacturers;

public interface ICvManufacturersRepository extends CrudRepository<CvManufacturers, Long> {

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersEng();

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersFrc();

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductSizesEng(@Param("assetTypeId") long assetTypeId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductSizesFrc(@Param("assetTypeId") long assetTypeId,
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeEng(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeFrc(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductSizesEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductSizesFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryEng(@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryFrc(@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductSizesEng(@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductSizesFrc(@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductQualitiesEng(
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductQualitiesFrc(
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductQualitiesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductTypeAndProductQualitiesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductQualitiesEng(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductCategoryAndProductQualitiesFrc(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameEng as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductSizesAndProductQualitiesEng(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.manufacturerId as id, t.manufacturerNameFrc as value) FROM CvManufacturers t, CvMasterListV m where t.manufacturerId = m.cvManufacturers.manufacturerId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.manufacturerNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findManufacturersByProductSizesAndProductQualitiesFrc(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

}
