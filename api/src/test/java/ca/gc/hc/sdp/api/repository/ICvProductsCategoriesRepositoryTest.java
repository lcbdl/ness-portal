package ca.gc.hc.sdp.api.repository;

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
public class ICvProductsCategoriesRepositoryTest {

	@Autowired
	private ICvProductsCategoriesRepository repository;

	@Test
	void testFindProductCategoriesByManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductCategoriesByManufacturerEng(568l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Surgical Masks");
	}

	@Test
	void testFindProductCategoriesByManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductCategoriesByManufacturerFrc(568l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Masques chirurgicaux");
	}

	@Test
	void testFindProductCategoriesByProductTypeAndManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductCategoriesByProductTypeAndManufacturerEng(9l, 568l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Surgical Masks");
	}

	@Test
	void testFindProductCategoriesByProductTypeAndManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductCategoriesByProductTypeAndManufacturerFrc(9l, 568l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Masques chirurgicaux");
	}

	@Test
	void testFindProductCategoriesByProductTypeEng() {
		List<Map<String, Object>> data = repository.findProductCategoriesByProductTypeEng(9l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Surgical Masks");
	}

	@Test
	void testFindProductCategoriesByProductTypeFrc() {
		List<Map<String, Object>> data = repository.findProductCategoriesByProductTypeFrc(9l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Masques chirurgicaux");
	}

	@Test
	void testFindProductCategoriesEng() {
		List<Map<String, Object>> data = repository.findProductCategoriesEng();
		Assertions.assertThat(data.size()).isEqualTo(47);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Surgical Masks");
	}

	@Test
	void testFindProductCategoriesFrc() {
		List<Map<String, Object>> data = repository.findProductCategoriesEng();
		Assertions.assertThat(data.size()).isEqualTo(47);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(49l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("Surgical Masks");
	}
}
