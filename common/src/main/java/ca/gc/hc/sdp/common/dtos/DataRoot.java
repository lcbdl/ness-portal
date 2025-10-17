package ca.gc.hc.sdp.common.dtos;

import java.util.List;
import lombok.Data;

@Data
public class DataRoot<E> {
	public List<E> data;
}
