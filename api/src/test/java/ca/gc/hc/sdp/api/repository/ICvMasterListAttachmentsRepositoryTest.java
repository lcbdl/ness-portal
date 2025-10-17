package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvMasterListAttachments;

@DataJpaTest
@Sql({"/asset-type-test-data.sql", "/product-qualities.sql", "/product-categories.sql", "/manufacturer-test-data.sql",
		"/product-size.sql", "/master-list-v-test-data.sql", "/master-list-attachments.sql"})
public class ICvMasterListAttachmentsRepositoryTest {
	@Autowired
	private ICvMasterListAttachmentsRepository repository;

	@Test
	void testFindAllExceptFileByMasterListId() {
		List<CvMasterListAttachments> data = repository.findAllExceptFileByMasterListId(89);
		Assertions.assertThat(data.size()).isEqualTo(1);
		Assertions.assertThat(data.get(0).getFileName()).isEqualTo("PHAC Info test.docx");
	}
}
