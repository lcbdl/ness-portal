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
		"/product-size.sql", "/master-list-v-test-data.sql", "/product-attributes.sql", "/master-list-attributes.sql"})
public class ICvProductAttributesRepositoryTest {

	@Autowired
	private ICvProductAttributesRepository repository;

	@Test
	void testFindProductAttributesByManufacturersEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByManufacturersEng(Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByManufacturersFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByManufacturersFrc(Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndManufacturersEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndManufacturersEng(40l,
				Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndManufacturersFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndManufacturersFrc(40l,
				Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersEng(40l, Arrays.asList(4l),
						Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductQualitiesAndManufacturersFrc(40l, Arrays.asList(4l),
						Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndProductQualitiesEng(40l,
				Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndProductQualitiesFrc(40l,
				Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndManufacturersEng(40l, Arrays.asList(6l, 15l),
						Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndManufacturersFrc(40l, Arrays.asList(6l, 15l),
						Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersEng(40l,
						Arrays.asList(6l, 15l), Arrays.asList(4l), Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesAndManufacturersFrc(40l,
						Arrays.asList(6l, 15l), Arrays.asList(4l), Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesEng(40l,
						Arrays.asList(6l, 15l), Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductCategoryAndProductSizesAndProductQualitiesFrc(40l,
						Arrays.asList(6l, 15l), Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndProductSizesEng(40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(8l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryAndProductSizesFrc(40l,
				Arrays.asList(6l, 15l));
		Assertions.assertThat(data.size()).isEqualTo(8l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductCategoryEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryEng(40l);
		Assertions.assertThat(data.size()).isEqualTo(11l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductCategoryFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductCategoryFrc(40l);
		Assertions.assertThat(data.size()).isEqualTo(11l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductQualitiesAndManufacturersEng(Arrays.asList(4l), Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductQualitiesAndManufacturersFrc(Arrays.asList(4l), Arrays.asList(588l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductQualitiesEng(Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductQualitiesFrc(Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductSizesAndManufacturersEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesAndManufacturersEng(
				Arrays.asList(5l, 6l, 17l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductSizesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesAndManufacturersFrc(
				Arrays.asList(5l, 6l, 17l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductSizesAndProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersEng(Arrays.asList(5l, 6l, 17l),
						Arrays.asList(4l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(2l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductSizesAndProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductSizesAndProductQualitiesAndManufacturersFrc(Arrays.asList(5l, 6l, 17l),
						Arrays.asList(4l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(2l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesAndProductQualitiesEng(
				Arrays.asList(5l, 6l, 17l), Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(6l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesAndProductQualitiesFrc(
				Arrays.asList(5l, 6l, 17l), Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(6l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesEng(Arrays.asList(5l, 6l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductSizesFrc(Arrays.asList(5l, 6l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndManufacturersEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndManufacturersEng(7l,
				Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(4l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndManufacturersFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndManufacturersFrc(7l,
				Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(4l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersEng(7l, Arrays.asList(4l),
						Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductQualitiesAndManufacturersFrc(7l, Arrays.asList(4l),
						Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndProductQualitiesEng(7l,
				Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndProductQualitiesFrc(7l,
				Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndManufacturersEng(7l, Arrays.asList(5l, 6l, 17l),
						Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndManufacturersFrc(7l, Arrays.asList(5l, 6l, 17l),
						Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(3l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersEng(7l,
						Arrays.asList(5l, 6l, 17l), Arrays.asList(4l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(2l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesAndManufacturersFrc(7l,
						Arrays.asList(5l, 6l, 17l), Arrays.asList(4l), Arrays.asList(524l, 588l, 638l));
		Assertions.assertThat(data.size()).isEqualTo(2l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndProductQualitiesEng() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesEng(7l, Arrays.asList(5l, 6l, 17l),
						Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(6l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesAndProductQualitiesFrc() {
		List<Map<String, Object>> data = repository
				.findProductAttributesByProductTypeAndProductSizesAndProductQualitiesFrc(7l, Arrays.asList(5l, 6l, 17l),
						Arrays.asList(4l));
		Assertions.assertThat(data.size()).isEqualTo(6l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndProductSizesEng(7l,
				Arrays.asList(5l, 6l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeAndProductSizesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeAndProductSizesFrc(7l,
				Arrays.asList(5l, 6l, 17l));
		Assertions.assertThat(data.size()).isEqualTo(7l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesByProductTypeEng() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeEng(7l);
		Assertions.assertThat(data.size()).isEqualTo(12l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesByProductTypeFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesByProductTypeFrc(7l);
		Assertions.assertThat(data.size()).isEqualTo(12l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}

	@Test
	void testFindProductAttributesEng() {
		List<Map<String, Object>> data = repository.findProductAttributesEng();
		Assertions.assertThat(data.size()).isEqualTo(12l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRARED");
	}

	@Test
	void testFindProductAttributesFrc() {
		List<Map<String, Object>> data = repository.findProductAttributesFrc();
		Assertions.assertThat(data.size()).isEqualTo(12l);
		Map<String, Object> map1 = data.stream().filter(item -> item.get("id").equals(10l)).findFirst().orElse(null);
		Assertions.assertThat(map1).isNotNull();
		Assertions.assertThat(map1.get("value")).isEqualTo("INFRAROUGE");
	}
}
