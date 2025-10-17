package ca.gc.hc.sdp.api.repository;

import static org.junit.Assert.assertEquals;

import java.util.List;

import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvCurrentAllocationsV;

@DataJpaTest
@Sql({"/current-allocation-test-data.sql"})
public class ICvCurrentAllocationsVRepositoryTest {

	@Autowired
	ICvCurrentAllocationsVRepository repository;

	@Test
	void testFindAllCurrentAllocationsV() {
		List<CvCurrentAllocationsV> result = repository.findAllCurrentAllocationsV();
		assertEquals(10, result.size());
	}

	@Test
	void testFindAll() {
		List<CvCurrentAllocationsV> result = repository.findAll();
		assertEquals(10, result.size());
	}

	@Test
	void testCount() {
		long result = repository.count();
		assertEquals(10, result);
	}
}
