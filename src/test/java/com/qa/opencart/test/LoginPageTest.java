package com.qa.opencart.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.qa.opencart.appconstants.AppConstant;
import com.qa.opencart.base.BaseTest;

//Execute all test cases with testNG annotations here.
public class LoginPageTest extends BaseTest {

	// 1
	@Test(priority = 1)
	public void goToLoginPageMethod() {
		loginPage = homePage.gotoLoginPage();

		String actLoginPageTitle = loginPage.getLoginPageTitle();

		Assert.assertEquals(actLoginPageTitle, AppConstant.APP_LOGIN_TITLE);
	}

	// 2
	@Test(priority = 2)
	public void checkForgottenPasswordLink() {

		boolean linkExist = loginPage.isForgottenPasswordExist();

		Assert.assertTrue(linkExist);
	}

	// 3
	@Test(priority = 2)
	public void enterAppCrednetials() {

		Assert.assertTrue(
				loginPage.appCredentials(prop.getProperty("username").trim(), prop.getProperty("password").trim()));

	}

}