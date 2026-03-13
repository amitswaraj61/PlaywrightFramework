package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {

	Page page;

	private String SEARCH_BOX = "input[name='search']";
	private String SEARCH_ICON = "button[class='btn btn-default btn-lg']";
	private String SEARCH_PAGE_HEADER = "div#content h1";
	private String MY_ACCOUNT = "//*[@title='My Account']";
	private String LOGIN = "//*[contains(text(),'Login')]";

	public HomePage(Page page) {
		this.page = page;
	}

	public String homePageTitle() {
		String title = page.title();
		System.out.println("Home Page Title is--> " + title);
		return title;
	}

	public String homePageUrl() {
		String url = page.url();
		System.out.println("Home Page URL is--> " + url);
		return url;
	}

	public String doSearch(String productName) {
		page.fill(SEARCH_BOX, productName);
		page.click(SEARCH_ICON);
		return page.locator(SEARCH_PAGE_HEADER).textContent();
	}

	public LoginPage navigateToLoginPage() {
		page.click(MY_ACCOUNT);
		page.click(LOGIN);
		return new LoginPage(page);
	}
}
