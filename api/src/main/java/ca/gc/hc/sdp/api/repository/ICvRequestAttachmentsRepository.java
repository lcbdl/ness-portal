package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvRequestAttachments;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvRequestAttachmentsRepository extends JpaRepository<CvRequestAttachments, Long> {

	/*
	 * @Query("SELECT rh FROM CvRequestAttachments rh WHERE rh.cvRequests.cvRequestHeaders.cvRequestors.requestorId = ?1"
	 * ) public List<CvRequestAttachments> findAllByRequestorId(long requestorId);
	 */
	@Query("SELECT new CvRequestAttachments (requestAttachmentId, mimeType, characterSet, fileName, lastUpdateDate) FROM CvRequestAttachments rh")
	public List<CvRequestAttachments> findAllRequestAttachments();

	@Query("SELECT new CvRequestAttachments (requestAttachmentId, mimeType, characterSet, fileName, lastUpdateDate) FROM CvRequestAttachments rh WHERE rh.cvRequests.cvRequestHeaders.cvRequestors.requestorId = ?1 order by lastUpdateDate desc")
	public List<CvRequestAttachments> findAllByRequestorId(long requestorId);

}
