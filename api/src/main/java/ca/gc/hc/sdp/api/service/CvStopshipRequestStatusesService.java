package ca.gc.hc.sdp.api.service;

import ca.gc.hc.sdp.api.entity.CvStopshipRequestStatuses;
import ca.gc.hc.sdp.api.repository.ICvStopshipRequestStatusesRepository;
import java.util.Optional;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class CvStopshipRequestStatusesService extends BaseService implements ICvStopshipRequestStatusesService {

	@Autowired
	private ICvStopshipRequestStatusesRepository iCvStopshipRequestStatusesRepository;

	@Override
	public Optional<CvStopshipRequestStatuses> findById(final Long id) {
		return this.iCvStopshipRequestStatusesRepository.findById(id);
	}
}
