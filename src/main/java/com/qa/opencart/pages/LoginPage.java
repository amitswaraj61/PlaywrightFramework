package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class LoginPage {

	Page page;

	private String EMAIL_ADDRESS = "input#input-email";
	private String PASSWORD = "input#input-password";
	private String LOGIN_BUTTON = "//*[@type=\"submit\"]";
	private String FORGOT_PASSOWRD = "//div[@class='form-group']//a[normalize-space()='Forgotten Password']";
	private String LOGOUT = "//*[text()='Logout']";

	public LoginPage(Page page) {
		this.page = page;
	}

	public String loginPageTitle() {
		return page.title();
	}

	public boolean isForgotPwdLinkExist() {
		return page.isVisible(FORGOT_PASSOWRD);
	}

	public boolean doLogin(String userName, String password) {
		page.fill(EMAIL_ADDRESS, userName);
		page.fill(PASSWORD, password);
		page.click(LOGIN_BUTTON);
		return page.isVisible(LOGOUT);
	}
}
