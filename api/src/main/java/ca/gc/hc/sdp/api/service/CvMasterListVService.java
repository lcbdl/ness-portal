package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

import javax.persistence.EntityManager;
import javax.persistence.Parameter;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Sort;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.entity.CvManufacturers;
import ca.gc.hc.sdp.api.entity.CvMasterListV;
import ca.gc.hc.sdp.api.entity.CvProductAttributes;
import ca.gc.hc.sdp.api.entity.CvProductQualtities;
import ca.gc.hc.sdp.api.entity.CvProductSizes;
import ca.gc.hc.sdp.api.entity.CvProductsCategories;
import ca.gc.hc.sdp.api.repository.ICvMasterListVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;
import ca.gc.hc.sdp.common.dtos.CodeDescriptionDTO;
import ca.gc.hc.sdp.common.dtos.DataRoot;
import ca.gc.hc.sdp.common.dtos.MasterListDTO;
import ca.gc.hc.sdp.common.dtos.ProductDTO;
import ca.gc.hc.sdp.common.dtos.ProductGroupDTO;
import ca.gc.hc.sdp.common.dtos.ProductGroupDTO.Other;

@Service
public class CvMasterListVService extends BaseService implements ICvMasterListVService {

	@Autowired
	private ICvMasterListVRepository iCvMasterListVRepository;

	@PersistenceContext
	private EntityManager entityManger;

