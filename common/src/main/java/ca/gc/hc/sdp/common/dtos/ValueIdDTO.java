package ca.gc.hc.sdp.common.dtos;

public class ValueIdDTO {
	private String value = "";
	private String id = "";
	private Integer sortPriority = -1;

	public ValueIdDTO() {

	}

	public ValueIdDTO(String value, String id) {
		this.value = value;
		this.id = id;
	}

	public ValueIdDTO(String value, String id, Integer sortPriority) {
		this.value = value;
		this.id = id;
		this.sortPriority = sortPriority;
	}

	public String getValue() {
		return value;
	}

	public void setValue(String value) {
		this.value = value;
	}

	public String getId() {
		return id;
	}

	public void setId(String id) {
		this.id = id;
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
		result = prime * result + ((value == null) ? 0 : value.hashCode());
		result = prime * result + ((id == null) ? 0 : id.hashCode());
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
		ValueIdDTO other = (ValueIdDTO) obj;
		if (value == null) {
			if (other.value != null)
				return false;
		} else if (!value.equals(other.value))
			return false;
		if (id == null) {
			if (other.id != null)
				return false;
		} else if (!id.equals(other.id))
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
		ret.append(value).append("|").append(id);
		return ret.toString();

	}
}
