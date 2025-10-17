package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Map;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;

public interface ICvAssetTypesRepository extends JpaRepository<CvAssetTypes, Long> {

	@Query("SELECT distinct new map(t.assetTypeId as id, t.assetTypeEng as value) FROM CvAssetTypes t, CvMasterListV m where t.assetTypeId = m.cvAssetTypes.assetTypeId ORDER BY t.assetTypeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductTypesEng();

	@Query("SELECT distinct new map(t.assetTypeId as id, t.assetTypeFrc as value) FROM CvAssetTypes t, CvMasterListV m where t.assetTypeId = m.cvAssetTypes.assetTypeId ORDER BY t.assetTypeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductTypesFrc();

	@Query("SELECT distinct new map(t.assetTypeId as id, t.assetTypeEng as value) FROM CvAssetTypes t, CvMasterListV m where t.assetTypeId = m.cvAssetTypes.assetTypeId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.assetTypeEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductTypesByManufacturerIdEng(long manufacturerId);

	@Query("SELECT distinct new map(t.assetTypeId as id, t.assetTypeFrc as value) FROM CvAssetTypes t, CvMasterListV m where t.assetTypeId = m.cvAssetTypes.assetTypeId and m.cvManufacturers.manufacturerId = ?1 ORDER BY t.assetTypeFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<Map<String, Object>> findProductTypesByManufacturerIdFrc(long manufacturerId);

}
