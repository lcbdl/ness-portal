package ca.gc.hc.sdp.api.entity;

import java.io.Serializable;
import javax.persistence.Basic;
import javax.persistence.Cacheable;
import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;
import lombok.Data;
import org.hibernate.annotations.Cache;
import org.hibernate.annotations.CacheConcurrencyStrategy;
import org.hibernate.annotations.Immutable;

@Data
@Entity
@Table(name = "CV_DASHBOARD_KPIS_V")
@Cacheable
@Cache(usage = CacheConcurrencyStrategy.READ_WRITE)
@Immutable
public class CvDashboardKpisV implements Serializable {

	private static final long serialVersionUID = -1528727118623357765L;

	@Id
	@GeneratedValue(strategy = GenerationType.IDENTITY)
	@Column(name = "REQUESTOR_ID", nullable = false, precision = 0)
	private Long requestorId;

	@Basic
	@Column(name = "REQUESTOR_NAME_ENG", nullable = true, length = 250)
	private String requestorEng;
	@Basic
	@Column(name = "REQUESTOR_NAME_FRC", nullable = true, length = 250)
	private String requestorFrc;

	@Basic
	@Column(name = "TOTAL_BP_SHIPPED", nullable = true, precision = 0)
	private Long totalBpShipped;

	@Basic
	@Column(name = "TOTAL_RFA_SHIPPED", nullable = true, precision = 0)
	private Long totalRfaShipped;

	@Basic
	@Column(name = "TOTAL_PRODUCT_SHIPPED", nullable = true, precision = 0)
	private Long totalProductShipped;

	@Basic
	@Column(name = "SHIPMENTS_IN_LAST_30_DAYS", nullable = true, precision = 0)
	private Long shipmentsInLast30Days;

	@Basic
	@Column(name = "COMPLETE_ALLOCATIONS", nullable = true, precision = 0)
	private Long completeAllocations;

	@Basic
	@Column(name = "NEWLY_ADDED_ALLOCATIONS", nullable = true, precision = 0)
	private Long newlyAddedAllocations;

	@Basic
	@Column(name = "FORECAST_ITEM_ALLOCATIONS", nullable = true, precision = 0)
	private Long forcastItemAllocations;

	@Basic
	@Column(name = "SHIPPED_ORDERED_ALLOCATIONS", nullable = true, precision = 0)
	private Long shippedOrderedAllocations;

	@Basic
	@Column(name = "UPCOMING_ALLOCATIONS", nullable = true, precision = 0)
	private Long upcomingAllocations;

	@Basic
	@Column(name = "ACTIVE_STOP_SHIPMENTS", nullable = true, precision = 0)
	private Long activeStopShipments;

}
