package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import ca.gc.hc.sdp.api.entity.CvResponseHubAttachments;
import ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO;
import ca.gc.hc.sdp.common.dtos.FileFolderStatDTO;

@Repository
public interface ICvResponseHubAttachmentsRepository extends JpaRepository<CvResponseHubAttachments, Long> {

	public List<CvResponseHubAttachments> findByEventId(Long eventId);

	@Query("SELECT new CvResponseHubAttachments (attachmentId, mimeType, characterSet, fileName, lastUpdateDate, eventId) FROM CvResponseHubAttachments rh")
	public List<CvResponseHubAttachments> findAllResponseHubAttachments();

	@Query("SELECT a FROM CvResponseHubAttachments a WHERE a.eventId = :eventId ORDER BY LOWER(a.fileName) ASC")
	Page<CvResponseHubAttachments> findByEventIdOrderByFileNameIgnoreCaseAsc(@Param("eventId") Long eventId,
			Pageable pageable);

	@Query("SELECT a FROM CvResponseHubAttachments a WHERE a.eventId = :eventId ORDER BY LOWER(a.fileName) DESC")
	Page<CvResponseHubAttachments> findByEventIdOrderByFileNameIgnoreCaseDesc(@Param("eventId") Long eventId,
			Pageable pageable);

	@Query(name = "querySummaryFieldsForEventFolder", nativeQuery = true)
	public List<DocMgrFilesDTO> getSummaryFieldsForEventFolder();

	@Query(name = "querySummaryFieldForEventFolderByFolderId", nativeQuery = true)
	public List<DocMgrFilesDTO> getSummaryFieldForEventFolder(@Param("folderId") final Long folderId);

	@Query("SELECT new ca.gc.hc.sdp.common.dtos.DocMgrFilesDTO(" + "ra.eventId, " + "count(*) ) "
			+ "from CvResponseHubAttachments ra " + "where ra.eventId = :folderId " + "group by ra.eventId ")
	public List<DocMgrFilesDTO> getEventFolder(@Param("folderId") final Long folderId);

	@Query(value = "select docmgr_folder_id as folderId, count(*) as fileNumber from cv_response_hub_attachments group by docmgr_folder_id", nativeQuery = true)
	public List<FileFolderStatDTO> getSummaryForEventFolder();

}
