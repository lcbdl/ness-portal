package ca.gc.hc.sdp.api.repository;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

import ca.gc.hc.sdp.api.entity.CvDocFolders;

public interface ICvDocFoldersRepository extends JpaRepository<CvDocFolders, Long> {

	@Query("SELECT new CvDocFolders (vnts.docmgrFolderId, vnts.docmgrFolderNameEng, vnts.docmgrFolderNameFrc, vnts.status, vnts.creationDate, vnts.lastUpdateDate, vnts.cvEventTypes) FROM CvDocFolders vnts inner join vnts.cvEventTypes WHERE vnts.status in (?1) order by vnts.status, vnts.docmgrFolderId")
	public List<CvDocFolders> findAllByStatus(int[] status);

	public List<CvDocFolders> findAllByOrderByDocmgrFolderIdAsc();

}
