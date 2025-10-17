package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;
import org.springframework.data.repository.query.Param;

import ca.gc.hc.sdp.api.entity.CvProductAttributes;

public interface ICvProductAttributesRepository extends CrudRepository<CvProductAttributes, Long> {

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesEng();

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesFrc();

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeEng(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeFrc(@Param("assetTypeId") long assetTypeId);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryEng(
			@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryFrc(
			@Param("productCategoryId") long productCategoryId);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesEng(
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesFrc(
			@Param("productSizeIds") List<Long> productSizeIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductQualitiesEng(
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductQualitiesFrc(
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndProductQualitiesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndProductQualitiesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductQualitiesEng(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductQualitiesFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductQualitiesEng(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductQualitiesFrc(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndProductQualitiesEng(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndProductQualitiesFrc(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByManufacturersEng(
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByManufacturersFrc(
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndManufacturersEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndManufacturersFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndManufacturersEng(
			@Param("assetTypeId") long assetTypeId, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndManufacturersFrc(
			@Param("assetTypeId") long assetTypeId, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndManufacturersEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndManufacturersFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndManufacturersEng(
			@Param("productCategoryId") long productCategoryId, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndManufacturersFrc(
			@Param("productCategoryId") long productCategoryId, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndManufacturersEng(
			@Param("productSizeIds") List<Long> productSizeIds, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndManufacturersFrc(
			@Param("productSizeIds") List<Long> productSizeIds, @Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductQualitiesAndManufacturersEng(
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductQualitiesAndManufacturersFrc(
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersEng(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductQualitiesAndManufacturersEng(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvAssetTypes.assetTypeId = :assetTypeId and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductTypeAndProductQualitiesAndManufacturersFrc(
			@Param("assetTypeId") long assetTypeId, @Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersEng(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc(
			@Param("productCategoryId") long productCategoryId, @Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersEng(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductsCategories.productCategoryId = :productCategoryId and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersFrc(
			@Param("productCategoryId") long productCategoryId,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attribute as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attribute ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndProductQualitiesAndManufacturersEng(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

	@Query("SELECT distinct new map(t.productAttributeId as id, t.attributeFrc as value) FROM CvProductAttributes t join t.cvMasterListVs m where m.cvProductSizes.productSizeId IN (:productSizeIds) and m.cvProductQualtities.productQualityId IN (:productQualityIds) and m.cvManufacturers.manufacturerId IN (:manufacturerIds) ORDER BY t.attributeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductAttributesByProductSizesAndProductQualitiesAndManufacturersFrc(
			@Param("productSizeIds") List<Long> productSizeIds,
			@Param("productQualityIds") List<Long> productQualityIds,
			@Param("manufacturerIds") List<Long> manufacturerIds);

}
