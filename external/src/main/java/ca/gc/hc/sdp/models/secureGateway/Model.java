package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class Model implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 968340548451214099L;

	private ReferenceObject referenceObject;

	private String apiVersion;

	private String entityType;

	public ReferenceObject getReferenceObject() {
		return referenceObject;
	}

	public void setReferenceObject(ReferenceObject referenceObject) {
		this.referenceObject = referenceObject;
	}

	public String getApiVersion() {
		return apiVersion;
	}

	public void setApiVersion(String apiVersion) {
		this.apiVersion = apiVersion;
	}

	public String getEntityType() {
		return entityType;
	}

	public void setEntityType(String entityType) {
		this.entityType = entityType;
	}
}
