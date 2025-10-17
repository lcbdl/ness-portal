package ca.gc.hc.sdp.models.secureGateway;

import java.io.Serializable;

public class ReferenceObject implements Serializable {

	/**
	 *
	 */
	private static final long serialVersionUID = 7287926828887905807L;

	private String statusCodeId;

	private String country;

	private String lastName;

	private String prefCorrespondenceLang;

	private String city;

	private String address2;

	private String address1;

	private String formattedName;

	private String postalCode;

	private String firstName;

	private String subdivision;

	private String accountId;

	private String applicationId;

	private String email;

	private String secureGatewayKey;

	public String getStatusCodeId() {
		return statusCodeId;
	}

	public void setStatusCodeId(String statusCodeId) {
		this.statusCodeId = statusCodeId;
	}

	public String getCountry() {
		return country;
	}

	public void setCountry(String country) {
		this.country = country;
	}

	public String getLastName() {
		return lastName;
	}

	public void setLastName(String lastName) {
		this.lastName = lastName;
	}

	public String getPrefCorrespondenceLang() {
		return prefCorrespondenceLang;
	}

	public void setPrefCorrespondenceLang(String prefCorrespondenceLang) {
		this.prefCorrespondenceLang = prefCorrespondenceLang;
	}

	public String getCity() {
		return city;
	}

	public void setCity(String city) {
		this.city = city;
	}

	public String getAddress2() {
		return address2;
	}

	public void setAddress2(String address2) {
		this.address2 = address2;
	}

	public String getAddress1() {
		return address1;
	}

	public void setAddress1(String address1) {
		this.address1 = address1;
	}

	public String getFormattedName() {
		return formattedName;
	}

	public void setFormattedName(String formattedName) {
		this.formattedName = formattedName;
	}

	public String getPostalCode() {
		return postalCode;
	}

	public void setPostalCode(String postalCode) {
		this.postalCode = postalCode;
	}

	public String getFirstName() {
		return firstName;
	}

	public void setFirstName(String firstName) {
		this.firstName = firstName;
	}

	public String getSubdivision() {
		return subdivision;
	}

	public void setSubdivision(String subdivision) {
		this.subdivision = subdivision;
	}

	public String getAccountId() {
		return accountId;
	}

	public void setAccountId(String accountId) {
		this.accountId = accountId;
	}

	public String getApplicationId() {
		return applicationId;
	}

	public void setApplicationId(String applicationId) {
		this.applicationId = applicationId;
	}

	public String getEmail() {
		return email;
	}

	public void setEmail(String email) {
		this.email = email;
	}

	public String getSecureGatewayKey() {
		return secureGatewayKey;
	}

	public void setSecureGatewayKey(String secureGatewayKey) {
		this.secureGatewayKey = secureGatewayKey;
	}

}
