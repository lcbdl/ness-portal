package ca.gc.hc.sdp.api.repository;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvDocFolders;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql", "/event-types.sql", "/doc-folder.sql"})
public class ICvDocFolderRepositoryTest {
	@Autowired
	private ICvDocFoldersRepository repository;

	@Test
	void testFindAllByStatus() {
		List<CvDocFolders> data = repository.findAllByStatus(new int[]{1});
		assertThat(data.size()).isEqualTo(7);
		long count = data.stream().filter((d) -> "Earthquake".equals(d.getDocmgrFolderNameEng())).count();
		assertThat(count).isEqualTo(1);
	}
}
