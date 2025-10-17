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
public class ICvManufacturersRepositoryTest {

	@Autowired
	private ICvManufacturersRepository repository;

	@Test
	void testFindManufacturersByProductCategoryAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryAndProductQualitiesEng(49,
				Arrays.asList(7l, 8l, 9l));
		Assertions.assertThat(data.size()).isEqualTo(10);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(568l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("AMD MEDICOM");
	}

	@Test
	void testFindManufacturersByProductCategoryAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryAndProductQualitiesFrc(49l,
				Arrays.asList(7l, 8l, 9l));
		Assertions.assertThat(data.size()).isEqualTo(10);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(568l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("AMD MEDICOM (FR)");
	}

	@Test
	void testFindManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository
				.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesEng(39l,
						Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(2l));
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository
				.findManufacturersByProductCategoryAndProductSizesAndProductQualitiesFrc(39l,
						Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(2l));
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductCategoryAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryAndProductSizesEng(39l,
				Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductCategoryAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryAndProductSizesFrc(39l,
				Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(2);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductCategoryEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryEng(39l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductCategoryFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductCategoryFrc(39l);
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductQualitiesEng(Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(21);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductQualitiesFrc(Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(21);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductSizesAndProductQualitiesEng(
				Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(20);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductSizesAndProductQualitiesFrc(
				Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(20);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductSizesEng() {
		List<Map<String, Object>> data = repository
				.findManufacturersByProductSizesEng(Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(43);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductSizesFrc() {
		List<Map<String, Object>> data = repository
				.findManufacturersByProductSizesFrc(Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(43);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductQualitiesEng(7,
				Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(21);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductQualitiesFrc(7,
				Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(21);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductSizesAndProductQualitiesEng(
				7, Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(20);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductSizesAndProductQualitiesFrc(
				7, Arrays.asList(6l, 8l, 14l, 15l, 17l), Arrays.asList(1l, 2l, 5l));
		Assertions.assertThat(data.size()).isEqualTo(20);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductSizesEng(7,
				Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(30);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductTypeAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeAndProductSizesFrc(7,
				Arrays.asList(6l, 8l, 14l, 15l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(30);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersByProductTypeEng() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeEng(7);
		Assertions.assertThat(data.size()).isEqualTo(64);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersByProductTypeFrc() {
		List<Map<String, Object>> data = repository.findManufacturersByProductTypeFrc(7);
		Assertions.assertThat(data.size()).isEqualTo(64);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}

	@Test
	void testFindManufacturersEng() {
		List<Map<String, Object>> data = repository.findManufacturersEng();
		Assertions.assertThat(data.size()).isEqualTo(151);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2)");
	}

	@Test
	void testFindManufacturersFrc() {
		List<Map<String, Object>> data = repository.findManufacturersFrc();
		Assertions.assertThat(data.size()).isEqualTo(151);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(541l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("8010101 (2) FR");
	}
}
