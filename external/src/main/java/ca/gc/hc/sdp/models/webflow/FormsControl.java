package ca.gc.hc.sdp.models.webflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Stream;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.i18n.LocaleContextHolder;

import ca.gc.hc.sdp.constants.Constants;
import ca.gc.hc.sdp.constants.UrlMapping;

public class FormsControl extends HashMap<String, FormComponent> {
	private static final long serialVersionUID = 8370461839187237783L;
	private static final Logger log = LoggerFactory.getLogger(FormsControl.class);

	private FormPage currentPage;
	private Map<String, FormPage> formPages = new HashMap<>();
	private List<String> pageNameList = new ArrayList<>();

	public FormsControl(String[] pages) {
		Stream.of(pages).forEach(page -> addPage(page));
	}

	public FormsControl(FormPage[] formPages) {
		Stream.<FormPage>of(formPages).forEach(formPage -> addPage(formPage));
	}

	private void addPage(String pageName) {
		formPages.put(pageName,
				new FormPage(pageName, (getCurrentPage() == null) ? 0 : getCurrentPage().getPageIndex() + 1));
		pageNameList.add(pageName);
		setCurrentPage(formPages.get(pageName));
		log.info("Created page for: " + pageName + " at index " + getCurrentPage().getPageIndex());
	}

	private void addPage(FormPage formPage) {
		String pageName = formPage.getPageName();
		this.formPages.put(pageName, formPage);
		this.pageNameList.add(pageName);
		setCurrentPage(pageName);
		log.info("Created page for: " + pageName + " at index " + getCurrentPage().getPageIndex()
				+ " and form is valid [" + getCurrentPage().getFormValid() + "]");
	}

	private void setCurrentPage(FormPage formPage) {
		currentPage = formPage;
	}

	public void setCurrentPage(String pageName) {
		setCurrentPage(formPages.get(pageName));
	}

	public FormPage getCurrentPage() {
		return currentPage;
	}

	public FormPage getFormPage(String pageName) {
		return this.formPages.get(pageName);
	}

	public String getCurrentPageName() {
		return currentPage.getPageName();
	}

	public void nextPage() {
		setCurrentPage(pageNameList.get(currentPage.getPageIndex() + 1));
	}

	public void previousPage() {
		setCurrentPage(pageNameList.get(currentPage.getPageIndex() - 1));
	}

	/**
	 * @return the title of the current page for convenience
	 */
	public String getTitle() {
		return currentPage.getTitle();
	}

	// for button control of previous (should be disabled if first page)
	public boolean isFirstPage() {
		return (getCurrentPage().getPageIndex() == 0) ? true : false;
	}

	// for button control of next (should be disabled if last page)
	public boolean isLastPage() {
		return (getCurrentPage().getPageIndex() == pageNameList.size() - 1) ? true : false;
	}

	// when it is a brand new application, don't show the previous/nexpt buttons,
	// only the Exit button
	public boolean renderPageNavigation() {
		return (Constants.VIEW_RFA_AUTHORIZATION != getCurrentPage().getPageName());
	}

	public String getTitleByPage(String pageName) {

		FormPage page = formPages.get(pageName);

		return page.getTitle();
	}

	public String getPreviousPageTitle() {
		int previousPageIndex = currentPage.getPageIndex() - 1;
		if (previousPageIndex >= 0) {
			return getTitleByPage(pageNameList.get(previousPageIndex));
		} else {
			return "";
		}
	}

	public String getNextPageTitle() {
		int nextPageIndex = currentPage.getPageIndex() + 1;
		if (nextPageIndex < pageNameList.size()) {
			return getTitleByPage(pageNameList.get(nextPageIndex));
		} else {
			return "";
		}
	}

	public String getPreviousPageUrl() {
		String localeLang = LocaleContextHolder.getLocale().getLanguage();
		return getLanguageSpecificUrl(UrlMapping.previous, localeLang);
	}

	public String getNextPageUrl() {
		String localeLang = LocaleContextHolder.getLocale().getLanguage();
		return getLanguageSpecificUrl(UrlMapping.next, localeLang);
	}

	public String getPageUrl(String viewName) {
		log.debug("viewName {} to return", viewName);
		String pageUrl = "";
		UrlMapping urlMapping = null;
		try {
			urlMapping = UrlMapping.valueOf(viewName);
		} catch (IllegalArgumentException ex) {
			log.error("viewName {} is not registered", viewName);
		}

		if (urlMapping != null) {
			pageUrl = urlMapping.getEngUrl();
		}

		return pageUrl;
	}

	public String getPageUrl(String viewName, String localeLang) {
		UrlMapping urlMapping = null;
		try {
			urlMapping = UrlMapping.valueOf(viewName);
		} catch (IllegalArgumentException ex) {
			log.error("viewName {} is not registered", viewName);
		}

		if (urlMapping != null) {
			return ("fr".equals(localeLang)
					? Constants.URL_FRA + "/" + urlMapping.getFraUrl()
					: Constants.URL_ENG + "/" + urlMapping.getEngUrl());
		} else {
			return "";
		}
	}

	private String getLanguageSpecificUrl(UrlMapping urlMapping, String localeLang) {
		return "fr".equals(localeLang)
				? Constants.URL_FRA + "/" + urlMapping.getFraUrl()
				: Constants.URL_ENG + "/" + urlMapping.getEngUrl();
	}
}
