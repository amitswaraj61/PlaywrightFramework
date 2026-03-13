package com.qa.opencart.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.base.BaseTest;
import com.qa.opencart.constant.AppConstants;

public class LoginPageTest extends BaseTest {

	@Test(priority = 0)
	public void loginPageNavigationTest() {
		loginPage = homePage.navigateToLoginPage();
		String actualPageTitle = loginPage.loginPageTitle();
		Assert.assertEquals(actualPageTitle, AppConstants.LOGIN_TITLE_PAGE);
	}

	@Test(priority = 1)
	public void forgotPassLinkTest() {
		Assert.assertTrue(loginPage.isForgotPwdLinkExist());
	}

	@Test(priority = 2)
	public void appLoginTest() {
		Assert.assertTrue(loginPage.doLogin(properites.getProperty("username"), properites.getProperty("password")));
	}
}
