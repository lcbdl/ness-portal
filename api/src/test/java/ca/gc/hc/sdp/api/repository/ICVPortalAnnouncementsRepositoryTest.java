package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CVPortalAnnouncements;

@DataJpaTest
@Sql({"/provinces-test-data.sql", "/requestor.sql", "/portal-announcement.sql"})
public class ICVPortalAnnouncementsRepositoryTest {

	@Autowired
	private ICVPortalAnnouncementsRepository repository;

	@Test
	void testFindAllByRequestorIdWithNull() {
		List<CVPortalAnnouncements> data = repository.findAllByRequestorIdWithNull(9l);
		Assertions.assertThat(data.size()).isEqualTo(1);
		CVPortalAnnouncements rec1 = data.stream().filter(item -> item.getAnnouncementId().equals(4l)).findFirst()
				.orElse(null);
		Assertions.assertThat(rec1.getAnnouncementTextEng())
				.isEqualTo("A new release is live with a number of exciting new features.");

	}
}
