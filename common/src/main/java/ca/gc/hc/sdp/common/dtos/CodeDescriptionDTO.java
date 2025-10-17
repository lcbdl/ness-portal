package ca.gc.hc.sdp.common.dtos;

public class CodeDescriptionDTO {
	private String code = "";
	private String description = "";
	private Integer sortPriority = -1;

	public CodeDescriptionDTO() {

	}

	public CodeDescriptionDTO(String code, String description) {
		this.code = code;
		this.description = description;
	}

	public CodeDescriptionDTO(String code, String description, Integer sortPriority) {
		this.code = code;
		this.description = description;
		this.sortPriority = sortPriority;
	}

	public String getCode() {
		return code;
	}

	public void setCode(String code) {
		this.code = code;
	}

	public String getDescription() {
		return description;
	}

	public void setDescription(String description) {
		this.description = description;
	}

	public Integer getSortPriority() {
		return sortPriority;
	}

	public void setSortPriority(Integer sortPriority) {
		this.sortPriority = sortPriority;
	}

	@Override
	public int hashCode() {
		final int prime = 31;
		int result = 1;
		result = prime * result + ((code == null) ? 0 : code.hashCode());
		result = prime * result + ((description == null) ? 0 : description.hashCode());
		result = prime * result + ((sortPriority == null) ? 0 : sortPriority.hashCode());
		return result;
	}

	@Override
	public boolean equals(Object obj) {
		if (this == obj)
			return true;
		if (obj == null)
			return false;
		if (getClass() != obj.getClass())
			return false;
		CodeDescriptionDTO other = (CodeDescriptionDTO) obj;
		if (code == null) {
			if (other.code != null)
				return false;
		} else if (!code.equals(other.code))
			return false;
		if (description == null) {
			if (other.description != null)
				return false;
		} else if (!description.equals(other.description))
			return false;
		if (sortPriority == null) {
			if (other.sortPriority != null)
				return false;
		} else if (!sortPriority.equals(other.sortPriority))
			return false;
		return true;
	}

	public String toString() {
		StringBuilder ret = new StringBuilder();
		ret.append(code).append("|").append(description);
		return ret.toString();

	}
}
