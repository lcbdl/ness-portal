package ca.gc.hc.sdp.api.audit;

import org.hibernate.envers.RevisionListener;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.cloud.sleuth.Tracer;

import ca.gc.hc.sdp.api.entity.RevInfo;

public class UserRevisionListener implements RevisionListener {
	@Autowired
	Tracer tracer;

	@Override
	public void newRevision(Object revisionEntity) {
		String traceId = tracer.currentTraceContext().context().traceId();
		RevInfo revInfo = (RevInfo) revisionEntity;
		revInfo.setTraceId(traceId);
	}

}
