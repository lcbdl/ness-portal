package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvRequestors;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql"})
public class ICvRequestorsRepositoryTest {

	@Autowired
	private ICvRequestorsRepository repository;

	@Test
	void testFindAllVisibleByOrderByRequestorNameEngAsc() {
		List<CvRequestors> data = repository.findAllVisibleByOrderByRequestorNameEngAsc();
		Assertions.assertThat(data.size()).isEqualTo(0);
	}

	@Test
	void testFindAllVisibleByOrderByRequestorNameFrcAsc() {
		List<CvRequestors> data = repository.findAllVisibleByOrderByRequestorNameFrcAsc();
		Assertions.assertThat(data.size()).isEqualTo(0);
	}
}
