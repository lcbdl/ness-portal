package ca.gc.hc.sdp.api.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;

import ca.gc.hc.sdp.api.entity.CvEventTypes;
import ca.gc.hc.sdp.api.repository.ICvEventTypesRepository;
import ca.gc.hc.sdp.common.dtos.EventTypesDTO;
import org.springframework.stereotype.Service;

@Service
public class CvEventTypesService extends BaseService implements ICvEventTypesService {

	@Autowired
	ICvEventTypesRepository iCvEventTypesRepository;

	@Override
	@Transactional
	public List<EventTypesDTO> getAllEventTypes() {
		List<EventTypesDTO> eventTypesDTOs = new ArrayList<EventTypesDTO>();
		List<CvEventTypes> cvEventTypes = iCvEventTypesRepository.findAll();
		cvEventTypes.stream().forEach(elem -> eventTypesDTOs.add(convert(elem)));
		return eventTypesDTOs;
	}

	private EventTypesDTO convert(CvEventTypes cvEventTypes) {
		EventTypesDTO eventTypesDTO = new EventTypesDTO();
		eventTypesDTO.setEventTypeId(cvEventTypes.getEventTypeId());
		eventTypesDTO.setEventTypeNameEng(cvEventTypes.getEventTypeNameEng());
		eventTypesDTO.setEventTypeNameFrc(cvEventTypes.getEventTypeNameFrc());
		byte[] eventIcon = cvEventTypes.getEventIcon();
		if (eventIcon != null && eventIcon.length > 0)
			eventTypesDTO.setEventIcon(new String(eventIcon));
		else
			eventTypesDTO.setEventIcon(null);
		return eventTypesDTO;
	}

}
