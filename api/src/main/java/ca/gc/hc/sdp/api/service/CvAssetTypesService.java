package ca.gc.hc.sdp.api.service;

import java.util.List;
import java.util.Map;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.repository.ICvAssetTypesRepository;
import ca.gc.hc.sdp.api.repository.ICvMasterListVRepository;
import ca.gc.hc.sdp.common.constants.CommonConstants;

@Service
public class CvAssetTypesService extends BaseService implements ICvAssetTypesService {

	@Autowired
	public ICvAssetTypesRepository iCvAssetTypesRepository;

	@Autowired
	ICvMasterListVRepository iCvMasterListVRepository;

	@Override
	public Optional<CvAssetTypes> findById(final Long id) {
		return this.iCvAssetTypesRepository.findById(id);
	}

	@Override
	public List<Map<String, Object>> findProductTypes(Map<String, String> requestParams, String language) {
		String manufacturerId = requestParams.get(CommonConstants.FIELD_MANUFACTURER_ID);

		if (manufacturerId != null) {
			if (CommonConstants.FRENCH.equals(language)) {
				return iCvAssetTypesRepository.findProductTypesByManufacturerIdFrc(Long.parseLong(manufacturerId));
			} else {
				return iCvAssetTypesRepository.findProductTypesByManufacturerIdEng(Long.parseLong(manufacturerId));
			}
		}

		if (CommonConstants.FRENCH.equals(language)) {
			return iCvAssetTypesRepository.findProductTypesFrc();
		} else {
			return iCvAssetTypesRepository.findProductTypesEng();
		}

	}
}
