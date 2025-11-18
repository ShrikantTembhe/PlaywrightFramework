package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

/*
 * This is homepage inside the page object model class which contains 
 * all locators and mthods to perform the specific actions on browser.
 */
public class HomePage {

	// Define page object here and constructor to access inside test class.
	// all locators as private.
	Page page;

	// define all private locators here.
	private String searchBar = "xpath=//div[@id='search']/input";
	private String clickSearchButton = "xpath=//button[@type='button' and @class='btn btn-default btn-lg']";
	private String searchedProductText = "xpath=//div[@id='content']/h1";

	// Locator to reach login pages.
	// click operation.
	private String myAccountButton = "xpath=//span[text()='My Account']";
	// click operation.
	private String loginButton = "xpath=//a[text()='Login']";

	public HomePage(Page page) {
		this.page = page;
	}

	// getTitle of webpage.
	public String getHomePageTitle() {

		String pageTitle = page.title();

		System.out.println(pageTitle);

		return pageTitle;
	}

	// getUrl of webpage.
	public String getHomePageUrl() {
		String pageUrl = page.url();

		System.out.println(pageUrl);

		return pageUrl;
	}

	// enter product in search bar.
	public String searchProduct(String productName) {

		// clicked on searchBar.
		page.locator(searchBar).click();

		// enter text.
		page.locator(searchBar).fill(productName);

		// click search button.
		page.locator(clickSearchButton).click();

		// get text and validate it.
		String productContent = page.locator(searchedProductText).textContent();

		return productContent;
	}

	// goTo login page.
	public LoginPage gotoLoginPage() {
		// myaccount click.
		page.locator(myAccountButton).click();

		// login btn click.
		page.locator(loginButton).click();

		LoginPage loginPage = new LoginPage(page);

		return loginPage;
	}

}
