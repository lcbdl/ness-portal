package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvFutureShipmentsV;

@DataJpaTest
@Sql({"/future-shipments.sql"})
public class ICvFutureShipmentsVRepositoryTest {

	@Autowired
	private ICvFutureShipmentsVRepository repository;

	@Test
	void testCountByRequestorId() {
		long count = repository.countByRequestorId(4l);
		Assertions.assertThat(count).isEqualTo(12);
	}

	@Test
	void testFindFutureShipmentsByRequestorId() {
		List<CvFutureShipmentsV> data = repository.findFutureShipmentsByRequestorId(4);
		Assertions.assertThat(data.size()).isEqualTo(12);
	}
}
