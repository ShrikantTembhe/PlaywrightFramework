package com.qa.opencart.pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

	// call page here first:
	Page page;

	// write all private specifier locators here.
	private String emailAddress = "xpath=//input[@id='input-email']";
	private String password = "xpath=//input[@id='input-password']";
	private String loginBtn = "xpath=//input[@type='submit']";
	private String forgottenLink = "xpath=//div[@class='form-group']/a[text()='Forgotten Password']";
	private String logoutLink = "xpath=//div[@class='list-group']//a[text()='Logout']";

	// Write constructors:
	public LoginPage(Page page) {
		this.page = page;
	}

	// get title of page.
	public String getLoginPageTitle() {
		String loginPageTitle = page.title();

		System.out.println(loginPageTitle);

		return loginPageTitle;
	}

	// check forgotten password link exxists.
	public boolean isForgottenPasswordExist() {
		// used is visible method.
		if (page.isVisible(forgottenLink)) {
			return true;
		}
		return false;

	}

	// fill the values of username and password.
	public boolean appCredentials(String userEmailAddress, String userPassword) {
		// emailAddress:
		Locator enterEmailAddress = page.locator(emailAddress);

		enterEmailAddress.fill(userEmailAddress);

		// password:
		Locator enterPassword = page.locator(password);

		enterPassword.fill(userPassword);

		page.locator(loginBtn).click();

		if (page.isVisible(logoutLink)) {

			System.out.println("User logged in successfully");

			return true;
		} else {
			return false;
		}

	}

}
