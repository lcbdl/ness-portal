package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ca.gc.hc.sdp.api.entity.WmsDeliverySite;

/**
 * Repository interface for accessing and managing WmsDeliverySite entities.
 * Provides custom queries for fetching delivery site data with associated
 * entities such as requestors, provinces, contacts, and for detecting
 * duplicates.
 */
public interface IWmsDeliverySiteRepository extends JpaRepository<WmsDeliverySite, Long> {

	/**
	 * Fetch delivery site with requestor, province, and attachments. It is used for
	 * viewing and editing delivery site.
	 * 
	 * @param id
	 * @return
	 */
	@Query("SELECT ds FROM WmsDeliverySite ds LEFT JOIN FETCH ds.province LEFT JOIN FETCH ds.requestor "
			+ "LEFT JOIN FETCH ds.contacts c " + "WHERE ds.deliverySiteId = :id " + "ORDER BY c.primaryFlag DESC")
	Optional<WmsDeliverySite> findByIdWithRequestorAndProvince(@Param("id") Long id);

	/**
	 * Fetch all delivery sites with requestor and province, but no attachment. It
	 * is used for listing
	 * 
	 * @param requestorId
	 * @return
	 */
	@Query("SELECT ds FROM WmsDeliverySite ds LEFT JOIN FETCH ds.province LEFT JOIN FETCH ds.requestor where ds.requestor.id=:requestorId")
	List<WmsDeliverySite> findAllWithRequestorAndProvince(@Param("requestorId") Long requestorId);

	/**
	 * Search for potential duplicate delivery sites. A site is considered a
	 * duplicate if either: - The English delivery site name matches (ignoring case
	 * and non-alphanumeric characters), OR - The address matches (ignoring case and
	 * non-alphanumeric characters) within the same city and province. The current
	 * delivery site (if editing) can be excluded by providing its ID.
	 *
	 * @param deliverySiteId
	 *            the ID of the current site (nullable, used to exclude self)
	 * @param deliverySiteName
	 *            the delivery site name to check
	 * @param address
	 *            the address to check
	 * @param city
	 *            the city to check
	 * @param provinceId
	 *            the province ID to check
	 * @return a list of delivery sites considered duplicates
	 */
	// search for duplicate delivery site if the delivery site name is duplicate or
	// the address is duplicate within same city and province
	@Query("SELECT DISTINCT ds FROM WmsDeliverySite ds " + "LEFT JOIN FETCH ds.contacts "
			+ "LEFT JOIN FETCH ds.requestor r "
			+ "WHERE (FUNCTION('REGEXP_REPLACE', LOWER(ds.deliverySiteNameEng), '[^a-z0-9]', '') = FUNCTION('REGEXP_REPLACE', LOWER(:deliverySiteName), '[^a-z0-9]', '') "
			+ "   OR (FUNCTION('REGEXP_REPLACE', LOWER(ds.address), '[^a-z0-9]', '') = FUNCTION('REGEXP_REPLACE', LOWER(:address), '[^a-z0-9]', '') "
			+ "       AND FUNCTION('REGEXP_REPLACE', LOWER(ds.city), '[^a-z0-9]', '') = FUNCTION('REGEXP_REPLACE', LOWER(:city), '[^a-z0-9]', '') "
			+ "       AND ds.province.provinceId = :provinceId)) "
			+ "	AND (:deliverySiteId IS NULL OR ds.deliverySiteId != :deliverySiteId)")
	List<WmsDeliverySite> findDuplicateDeliverySites(@Param("deliverySiteId") Long deliverySiteId,
			@Param("deliverySiteName") String deliverySiteName, @Param("address") String address,
			@Param("city") String city, @Param("provinceId") Long provinceId);

	/**
	 * Fetch distinct city names for a given requestor, filtered by a search query.
	 * Comparison is case-insensitive and ignores non-alphanumeric characters.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param query
	 *            the search string to filter city names
	 * @param pageable
	 *            the pagination information (limits result size)
	 * @return a list of matching city names
	 */
	@Query("SELECT DISTINCT d.city FROM WmsDeliverySite d WHERE d.requestor.id=:requestorId and "
			+ "REGEXP_REPLACE(LOWER(d.city), '[^a-z0-9]', '') LIKE CONCAT('%', REGEXP_REPLACE(LOWER(:query), '[^a-z0-9]', ''), '%') "
			+ "ORDER BY d.city ASC")
	List<String> findCityNames(@Param("requestorId") Long requestorId, @Param("query") String query, Pageable pageable);

	/**
	 * Fetch distinct city names for a given requestor, filtered by a search query.
	 * Comparison is case-insensitive and ignores non-alphanumeric characters.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param query
	 *            the search string to filter city names
	 * @param pageable
	 *            the pagination information (limits result size)
	 * @return a list of matching city names
	 */
	@Query("SELECT DISTINCT d.status FROM WmsDeliverySite d WHERE d.requestor.id=:requestorId ORDER BY d.status ASC")
	List<String> findAllStatus(@Param("requestorId") Long requestorId);

	/**
	 * Fetch distinct delivery site names (English) for a given requestor, filtered
	 * by a search query. Comparison is case-insensitive and ignores
	 * non-alphanumeric characters.
	 *
	 * @param requestorId
	 *            the ID of the requestor
	 * @param query
	 *            the search string to filter site names
	 * @param pageable
	 *            the pagination information (limits result size)
	 * @return a list of matching delivery site names
	 */
	@Query("SELECT DISTINCT d.deliverySiteNameEng FROM WmsDeliverySite d WHERE d.requestor.id=:requestorId and "
			+ "REGEXP_REPLACE(LOWER(d.deliverySiteNameEng), '[^a-z0-9]', '') LIKE CONCAT('%', REGEXP_REPLACE(LOWER(:query), '[^a-z0-9]', ''), '%') "
			+ "ORDER BY d.deliverySiteNameEng ASC")
	List<String> findDeliverySiteNames(@Param("requestorId") Long requestorId, @Param("query") String query,
			Pageable pageable);

}