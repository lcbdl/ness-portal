package ca.gc.hc.sdp.api.repository;

import java.util.Arrays;
import java.util.List;
import java.util.Map;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

@DataJpaTest
@Sql({"/asset-type-test-data.sql", "/product-qualities.sql", "/product-categories.sql", "/manufacturer-test-data.sql",
		"/product-size.sql", "/master-list-v-test-data.sql"})
public class ICvProductQualtitiesRepositoryTest {
	@Autowired
	private ICvProductQualtitiesRepository repository;

	@Test
	void testFindProductQualitiesByManufacturerCategoryEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerCategoryEng(568l, 49l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(7l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("ASTM F2100 Level 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerCategoryFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerCategoryFrc(568l, 49l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(7l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("ASTM F2100 Niveau 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerCategorySizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerCategorySizesEng(588l, 40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerCategorySizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerCategorySizesFrc(588l, 40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerEng(588l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerFrc(588l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerSizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerSizesEng(588l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerSizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerSizesFrc(588l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerTypeEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerTypeEng(588l, 7l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerTypeFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerTypeFrc(588l, 7l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerTypeSizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerTypeSizesEng(588l, 7l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByManufacturerTypeSizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByManufacturerTypeSizesFrc(588l, 7l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByProductCategoryAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductCategoryAndProductSizesEng(40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByProductCategoryAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductCategoryAndProductSizesFrc(40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByProductCategoryEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductCategoryEng(40l);
		Assertions.assertThat(data.size()).isEqualTo(4);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByProductCategoryFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductCategoryFrc(40l);
		Assertions.assertThat(data.size()).isEqualTo(4);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductSizesEng(Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductSizesFrc(Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByProductTypeAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductTypeAndProductSizesEng(7l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByProductTypeAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductTypeAndProductSizesFrc(7l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesByProductTypeEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductTypeEng(7l);
		Assertions.assertThat(data.size()).isEqualTo(4l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesByProductTypeFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesByProductTypeFrc(7l);
		Assertions.assertThat(data.size()).isEqualTo(4l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}

	@Test
	void testFindProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findProductQualitiesEng();
		Assertions.assertThat(data.size()).isEqualTo(8l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Lev 1");
	}

	@Test
	void testFindProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findProductQualitiesFrc();
		Assertions.assertThat(data.size()).isEqualTo(8l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(4l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Niv 1");
	}
}
