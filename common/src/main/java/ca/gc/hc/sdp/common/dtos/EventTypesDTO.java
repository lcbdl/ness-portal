package ca.gc.hc.sdp.common.dtos;

import lombok.Data;

@Data
public class EventTypesDTO {
	private Long eventTypeId;
	private String eventTypeNameEng;
	private String eventTypeNameFrc;
	private String eventIcon;
}
