package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class ServiceInfo implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -8054250639200473849L;

	private String name;

	private String version;

	private String serviceCacheTimestamp;

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getVersion() {
		return version;
	}

	public void setVersion(String version) {
		this.version = version;
	}

	public String getServiceCacheTimestamp() {
		return serviceCacheTimestamp;
	}

	public void setServiceCacheTimestamp(String serviceCacheTimestamp) {
		this.serviceCacheTimestamp = serviceCacheTimestamp;
	}

}
