package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;

@DataJpaTest
@Sql("/request-attachment.sql")
public class ICvRequestAttachmentsRepositoryTest {

	@Autowired
	private ICvRequestAttachmentsRepository repository;

	@Test
	void testFindAllByRequestorId() {
		List<CvRequestAttachments> data = repository.findAllByRequestorId(6l);
		Assertions.assertThat(data.size()).isEqualTo(2);
	}

	@Test
	void testFindAllRequestAttachments() {
		List<CvRequestAttachments> data = repository.findAllRequestAttachments();
		Assertions.assertThat(data.size()).isEqualTo(2);
	}
}
