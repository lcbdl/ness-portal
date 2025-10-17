package ca.gc.hc.sdp.api.service;

import java.text.ParseException;

import java.util.List;

import org.springframework.stereotype.Service;

import ca.gc.hc.sdp.common.dtos.EventTypesDTO;

@Service
public interface ICvEventTypesService {
	List<EventTypesDTO> getAllEventTypes() throws ParseException;
}
