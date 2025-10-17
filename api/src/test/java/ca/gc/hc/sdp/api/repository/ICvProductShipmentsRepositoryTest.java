package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;

@DataJpaTest
@Sql({"/product-shipments.sql"})
public class ICvProductShipmentsRepositoryTest {
	@Autowired
	private ICvProductShipmentsRepository repository;

	@Test
	void testCountByPtOgdId() {
		long count = repository.countByPtOgdId(51);
		Assertions.assertThat(count).isEqualTo(9);
	}

	@Test
	void testFilterAfterStart() {
		// This is not used anymore
	}

	@Test
	void testFilterBeforeEnd() {
		// This is not used anymore
	}

	@Test
	void testFilterBetween() {
		// This is not used anymore
	}

	@Test
	void testFindAllByPtOgdId() {
		// This is not used anymore
	}

	@Test
	void testFindDistinctFieldsEngByRequestorId() {
		// This is not used anymore
	}

	@Test
	void testFindDistinctFieldsFrcByRequestorId() {
		// This is not used anymore
	}

	@Test
	void testFindProductShipmentsVByRequestorId() {
		List<CvProductShipmentsV> data = repository.findProductShipmentsVByRequestorId(51l);
		Assertions.assertThat(data.size()).isEqualTo(9);
	}
}
