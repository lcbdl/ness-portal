package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvRequestHeaderAttachments;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql", "/request-header.sql", "/request-header-attachment.sql"})
public class ICvRequestHeaderAttachmentsRepositoryTest {

	@Autowired
	private ICvRequestHeaderAttachmentsRepository repository;

	@Test
	void testFindAllByRequestorId() {
		List<CvRequestHeaderAttachments> data = repository.findAllByRequestorId(4);
		Assertions.assertThat(data.size()).isEqualTo(10);
	}
}
