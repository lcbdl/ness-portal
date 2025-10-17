package ca.gc.hc.sdp.api.repository;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNotNull;
import static org.junit.jupiter.api.Assertions.assertArrayEquals;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;
import org.springframework.test.context.jdbc.SqlConfig;

@DataJpaTest
@Sql(config = @SqlConfig(encoding = "utf-8"), value = {"/asset-type-test-data.sql", "/product-qualities.sql",
		"/product-categories.sql", "/manufacturer-test-data.sql", "/product-size.sql", "/master-list-v-test-data.sql"}

)
public class ICvAssetTypesRepositoryTest {

	@Autowired
	ICvAssetTypesRepository repository;

	@Test
	void testFindProductTypesByManufacturerIdEng() {
		List<Map<String, Object>> result = repository.findProductTypesByManufacturerIdEng(511);
		assertEquals(1l, result.size());
		Map<String, Object> map1 = result.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		assertNotNull(map1);
		assertEquals("Other", map1.get("value"));
	}

	@Test
	void testFindProductTypesByManufacturerIdFrc() {
		List<Map<String, Object>> result = repository.findProductTypesByManufacturerIdFrc(511);
		assertEquals(1l, result.size());
		Map<String, Object> map1 = result.stream().filter(item -> item.get("id").equals(6l)).findFirst().orElse(null);
		assertNotNull(map1);
		assertEquals("Autres", map1.get("value"));
	}

	@Test
	void testFindProductTypesEng() {
		List<Map<String, Object>> result = repository.findProductTypesEng();
		Object[] ids = result.stream().map(item -> item.get("id")).collect(Collectors.toSet()).toArray();
		Object[] values = result.stream().map(item -> (String) item.get("value")).collect(Collectors.toSet()).toArray();
		System.out.println(ids);
		assertArrayEquals(new Long[]{1l, 3l, 4l, 6l, 7l, 8l, 9l, 10l, 11l, 12l, 14l, 20l, 24l, 26l, 29l}, ids);
		assertEquals("Cleaning Products", values[0]);
	}

	@Test
	void testFindProductTypesFrc() {
		List<Map<String, Object>> result = repository.findProductTypesFrc();
		Object[] ids = result.stream().map(item -> item.get("id")).collect(Collectors.toSet()).toArray();
		Object[] values = result.stream().map(item -> (String) item.get("value")).collect(Collectors.toSet()).toArray();
		assertArrayEquals(new Long[]{1l, 3l, 4l, 6l, 7l, 8l, 9l, 10l, 11l, 12l, 14l, 20l, 24l, 26l, 29l}, ids);
		assertEquals("Produits nettoyants", values[0]);
	}
}
