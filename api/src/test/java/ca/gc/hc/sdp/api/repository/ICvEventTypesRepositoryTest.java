package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvEventTypes;

@DataJpaTest
@Sql({"/event-types.sql"})
public class ICvEventTypesRepositoryTest {

	@Autowired
	private ICvEventTypesRepository repository;

	@Test
	void testGetAllEventTypes() {
		List<CvEventTypes> data = repository.findAll();
		Assertions.assertThat(data.size()).isEqualTo(14);
	}
}
