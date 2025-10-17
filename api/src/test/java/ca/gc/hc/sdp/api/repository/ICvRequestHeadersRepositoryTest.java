package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvRequestHeaders;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql", "/request-header.sql"})
public class ICvRequestHeadersRepositoryTest {

	@Autowired
	private ICvRequestHeadersRepository repository;

	@Test
	void testFindAllByRequestorId() {
		List<CvRequestHeaders> data = repository.findAllByRequestorId(4l);
		Assertions.assertThat(data.size()).isEqualTo(10);
	}
}
