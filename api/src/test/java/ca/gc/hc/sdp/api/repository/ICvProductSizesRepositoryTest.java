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
public class ICvProductSizesRepositoryTest {

	@Autowired
	private ICvProductSizesRepository repository;

	@Test
	void testFindProductSizesByManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductSizesByManufacturerEng(563l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(47l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("0.5");
	}

	@Test
	void testFindProductSizesByManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductSizesByManufacturerFrc(563l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(47l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("0.5");
	}

	@Test
	void testFindProductSizesByProductCategoryAndManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductSizesByProductCategoryAndManufacturerEng(40l, 585l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("L");
	}

	@Test
	void testFindProductSizesByProductCategoryAndManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductSizesByProductCategoryAndManufacturerFrc(40l, 585l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("G");
	}

	@Test
	void testFindProductSizesByProductCategoryEng() {
		List<Map<String, Object>> data = repository.findProductSizesByProductCategoryEng(40l);
		Assertions.assertThat(data.size()).isEqualTo(6);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("L");
	}

	@Test
	void testFindProductSizesByProductCategoryFrc() {
		List<Map<String, Object>> data = repository.findProductSizesByProductCategoryFrc(40l);
		Assertions.assertThat(data.size()).isEqualTo(6);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("G");
	}

	@Test
	void testFindProductSizesByProductTypeAndManufacturerEng() {
		List<Map<String, Object>> data = repository.findProductSizesByProductTypeAndManufacturerEng(8l, 568l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}

	@Test
	void testFindProductSizesByProductTypeAndManufacturerFrc() {
		List<Map<String, Object>> data = repository.findProductSizesByProductTypeAndManufacturerFrc(8l, 568l);
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}

	@Test
	void testFindProductSizesByProductTypeEng() {
		List<Map<String, Object>> data = repository.findProductSizesByProductTypeEng(8l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}

	@Test
	void testFindProductSizesByProductTypeFrc() {
		List<Map<String, Object>> data = repository.findProductSizesByProductTypeFrc(8l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}

	@Test
	void testFindProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductSizesEng();
		Assertions.assertThat(data.size()).isEqualTo(35);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}

	@Test
	void testFindProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductSizesFrc();
		Assertions.assertThat(data.size()).isEqualTo(35);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(8l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("M");
	}
}
