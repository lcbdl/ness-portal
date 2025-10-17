package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestStatuses;
import java.util.Optional;

public interface ICvStopshipRequestStatusesService {

	Optional<CvStopshipRequestStatuses> findById(final Long id);
}
