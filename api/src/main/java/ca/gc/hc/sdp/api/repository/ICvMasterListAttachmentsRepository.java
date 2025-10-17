package ca.gc.hc.sdp.api.repository;

import ca.gc.hc.sdp.api.entity.CvMasterListAttachments;
import java.util.List;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface ICvMasterListAttachmentsRepository extends JpaRepository<CvMasterListAttachments, Long> {

	@Query("SELECT new CvMasterListAttachments (attachmentId, masterListId, fileType,\r\n"
			+ "      fileSize, mimeType, characterSet, fileName, labelEng,\r\n"
			+ "      labelFrc, descriptionEng, descriptionFrc) FROM CvMasterListAttachments m WHERE m.masterListId = ?1")
	List<CvMasterListAttachments> findAllExceptFileByMasterListId(long masterListId);

}
