package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.constants.ApiConstants;
import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.api.projection.ICvProductShipmentsFields;
import java.util.Date;
import java.util.List;
import javax.persistence.QueryHint;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.query.Param;

public interface ICvProductShipmentsRepository
		extends
			JpaRepository<CvProductShipmentsV, Long>,
			JpaSpecificationExecutor<CvProductShipmentsV> {
	@Query("SELECT p FROM CvProductShipmentsV p WHERE " + "(:requestorId IS NULL OR p.ptOgdId = :requestorId) "
			+ "AND p.shippedDate BETWEEN :startDate AND :endDate "
			+ "AND (:productType IS NULL OR LOWER(p.productTypeEng) = LOWER(:productType)) "
			+ "AND (:productCategory IS NULL OR LOWER(p.productCategoryEng) = LOWER(:productCategory)) "
			+ "AND (:supplier IS NULL OR LOWER(p.supplierEng) = LOWER(:supplier)) "
			+ "AND (:size IS NULL OR LOWER(p.sizeEng) = LOWER(:size)) "
			+ "AND (:quality IS NULL OR LOWER(p.qualityEng) = LOWER(:quality)) "
			+ "AND (:searchBy IS NULL OR LOWER(p.searchStringEng) LIKE LOWER(CONCAT('%', :searchBy, '%')))")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvProductShipmentsV> filterBetween(@Param("requestorId") Long requestorId, @Param("startDate") Date startDate,
			@Param("endDate") Date endDate, @Param("productType") String productType,
			@Param("productCategory") String productCategory, @Param("supplier") String supplier,
			@Param("size") String size, @Param("quality") String quality, @Param("searchBy") String searchBy);

	@Query("SELECT p FROM CvProductShipmentsV p WHERE " + "(:requestorId IS NULL OR p.ptOgdId = :requestorId) "
			+ "AND p.shippedDate >= :startDate "
			+ "AND (:productType IS NULL OR p.productTypeEng = :productType OR :productType IS NULL) "
			+ "AND (:productCategory IS NULL OR p.productCategoryEng = :productCategory OR :productCategory IS NULL) "
			+ "AND (:supplier IS NULL OR p.supplierEng = :supplier OR :supplier IS NULL) "
			+ "AND (:size IS NULL OR p.sizeEng = :size OR :size IS NULL) "
			+ "AND (:quality IS NULL OR p.qualityEng = :quality OR :quality IS NULL) "
			+ "AND (:searchBy IS NULL OR LOWER(p.searchStringEng) LIKE LOWER(CONCAT('%', :searchBy, '%')))")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvProductShipmentsV> filterAfterStart(@Param("requestorId") Long requestorId,
			@Param("startDate") Date startDate, @Param("productType") String productType,
			@Param("productCategory") String productCategory, @Param("supplier") String supplier,
			@Param("size") String size, @Param("quality") String quality, @Param("searchBy") String searchBy);

	@Query("SELECT p FROM CvProductShipmentsV p WHERE " + "(:requestorId IS NULL OR p.ptOgdId = :requestorId) "
			+ "AND p.shippedDate <= :endDate "
			+ "AND (:productType IS NULL OR (:englishQuery = true AND p.productTypeEng = :productType) OR (:englishQuery = false AND p.productTypeFrc = :productType) OR :productType IS NULL) "
			+ "AND (:productCategory IS NULL OR (:englishQuery = true AND p.productCategoryEng = :productCategory) OR (:englishQuery = false AND p.productCategoryFrc = :productCategory) OR :productCategory IS NULL) "
			+ "AND (:supplier IS NULL OR (:englishQuery = true AND p.supplierEng = :supplier) OR (:englishQuery = false AND p.supplierFrc = :supplier) OR :supplier IS NULL) "
			+ "AND (:size IS NULL OR (:englishQuery = true AND p.sizeEng = :size) OR (:englishQuery = false AND p.sizeFrc = :size) OR :size IS NULL) "
			+ "AND (:quality IS NULL OR (:englishQuery = true AND p.qualityEng = :quality) OR (:englishQuery = false AND p.qualityFrc = :quality) OR :quality IS NULL) "
			+ "AND (:searchBy IS NULL OR LOWER(CASE WHEN :englishQuery = true THEN p.searchStringEng ELSE p.searchStringFrc END) LIKE LOWER(CONCAT('%', :searchBy, '%')))")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvProductShipmentsV> filterBeforeEnd(@Param("requestorId") Long requestorId, @Param("endDate") Date endDate,
			@Param("productType") String productType, @Param("productCategory") String productCategory,
			@Param("supplier") String supplier, @Param("size") String size, @Param("quality") String quality,
			@Param("searchBy") String searchBy, @Param("englishQuery") boolean englishQuery);

	@Query("SELECT p FROM CvProductShipmentsV p WHERE p.ptOgdId = ?1")
	@QueryHints({@QueryHint(name = "org.hibernate.fetchSize", value = "1000"),
			@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvProductShipmentsV> findProductShipmentsVByRequestorId(long requestorId);

	Page<CvProductShipmentsV> findAllByPtOgdId(long requestorId, Pageable pageable);

	@Query(value = ApiConstants.FIND_DISTINCT_FIELDS_ENG_BY_REQUESTOR_ID_QUERY, nativeQuery = true)
	List<ICvProductShipmentsFields> findDistinctFieldsEngByRequestorId(long requestorId);

	@Query(value = ApiConstants.FIND_DISTINCT_FIELDS_FRC_BY_REQUESTOR_ID_QUERY, nativeQuery = true)
	List<ICvProductShipmentsFields> findDistinctFieldsFrcByRequestorId(long requestorId);

	long countByPtOgdId(long requestorId);

}
