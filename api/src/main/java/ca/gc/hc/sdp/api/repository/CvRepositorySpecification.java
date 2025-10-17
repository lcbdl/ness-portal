package ca.gc.hc.sdp.api.repository;

import static ca.gc.hc.sdp.common.constants.CommonConstants.FIELD_SHIPPED_DATE;
import static ca.gc.hc.sdp.common.constants.CommonConstants.FIELD_SUBMISSION_DATE;
import ca.gc.hc.sdp.api.entity.CvProductShipmentsV;
import ca.gc.hc.sdp.api.entity.CvStopshipRequestsV;
import java.time.LocalDate;
import java.time.ZoneId;
import java.time.Year;
import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import javax.persistence.criteria.Predicate;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.data.domain.Example;
import org.springframework.data.jpa.convert.QueryByExamplePredicateBuilder;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Component;

@Component
public class CvRepositorySpecification {
	protected static final Logger log = LoggerFactory.getLogger(CvRepositorySpecification.class);

	public Specification<CvProductShipmentsV> getProductShippedSpecFromDatesAndExample(Date from, Date to,
			Example<CvProductShipmentsV> example) {
		Specification<CvProductShipmentsV> spec = null;
		int year = Year.now().getValue();
		log.debug("Year [" + year + "]");
		ZoneId defaultZoneId = ZoneId.systemDefault();
		LocalDate localDate = LocalDate.of(year, 1, 1);
		if (from == null && to == null) {
			from = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
			spec = (Specification<CvProductShipmentsV>) findAllGreaterThanEqualStartDate(from, FIELD_SHIPPED_DATE,
					example);
		} else {
			spec = (Specification<CvProductShipmentsV>) findAllBetweenDates(from, to, FIELD_SHIPPED_DATE, example);
		}

		return spec;
	}

	public Specification<CvStopshipRequestsV> getStopShipSpecFromDatesAndExample(Date from, Date to,
			Example<CvStopshipRequestsV> example) {
		Specification<CvStopshipRequestsV> spec = null;
		int year = Year.now().getValue();
		log.debug("Year [" + year + "]");
		ZoneId defaultZoneId = ZoneId.systemDefault();
		LocalDate localDate = LocalDate.of(year, 1, 1);
		if (from == null && to == null) {
			from = Date.from(localDate.atStartOfDay(defaultZoneId).toInstant());
			spec = (Specification<CvStopshipRequestsV>) findAllGreaterThanEqualStartDate(from, FIELD_SUBMISSION_DATE,
					example);
		} else {
			spec = (Specification<CvStopshipRequestsV>) findAllBetweenDates(from, to, FIELD_SUBMISSION_DATE, example);
		}

		return spec;
	}

	public Specification<?> findAllBetweenDates(Date from, Date to, String fieldName, Example example) {
		log.debug(fieldName + " between [" + from + "," + to + "]");
		return (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();
			if (from != null)
				predicates.add(builder.greaterThanOrEqualTo(root.get(fieldName), from));
			if (to != null)
				predicates.add(builder.lessThanOrEqualTo(root.get(fieldName), to));
			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));
			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	private Specification<?> findAllGreaterThanEqualStartDate(Date from, String fieldName, Example example) {
		return (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();
			predicates.add(builder.greaterThanOrEqualTo(root.get(fieldName), from));
			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));
			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

	private Specification<?> findAllLessThanEqualEndDate(Date to, String fieldName, Example example) {
		return (root, query, builder) -> {
			final List<Predicate> predicates = new ArrayList<>();
			predicates.add(builder.lessThanOrEqualTo(root.get(fieldName), to));
			predicates.add(QueryByExamplePredicateBuilder.getPredicate(root, builder, example));
			return builder.and(predicates.toArray(new Predicate[predicates.size()]));
		};
	}

}