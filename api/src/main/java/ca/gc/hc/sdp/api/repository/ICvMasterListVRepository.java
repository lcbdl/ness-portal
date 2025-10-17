package ca.gc.hc.sdp.api.repository;

import java.util.List;

import javax.persistence.QueryHint;

import org.springframework.data.jpa.repository.Query;
import org.springframework.data.jpa.repository.QueryHints;
import org.springframework.data.repository.CrudRepository;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.entity.CvMasterListV;

public interface ICvMasterListVRepository extends CrudRepository<CvMasterListV, Long> {

	@Query("SELECT c FROM CvMasterListV c LEFT JOIN FETCH c.cvAssetTypes LEFT JOIN FETCH c.cvProductsCategories LEFT JOIN FETCH c.cvProductSizes LEFT JOIN FETCH c.cvSuppliers LEFT JOIN FETCH c.cvProductQualtities LEFT JOIN FETCH c.cvProductModels LEFT JOIN FETCH c.cvManufacturers LEFT JOIN FETCH c.cvProductAttributes order by c.cvAssetTypes.assetTypeEng, c.cvProductsCategories.productCategoryNameEng ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvMasterListV> getCvEnglishMasterList();

	@Query("SELECT c FROM CvMasterListV c LEFT JOIN FETCH c.cvAssetTypes LEFT JOIN FETCH c.cvProductsCategories LEFT JOIN FETCH c.cvProductSizes LEFT JOIN FETCH c.cvSuppliers LEFT JOIN FETCH c.cvProductQualtities LEFT JOIN FETCH c.cvProductModels LEFT JOIN FETCH c.cvManufacturers LEFT JOIN FETCH c.cvProductAttributes order by c.cvAssetTypes.assetTypeFrc, c.cvProductsCategories.productCategoryNameFrc ASC")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvMasterListV> getCvFrenchMasterList();

	@Query("Select distinct c.cvAssetTypes FROM CvMasterListV c ")
	@QueryHints({@QueryHint(name = "org.hibernate.cacheable", value = "true")})
	List<CvAssetTypes> findProductTypesEng();
}
