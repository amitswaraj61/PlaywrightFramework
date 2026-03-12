package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constant.AppConstants;

public class HomePageTest extends BaseTest {

	@Test(priority = 0)
	public void homePageTitleTest() {
		String homePageTitle = homePage.homePageTitle();
		Assert.assertEquals(homePageTitle, AppConstants.LOGIN_TITLE_PAGE);
	}

	@Test(priority = 1)
	public void homePageUrlTest() {
		String homePageUrl = homePage.homePageUrl();
		Assert.assertEquals(homePageUrl, properites.getProperty("url"));
	}

	@Test(priority = 2, dataProvider = "getProductData")
	public void searchProductTest(String ProductName) {
		String search = homePage.doSearch(ProductName);
		Assert.assertEquals(search, "Search - " + ProductName);
	}

	@DataProvider
	public Object[][] getProductData() {
		return new Object[][] { { "Macbook" }, { "imac" }, { "Samsung" } };
	}
}
