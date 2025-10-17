package ca.gc.hc.sdp.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.gc.hc.sdp.api.entity.WmsOrganizations;

public interface IWmsOrganizationRepository extends JpaRepository<WmsOrganizations, Long> {

}
