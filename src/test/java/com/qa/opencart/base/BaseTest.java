package com.qa.opencart.base;

import java.io.IOException;
import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

public class BaseTest {

	PlaywrightFactory pf;
	Page page;
	protected Properties properites;
	
	protected HomePage homePage;
	protected LoginPage loginPage;

	@BeforeTest
	public void setUp() throws IOException {
		pf = new PlaywrightFactory();
		properites = pf.init_prop();
		page = pf.initBrowser(properites);
		homePage = new HomePage(page);
	}

	@AfterTest
	public void tearDown() {
		page.context().browser().close();
	}
}
