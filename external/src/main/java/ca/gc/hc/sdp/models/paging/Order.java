package ca.gc.hc.sdp.models.paging;

import lombok.*;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Order {

	private String column;
	private Direction dir;

}
