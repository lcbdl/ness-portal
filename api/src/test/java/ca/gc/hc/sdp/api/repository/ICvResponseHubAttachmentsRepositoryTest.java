package ca.gc.hc.sdp.api.repository;

import java.util.Collection;
import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql", "/response-hub-attachment.sql"})
public class ICvResponseHubAttachmentsRepositoryTest {

	@Autowired
	private ICvResponseHubAttachmentsRepository repository;

	@Test
	void testFindAllResponseHubAttachments() {
		List<CvResponseHubAttachments> data = repository.findAllResponseHubAttachments();
		Assertions.assertThat(data.size()).isEqualTo(19);
	}

	@Test
	void testGetEventFolder() {
		Collection<DocMgrFilesDTO> data = repository.getEventFolder(1l);
		Assertions.assertThat(data.size()).isEqualTo(1);
	}
}
