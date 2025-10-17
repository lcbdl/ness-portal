package ca.gc.hc.sdp.models.webflow;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class FormComponent implements Serializable {
	private static final long serialVersionUID = -8362040352472188228L;

	private String name;
	private boolean isVisible = true;
	private boolean isDisabled = false;
	private boolean isRequired = true;
	private List<FormComponent> childFormComponents = new ArrayList<>();

	public FormComponent() {
	}
	public FormComponent(String name) {
		this.name = name;
	}

	/**
	 * @return the name
	 */
	public String getName() {
		return name;
	}
	/**
	 * @param name
	 *            the name to set
	 */
	public FormComponent setName(String name) {
		this.name = name;
		return this;
	}

	/**
	 * @return the isVisible
	 */
	public boolean isVisible() {
		return isVisible;
	}
	/**
	 * @param isVisible
	 *            the isVisible to set
	 */
	public FormComponent setVisible(boolean isVisible) {
		this.isVisible = isVisible;
		return this;
	}
	/**
	 * @return the isDisabled
	 */
	public boolean isDisabled() {
		return isDisabled;
	}
	/**
	 * @param isDisabled
	 *            the isDisabled to set
	 */
	public FormComponent setDisabled(boolean isDisabled) {
		this.isDisabled = isDisabled;
		return this;
	}

	/**
	 * @return the isRequired
	 */
	public boolean isRequired() {
		return isRequired;
	}
	/**
	 * @param isRequired
	 *            the isRequired to set
	 */
	public void setRequired(boolean isRequired) {
		this.isRequired = isRequired;
	}
	public void addChildFormComponent(FormComponent formComponent) {
		childFormComponents.add(formComponent);
	}
}
