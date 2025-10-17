package ca.gc.hc.sdp.api.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import ca.gc.hc.sdp.api.entity.CvEventTypes;

public interface ICvEventTypesRepository extends JpaRepository<CvEventTypes, Long> {

}
