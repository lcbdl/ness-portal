package ca.gc.hc.sdp.common.dtos;

import java.util.Date;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class ProvincesDTO {

	private Long provinceId;
	private String provinceShortNameEng;
	private String provinceShortNameFrc;
	private String provinceNameEng;
	private String provinceNameFrc;
	private String countryEng;
	private String countryFrc;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date creationDate;
	private String createdBy;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private Date lastUpdateDate;
	private String lastUpdatedBy;

	private OrganizationsDTO wmsOrganization;

}
