package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class Payload implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 786535594951026724L;

	private Model model;

	private ErrorModel errorModel;

	public Model getModel() {
		return model;
	}

	public void setModel(Model model) {
		this.model = model;
	}

	public ErrorModel getErrorModel() {
		return errorModel;
	}

	public void setErrorModel(ErrorModel errorModel) {
		this.errorModel = errorModel;
	}

}
