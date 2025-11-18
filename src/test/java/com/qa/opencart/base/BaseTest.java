package com.qa.opencart.base;

import java.util.Properties;

import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeTest;

import com.microsoft.playwright.Page;
import com.qa.opencart.factory.PlaywrightFactory;
import com.qa.opencart.pages.HomePage;
import com.qa.opencart.pages.LoginPage;

//call the browser initializations and tear down properties method here.
public class BaseTest {

	// when access it shouldn't be null;
	private Page page;

	// call playwrightfactory and homepage here.
	PlaywrightFactory pf;

	// accessible within the same package.
	protected HomePage homePage;

	//login page made accessible.
	protected LoginPage loginPage;
	
	// Properties file class.
	protected Properties prop;

	// Launch initially browser as temperorily.
	@BeforeTest(alwaysRun = true)
	public void launcBrowser() {

		pf = new PlaywrightFactory();

		prop = pf.prop_Init();

		page = pf.initializedBrowser(prop);

		homePage = new HomePage(page);

	}

	// closed the browser after operations.
	@AfterTest(alwaysRun = true)
	public void tearDown() {

		page.context().close();
	}

}
