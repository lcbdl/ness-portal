package ca.gc.hc.sdp.api.repository;

import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.jdbc.Sql;

import ca.gc.hc.sdp.api.entity.CvDashboardKpisV;

@DataJpaTest
@Sql("/dashboard-kpis.sql")
public class ICvDashboardKpisVRepositoryTest {
	@Autowired
	private ICvDashboardKpisVRepository repository;

	@Test
	void testFindCvDashboardKpisByRequestorId() {
		CvDashboardKpisV data = repository.findCvDashboardKpisByRequestorId(6l);
		Assertions.assertNotNull(data);
		Assertions.assertEquals(data.getTotalProductShipped(), 1496202);
	}
}
