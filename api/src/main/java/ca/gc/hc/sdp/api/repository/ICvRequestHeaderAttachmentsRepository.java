package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequestHeaderAttachments;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvRequestHeaderAttachmentsRepository extends JpaRepository<CvRequestHeaderAttachments, Long> {

	@Query("SELECT rh FROM CvRequestHeaderAttachments rh WHERE rh.cvRequestHeaders.cvRequestors.requestorId = ?1")
	public List<CvRequestHeaderAttachments> findAllByRequestorId(long requestorId);

	/*
	 * @Query("SELECT new CvRequestHeaderAttachments (requestHeaderAttachmentId, mimeType, characterSet, fileName) FROM CvRequestHeaderAttachments rh WHERE rh.cvRequestHeaders.cvRequestors.requestorId = ?1"
	 * ) public List<CvRequestHeaderAttachments> findAllByRequestorId(long
	 * requestorId);
	 */

}
