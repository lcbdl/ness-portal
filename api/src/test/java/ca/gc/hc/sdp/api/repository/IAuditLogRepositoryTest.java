package ca.gc.hc.sdp.api.repository;

import java.time.LocalDateTime;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;

import ca.gc.hc.sdp.api.entity.AuditLog;
import ca.gc.hc.sdp.common.dtos.AuditLogType;

@DataJpaTest
public class IAuditLogRepositoryTest {

	@Autowired
	private IAuditLogRepository repository;

	@Test
	public void testSave() {
		AuditLog auditLog = new AuditLog();
		auditLog.setLog("log message");
		auditLog.setLogTime(LocalDateTime.of(2024, 9, 1, 11, 11, 11));
		auditLog.setTraceId("fake trace id");
		auditLog.setType(AuditLogType.REQUEST);

		AuditLog saved = repository.save(auditLog);
		Assertions.assertThat(saved.getLogId()).isNotNull();

		Assertions.assertThat(repository.findAll().size()).isEqualTo(1);
	}
}
