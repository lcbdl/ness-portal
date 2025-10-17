package ca.gc.hc.sdp.api.repository;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import ca.gc.hc.sdp.api.entity.WmsDeliverySiteAttachment;

public interface IWmsDeliverySiteAttachmentRepository extends JpaRepository<WmsDeliverySiteAttachment, Long> {

	@Query("SELECT new WmsDeliverySiteAttachment(d.attachmentId, d.mimeType, d.characterSet, "
			+ "d.fileName, d.fileSize, d.notes, d.creationDate, d.createdBy, d.lastUpdateDate, d.lastUpdatedBy) "
			+ "FROM WmsDeliverySiteAttachment d WHERE d.deliverySite.id = :deliverySiteId")
	List<WmsDeliverySiteAttachment> findByDeliverySiteIdWithoutContent(@Param("deliverySiteId") Long deliverySiteId);

	@Query("SELECT dsa FROM WmsDeliverySiteAttachment dsa LEFT JOIN FETCH dsa.deliverySite where dsa.deliverySite.deliverySiteId=:deliverySiteId and dsa.attachmentId=:attachmentId")
	Optional<WmsDeliverySiteAttachment> findByDeliverySiteIdAndId(@Param("deliverySiteId") Long deliverySiteId,
			@Param("attachmentId") Long attachmentId);

}
