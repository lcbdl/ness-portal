package ca.gc.hc.sdp.common.dtos;

import java.time.LocalDate;

import com.fasterxml.jackson.annotation.JsonFormat;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class OrganizationsDTO {

	private Long orgId;
	private String orgShortNameEng;
	private String orgShortNameFrc;
	private String orgNameEng;
	private String orgNameFrc;
	private String orgRolePrefix;

	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate creationDate;
	private String createdBy;
	@JsonFormat(shape = JsonFormat.Shape.STRING, pattern = "yyyy-MM-dd")
	private LocalDate lastUpdateDate;
	private String lastUpdatedBy;
}
