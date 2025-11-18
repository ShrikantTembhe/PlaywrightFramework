package com.qa.opencart.test;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.qa.opencart.appconstants.AppConstant;
import com.qa.opencart.base.BaseTest;

//This is test class includes all the classes inside it and works on testNG methods.
public class HomePageTest extends BaseTest {

	// Test + Assertions.
	@Test()
	public void getHomePageTitle() {
		String actualTitle = homePage.getHomePageTitle();

		System.out.println(actualTitle);

		Assert.assertEquals(actualTitle, AppConstant.APP_HOME_TITLE);
	}

	@Test()
	public void getHomePageUrl() {
		String actualUrl = homePage.getHomePageUrl();

		Assert.assertEquals(actualUrl, prop.getProperty("url"));
	}

	@Test(dataProvider = "getDataMethod")
	public void searchProducts(String productData) {
		String displayedProducts = homePage.searchProduct(productData);

		Assert.assertEquals(displayedProducts, "Search - " + productData);

	}

	@DataProvider
	public Object[][] getDataMethod() {
		// Multiple data set(Object multi-dimensional array.)
		Object[][] obj = { { "iMac" }, { "Samsung" }, { "Macbook" } };

		return obj;
	}

}
