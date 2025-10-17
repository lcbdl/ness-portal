package ca.gc.hc.sdp.common.dtos;

import java.io.Serializable;
import java.util.List;
import lombok.Data;

@Data
public class DashboardKpisDTO implements Serializable {

	private static final long serialVersionUID = -8132239722297105387L;
	private String productsShipped;
	private String shipmentsInLast30Days;
	private String upcomingAllocations;
	private String activeStopShipments;
	private List<PortalAnnouncementsDTO> announcements;

}
