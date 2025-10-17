package ca.gc.hc.sdp.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.gc.hc.sdp.api.entity.AuditLog;

public interface IAuditLogRepository extends JpaRepository<AuditLog, Long> {

}
