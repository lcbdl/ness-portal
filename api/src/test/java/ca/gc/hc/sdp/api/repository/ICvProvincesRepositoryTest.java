package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvProvinces;

@DataJpaTest()
@Sql({"/provinces-test-data.sql"})
public class ICvProvincesRepositoryTest {

	@Autowired
	ICvProvincesRepository provincesRepository;

	@Test
	public void testInitContext() {
		Assertions.assertThat(provincesRepository).isNotNull();
	}

	@Test
	public void testFindAllProvince() {
		List<CvProvinces> data = provincesRepository.findAll();
		Assertions.assertThat(data.size()).isEqualTo(15);
	}
}
