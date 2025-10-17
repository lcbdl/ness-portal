package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvAssetTypes;
import ca.gc.hc.sdp.api.entity.CvMasterListV;

@DataJpaTest
@Sql({"/asset-type-test-data.sql", "/product-qualities.sql", "/product-categories.sql", "/manufacturer-test-data.sql",
		"/product-size.sql", "/master-list-v-test-data.sql"})
public class ICvMasterListVRepositoryTest {

	@Autowired
	private ICvMasterListVRepository repository;

	@Test
	void testFindProductTypesEng() {
		List<CvAssetTypes> data = repository.findProductTypesEng();
		Assertions.assertThat(data.size()).isEqualTo(15);
		CvAssetTypes rec1 = data.stream().filter(item -> item.getAssetTypeId().equals(1l)).findFirst().orElse(null);
		Assertions.assertThat(rec1.getAssetTypeEng()).isEqualTo("Cleaning Products");
	}

	@Test
	void testGetCvEnglishMasterList() {
		List<CvMasterListV> data = repository.getCvEnglishMasterList();
		Assertions.assertThat(data.size()).isEqualTo(563);
		CvMasterListV rec1 = data.stream().filter(item -> item.getMasterListId().equals(1l)).findFirst().orElse(null);
		Assertions.assertThat(rec1.getMasterProductName())
				.isEqualTo("NITRILE GLOVES, M, PROSOURCE SCIENTIFIC INC, LATOPLAST LTD, 007-67702");
	}

	@Test
	void testGetCvFrenchMasterList() {
		List<CvMasterListV> data = repository.getCvFrenchMasterList();
		Assertions.assertThat(data.size()).isEqualTo(563);
		CvMasterListV rec1 = data.stream().filter(item -> item.getMasterListId().equals(1l)).findFirst().orElse(null);
		Assertions.assertThat(rec1.getMasterProductName())
				.isEqualTo("NITRILE GLOVES, M, PROSOURCE SCIENTIFIC INC, LATOPLAST LTD, 007-67702");
	}
}
