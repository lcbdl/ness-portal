package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CVPortalAnnouncements;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICVPortalAnnouncementsRepository extends JpaRepository<CVPortalAnnouncements, Long> {

	@Query("SELECT f FROM CVPortalAnnouncements f WHERE f.archivedFlag='N' AND (f.requestorId = ?1 OR f.requestorId IS NULL) ORDER BY f.announcementDate DESC")
	List<CVPortalAnnouncements> findAllByRequestorIdWithNull(Long requestorId);

}
