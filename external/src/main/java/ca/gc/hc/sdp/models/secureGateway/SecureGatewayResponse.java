package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class SecureGatewayResponse implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = -4803558895773280018L;

	private ServiceInfo serviceInfo;

	private PayloadInfo payloadInfo;

	private Payload payload;

	public ServiceInfo getServiceInfo() {
		return serviceInfo;
	}

	public void setServiceInfo(ServiceInfo serviceInfo) {
		this.serviceInfo = serviceInfo;
	}

	public PayloadInfo getPayloadInfo() {
		return payloadInfo;
	}

	public void setPayloadInfo(PayloadInfo payloadInfo) {
		this.payloadInfo = payloadInfo;
	}

	public Payload getPayload() {
		return payload;
	}

	public void setPayload(Payload payload) {
		this.payload = payload;
	}

}