	@Override
	public ArrayList<CvMasterListV> findAllPPEProducts(final String language) {
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			return (ArrayList<CvMasterListV>) this.iCvMasterListVRepository.getCvFrenchMasterList();
		} else {
			return (ArrayList<CvMasterListV>) this.iCvMasterListVRepository.getCvEnglishMasterList();
		}
	}

	@Override
	public ArrayList<ProductGroupDTO> convertToProductGroupDTOList(final ArrayList<CvMasterListV> products,
			final String language) {

		final ArrayList<ProductGroupDTO> combinedAllProductDTOs = new ArrayList<>();
		final LinkedHashMap<Long, ProductGroupDTO> hm = groupProductsByCategories(products, language);
		final Iterator hmIterator = hm.entrySet().iterator();
		while (hmIterator.hasNext()) {
			final Map.Entry mapElement = (Map.Entry) hmIterator.next();
			final ProductGroupDTO productGroupDTO = (ProductGroupDTO) mapElement.getValue();
			combinedAllProductDTOs.add(productGroupDTO);
		}
		return combinedAllProductDTOs;
	}

	public static LinkedHashMap<Long, ProductGroupDTO> groupProductsByCategories(
			final ArrayList<CvMasterListV> products, final String language) {
		final LinkedHashMap<Long, ProductGroupDTO> hashMap = new LinkedHashMap<>();
		products.forEach(product1 -> {
			if (product1.getCvProductsCategories() != null) {
				if (!hashMap.containsKey(product1.getCvProductsCategories().getProductCategoryId())) {
					final ProductGroupDTO productGroupDTO = new ProductGroupDTO();
					productGroupDTO.setCategory(
							convertProductCategoriesToCodeDescriptionDTO(product1.getCvProductsCategories(), language));
					productGroupDTO
							.setType(convertToAssetTypeToCodeDescriptionDTO(product1.getCvAssetTypes(), language));
					final List<Other> others = new ArrayList<>();
					productGroupDTO.setOther(others);
					final Other other = new Other();
					if (product1.getCvProductAttributes() != null) {
						/*
						 * other.setAttribute(
						 * convertProductAttributesToCodeDescriptionDTO(product1.getCvProductAttributes(
						 * ), language));
						 */
					}
					if (product1.getCvProductQualtities() != null) {
						other.setQuality(convertCvProductQualtitiesToCodeDescriptionDTO(
								product1.getCvProductQualtities(), language));
					}
					if (product1.getCvManufacturers() != null) {
						other.setManufacturer(
								convertManufacturersToCodeDescriptionDTO(product1.getCvManufacturers(), language));
					}
					if (product1.getCvProductSizes() != null) {
						other.setSize(convertProductSizesToCodeDescriptionDTO(product1.getCvProductSizes(), language));
					}
					others.add(other);
					hashMap.put(product1.getCvProductsCategories().getProductCategoryId(), productGroupDTO);
				} else {

					final Other other = new Other();
					if (product1.getCvProductAttributes() != null) {
						// TODO
						/*
						 * other.setAttribute(
						 * convertProductAttributesToCodeDescriptionDTO(product1.getCvProductAttributes(
						 * ), language));
						 */
					}
					if (product1.getCvProductQualtities() != null) {
						other.setQuality(convertCvProductQualtitiesToCodeDescriptionDTO(
								product1.getCvProductQualtities(), language));
					}
					if (product1.getCvManufacturers() != null) {
						other.setManufacturer(
								convertManufacturersToCodeDescriptionDTO(product1.getCvManufacturers(), language));
					}
					if (product1.getCvProductSizes() != null) {
						other.setSize(convertProductSizesToCodeDescriptionDTO(product1.getCvProductSizes(), language));
					}
					((ProductGroupDTO) hashMap.get(product1.getCvProductsCategories().getProductCategoryId()))
							.getOther().add(other);
				}
			}
		});

		return hashMap;
	}

	public static CodeDescriptionDTO convertProductCategoriesToCodeDescriptionDTO(
			final CvProductsCategories productsCategories, final String language) {
		final CodeDescriptionDTO cvProductsCategoriesDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvProductsCategoriesDTO.setDescription(productsCategories.getProductCategoryNameFrc());
		} else {
			cvProductsCategoriesDTO.setDescription(productsCategories.getProductCategoryNameEng());
		}
		cvProductsCategoriesDTO.setCode(Long.toString(productsCategories.getProductCategoryId()));
		return cvProductsCategoriesDTO;
	}

	public static CodeDescriptionDTO convertToAssetTypeToCodeDescriptionDTO(final CvAssetTypes cvAssetTypes,
			final String language) {
		final CodeDescriptionDTO cvAssetTypesDTO = new CodeDescriptionDTO();
		if (cvAssetTypes != null) {
			if (language != null && language.equals(CommonConstants.FRENCH)) {
				cvAssetTypesDTO.setDescription(cvAssetTypes.getAssetTypeFrc());
			} else {
				cvAssetTypesDTO.setDescription(cvAssetTypes.getAssetTypeEng());
			}
			cvAssetTypesDTO.setCode(Long.toString(cvAssetTypes.getAssetTypeId()));
		}
		return cvAssetTypesDTO;
	}

	public static CodeDescriptionDTO convertProductAttributesToCodeDescriptionDTO(
			final CvProductAttributes cvProductAttributes, final String language) {
		final CodeDescriptionDTO cvProductAttributeDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvProductAttributeDTO.setDescription(cvProductAttributes.getAttribute());
		} else {
			cvProductAttributeDTO.setDescription(cvProductAttributes.getAttribute());
		}
		cvProductAttributeDTO.setCode(Long.toString(cvProductAttributes.getProductAttributeId()));
		return cvProductAttributeDTO;
	}

	public static CodeDescriptionDTO convertManufacturersToCodeDescriptionDTO(final CvManufacturers cvManufacturers,
			final String language) {
		final CodeDescriptionDTO cvManufacturersDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvManufacturersDTO.setDescription(cvManufacturers.getManufacturerNameFrc());
		} else {
			cvManufacturersDTO.setDescription(cvManufacturers.getManufacturerNameEng());
		}
		cvManufacturersDTO.setCode(Long.toString(cvManufacturers.getManufacturerId()));
		return cvManufacturersDTO;
	}

	public static CodeDescriptionDTO convertCvProductQualtitiesToCodeDescriptionDTO(
			final CvProductQualtities cvProductQualtities, final String language) {
		final CodeDescriptionDTO cvProductQualtitiesDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvProductQualtitiesDTO.setDescription(cvProductQualtities.getProductQualityNameFrc());
		} else {
			cvProductQualtitiesDTO.setDescription(cvProductQualtities.getProductQualityNameEng());
		}
		cvProductQualtitiesDTO.setCode(Long.toString(cvProductQualtities.getProductQualityId()));
		return cvProductQualtitiesDTO;
	}

	public static CodeDescriptionDTO convertProductSizesToCodeDescriptionDTO(final CvProductSizes cvProductSizes,
			final String language) {
		final CodeDescriptionDTO cvProductSizesDTO = new CodeDescriptionDTO();
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			cvProductSizesDTO.setDescription(cvProductSizes.getProductSizeFrc());
		} else {
			cvProductSizesDTO.setDescription(cvProductSizes.getProductSizeEng());
		}
		cvProductSizesDTO.setCode(Long.toString(cvProductSizes.getProductSizeId()));
		return cvProductSizesDTO;
	}

	public static ArrayList<ProductDTO> convertToProductDTOList(final ArrayList<CvMasterListV> products,
			final String language) {
		final ArrayList<ProductDTO> productDTOList = new ArrayList<>();
		products.forEach(product1 -> {
			productDTOList.add(CvMasterListVService.convertToProductDTO(product1, language));
		});
		return productDTOList;
	}

	public static ProductDTO convertToProductDTO(final CvMasterListV product, final String language) {
		final ProductDTO productDTO = new ProductDTO();
		final StringBuilder sb = new StringBuilder();
		if (product.getCvAssetTypes() != null) {
			sb.append(CommonConstants.ASSET_TYPE_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvAssetTypes().getAssetTypeId()).append(CommonConstants.DASH);
		}
		if (product.getCvProductsCategories() != null) {
			sb.append(CommonConstants.PRODUCT_CATEGORY_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvProductsCategories().getProductCategoryId()).append(CommonConstants.DASH);
		}
		if (product.getCvProductSizes() != null) {
			sb.append(CommonConstants.SIZE_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvProductSizes().getProductSizeId()).append(CommonConstants.DASH);
		}
		if (product.getCvProductQualtities() != null) {
			sb.append(CommonConstants.QUALITY_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvProductQualtities().getProductQualityId()).append(CommonConstants.DASH);
		}
		if (product.getCvProductAttributes() != null) {
			/*
			 * sb.append(CommonConstants.ATTRIBUTE_ID_PREFIX).append(CommonConstants.
			 * ID_DELIMITER)
			 * .append(product.getCvProductAttributes().getProductAttributeId())
			 * .append(CommonConstants.DASH);
			 */
		}
		if (product.getCvManufacturers() != null) {
			sb.append(CommonConstants.MANUFACTURER_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvManufacturers().getManufacturerId()).append(CommonConstants.DASH);
		}
		if (product.getCvProductModels() != null) {
			sb.append(CommonConstants.MODEL_ID_PREFIX).append(CommonConstants.ID_DELIMITER)
					.append(product.getCvProductModels().getProductModelId());
		}
		productDTO.setCombinedId(sb.toString());
		if (language != null && language.equals(CommonConstants.FRENCH)) {
			if (product.getCvAssetTypes() != null) {
				productDTO.setProductType(product.getCvAssetTypes().getAssetTypeFrc());
			}
			if (product.getCvProductsCategories() != null) {
				productDTO.setProductCategory(product.getCvProductsCategories().getProductCategoryNameFrc());
			}
			if (product.getCvProductSizes() != null) {
				productDTO.setSize(product.getCvProductSizes().getProductSizeFrc());
			}
			if (product.getCvProductQualtities() != null) {
				productDTO.setQuality(product.getCvProductQualtities().getProductQualityNameFrc());
			}
			if (product.getCvManufacturers() != null) {
				productDTO.setManufacturer(product.getCvManufacturers().getManufacturerNameFrc());
			}
		} else {
			if (product.getCvAssetTypes() != null) {
				productDTO.setProductType(product.getCvAssetTypes().getAssetTypeEng());
			}
			if (product.getCvProductsCategories() != null) {
				productDTO.setProductCategory(product.getCvProductsCategories().getProductCategoryNameEng());
			}
			if (product.getCvProductSizes() != null) {
				productDTO.setSize(product.getCvProductSizes().getProductSizeEng());
			}
			if (product.getCvProductQualtities() != null) {
				productDTO.setQuality(product.getCvProductQualtities().getProductQualityNameEng());
			}
			if (product.getCvManufacturers() != null) {
				productDTO.setManufacturer(product.getCvManufacturers().getManufacturerNameEng());
			}
		}
		// TODO need to talk to Huybay the model number does not has english or french
		// description
		if (product.getCvProductModels() != null) {
			productDTO.setModelNumber(product.getCvProductModels().getModel());
		}
		// TODO need to talk to Huybay the product attribute does not has english or
		// french description
		if (product.getCvProductAttributes() != null) {
			// productDTO.setAttribute(product.getCvProductAttributes().getAttribute());
		}
		return productDTO;
	}

	public static ResponseEntity<?> getProductListResponse(final ArrayList<ProductDTO> productDTOS) {
		final DataRoot<ProductDTO> dataRoot = new DataRoot<>();
		dataRoot.setData(productDTOS);
		return new ResponseEntity<DataRoot<ProductDTO>>(dataRoot, HttpStatus.OK);
	}

	public static ResponseEntity<?> getProductGroupListResponse(final ArrayList<ProductGroupDTO> productGroupDTOS) {
		return new ResponseEntity<List<ProductGroupDTO>>(productGroupDTOS, HttpStatus.OK);
	}

	@Override
	public List<?> findMasterLists(Map<String, String> requestParams, String language) {
		// TODO Auto-generated method stub
		/*
		 * StringBuilder hql = new StringBuilder(
		 * "SELECT distinct new map(t.masterListId as id, t.cvAssetTypes.assetTypeEng as value) FROM CvMasterListV t where 1 = 1"
		 * );
		 */
		/*
		 * StringBuilder hql = new StringBuilder(
		 * "SELECT new ca.gc.hc.sdp.common.dtos.MasterListDTO(t.masterListId, t.cvSuppliers.supplierEng,t.cvAssetTypes.assetTypeEng,t.cvProductsCategories.productCategoryNameEng,t.cvProductSizes.productSizeEng,t.cvProductQualtities.productQualityNameEng,t.cvAssetTypes.assetTypeEng,t.cvManufacturers.manufacturerNameEng,t.cvProductModels.model) FROM CvMasterListV t where 1 = 1"
		 * );
		 */

		String productTypeId = requestParams.get(CommonConstants.FIELD_PRODUCT_TYPE_ID);
		String productCategoryId = requestParams.get(CommonConstants.FIELD_PRODUCT_CATEGORY_ID);
		String productSizeId = requestParams.get(CommonConstants.FIELD_PRODUCT_SIZE_ID);
		String productQualityId = requestParams.get(CommonConstants.FIELD_PRODUCT_QUALITY_ID);
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);
		String productAttributeId = requestParams.get(CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID);
		String productModelId = requestParams.get(CommonConstants.FIELD_PRODUCT_MODEL_ID);
		String sortBy = requestParams.get(CommonConstants.SORT_BY);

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
		Map<String, Object> params = new HashMap<String, Object>();
		StringBuilder hql = null;
		if (CommonConstants.FRENCH.equals(language)) {

			hql = new StringBuilder(
					"SELECT new ca.gc.hc.sdp.common.dtos.MasterListDTO(t.masterListId, t.cvSuppliers.supplierFrc,t.cvAssetTypes.assetTypeFrc,"
							+ "t.cvProductsCategories.productCategoryNameFrc,t.cvProductSizes.productSizeFrc,t.cvProductQualtities.productQualityNameFrc,"
							+ "att.attributeFrc,t.cvManufacturers.manufacturerNameFrc,t.cvProductModels.model) "
							+ "FROM CvMasterListV t left join t.cvSuppliers left join t.cvAssetTypes left join t.cvProductsCategories "
							+ "left join t.cvProductSizes left join t.cvProductQualtities left join t.cvProductAttributes att "
							+ "left join t.cvManufacturers  left join t.cvProductModels where 1 = 1");

		} else {

			hql = new StringBuilder(
					"SELECT new ca.gc.hc.sdp.common.dtos.MasterListDTO(t.masterListId, t.cvSuppliers.supplierEng,t.cvAssetTypes.assetTypeEng,"
							+ "t.cvProductsCategories.productCategoryNameEng,t.cvProductSizes.productSizeEng,t.cvProductQualtities.productQualityNameEng,"
							+ "att.attribute,t.cvManufacturers.manufacturerNameEng,t.cvProductModels.model) "
							+ "FROM CvMasterListV t left join t.cvSuppliers left join t.cvAssetTypes "
							+ "left join t.cvProductsCategories left join t.cvProductSizes left join "
							+ "t.cvProductQualtities left join t.cvProductAttributes att left join t.cvManufacturers  "
							+ "left join t.cvProductModels where 1 = 1");
		}
		if (productTypeId != null) {
			hql.append(" and t.cvAssetTypes.assetTypeId = :assetTypeId");
			params.put(CommonConstants.FIELD_ASSET_TYPE_ID, productTypeId);
		}
		if (productCategoryId != null) {
			hql.append(" and t.cvProductsCategories.productCategoryId = :productCategoryId");
			params.put(CommonConstants.FIELD_PRODUCT_CATEGORY_ID, productCategoryId);
		}
		if (productSizeId != null) {
			hql.append(" and t.cvProductSizes.productSizeId IN (:productSizeId)");
			params.put(CommonConstants.FIELD_PRODUCT_SIZE_ID, productSizeIdList);
		}
		if (productQualityId != null) {
			hql.append(" and t.cvProductQualtities.productQualityId IN (:productQualityId)");
			params.put(CommonConstants.FIELD_PRODUCT_QUALITY_ID, productQualityIdList);
		}
		if (manufacturerId != null) {
			hql.append(" and t.cvManufacturers.manufacturerId IN (:manufacturerId)");
			params.put(CommonConstants.FIELD_MANUFACTURER_ID, manufacturerIdList);
		}
		if (productAttributeId != null) {
			hql.append(" and att.productAttributeId = :productAttributeId");
			params.put(CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID, productAttributeId);
		}
		if (productModelId != null) {
			hql.append(" and t.cvProductModels.productModelId = :productModelId");
			params.put(CommonConstants.FIELD_PRODUCT_MODEL_ID, productModelId);
		}
		String sortField = null;
		String sortDirection = null;
		if (sortBy != null) {
			if (sortBy.contains(",")) {
				String[] _sort = sortBy.split(",");
				sortField = _sort[0];
				sortDirection = _sort[1];

			} else {
				sortField = sortBy;
				sortDirection = Sort.Direction.ASC.toString();
			}
			hql.append(" ORDER BY ");
			if (CommonConstants.FRENCH.equals(language)) {

				switch (sortField) {

					case CommonConstants.FIELD_PRODUCT_TYPE :
						sortField = "t.cvAssetTypes.assetTypeFrc";
						break;

					case CommonConstants.FIELD_PRODUCT_CATEGORY :
						sortField = "t.cvProductsCategories.productCategoryNameFrc";
						break;

					case CommonConstants.FIELD_SIZE :
						sortField = "t.cvProductSizes.productSizeFrc";
						break;

					case CommonConstants.FIELD_QUALITY :
						sortField = "t.cvProductQualtities.productQualityNameFrc";
						break;

					case CommonConstants.FIELD_ATTRIBUTE :
						sortField = "att.attributeFrc";
						break;

					case CommonConstants.FIELD_MANUFACTURER :
						sortField = "t.cvManufacturers.manufacturerNameFrc";
						break;

					case CommonConstants.FIELD_MODEL :
						sortField = "t.cvProductModels.model";
						break;
					case CommonConstants.FIELD_SUPPLIER :
						sortField = "t.cvSuppliers.supplierFrc";
						break;

				}
			} else {
				/*
				 * if(CommonConstants.FIELD_PRODUCT_TYPE.equals(sortField)) { sortField =
				 * "t.cvAssetTypes.assetTypeEng"; } else {
				 * 
				 * }
				 */
				switch (sortField) {

					case CommonConstants.FIELD_PRODUCT_TYPE :
						sortField = "t.cvAssetTypes.assetTypeEng";
						break;

					case CommonConstants.FIELD_PRODUCT_CATEGORY :
						sortField = "t.cvProductsCategories.productCategoryNameEng";
						break;

					case CommonConstants.FIELD_SIZE :
						sortField = "t.cvProductSizes.productSizeEng";
						break;

					case CommonConstants.FIELD_QUALITY :
						sortField = "t.cvProductQualtities.productQualityNameEng";
						break;

					case CommonConstants.FIELD_ATTRIBUTE :
						sortField = "att.attribute";
						break;

					case CommonConstants.FIELD_MANUFACTURER :
						sortField = "t.cvManufacturers.manufacturerNameEng";
						break;

					case CommonConstants.FIELD_MODEL :
						sortField = "t.cvProductModels.model";
						break;
					case CommonConstants.FIELD_SUPPLIER :
						sortField = "t.cvSuppliers.supplierEng";
						break;

				}
			}
			hql.append(sortField);
			hql.append(" " + sortDirection);
		}

		Query query = entityManger.createQuery(hql.toString());

		for (Parameter str : query.getParameters()) {
			if (CommonConstants.FIELD_ASSET_TYPE_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_CATEGORY_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_ATTRIBUTE_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_MODEL_ID.equals(str.getName())) {
				query.setParameter(str.getName(), Long.parseLong((String) params.get(str.getName())));
			} else if (CommonConstants.FIELD_PRODUCT_SIZE_ID.equals(str.getName())
					|| CommonConstants.FIELD_PRODUCT_QUALITY_ID.equals(str.getName())
					|| CommonConstants.FIELD_MANUFACTURER_ID.equals(str.getName())) {
				query.setParameter(str.getName(), params.get(str.getName()));
			}
		}

		return (List<MasterListDTO>) query.getResultList();
		// return null;
	}

}
