package ca.gc.hc.sdp.constants;

public enum UrlMapping {
	rfaAuthorizationPage("authorization", "authorization"), rfaContactInformationPage("contactInformation",
			"contactInformation"), rfaRequestFormPage("requestForm", "requestForm"), rfaReviewPage("review",
					"review"), previous("previous", "previous"), next("next", "next");

	private String engUrl;
	private String fraUrl;

	private UrlMapping(String engUrl, String fraUrl) {
		this.engUrl = engUrl;
		this.fraUrl = fraUrl;
	}

	public String getEngUrl() {
		return engUrl;
	}

	public String getFraUrl() {
		return fraUrl;
	}
}