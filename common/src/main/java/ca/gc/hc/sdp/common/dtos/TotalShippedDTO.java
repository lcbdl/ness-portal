package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class TotalShippedDTO {

	private String ftpDescription;
	private List<TotalShippedTableDTO> totalShippedTableDTOList;

}
