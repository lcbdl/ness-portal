package ca.gc.hc.sdp.models.webflow;

public class FormPage {
	private String title;
	private String pageName;
	private int pageIndex;
	private boolean formValid = true;

	public FormPage(String pageName, int pageIndex) {
		this.pageIndex = pageIndex;
		this.title = pageName + ".title";
		this.pageName = pageName;
	}

	public FormPage(String pageName, int pageIndex, boolean formValid) {
		this.pageIndex = pageIndex;
		this.title = pageName + ".title";
		this.pageName = pageName;
		this.formValid = formValid;
	}

	/**
	 * @return the title
	 */
	public String getTitle() {
		return title;
	}

	/**
	 * @param title
	 *            the title to set
	 */
	public void setTitle(String title) {
		this.title = title;
	}

	/**
	 * @return the page_id
	 */
	public String getPageName() {
		return pageName;
	}

	/**
	 * @param page_id
	 *            the page_id to set
	 */
	public void setPageName(String pageName) {
		this.pageName = pageName;
	}

	/**
	 * @return the pageIndex
	 */
	public int getPageIndex() {
		return pageIndex;
	}

	/**
	 * @param pageIndex
	 *            the pageIndex to set
	 */
	public void setPageIndex(int pageIndex) {
		this.pageIndex = pageIndex;
	}

	public boolean getFormValid() {
		return this.formValid;
	}

	public void setFormValid(boolean formValid) {
		this.formValid = formValid;
	}
}
