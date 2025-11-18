package com.qa.opencart.factory;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

//This class is used to initialized the browsers as per the 
//availability from the properties files.

public class PlaywrightFactory {

	// initialized playwright.
	Playwright playwright;

	// initialized page.
	Page page;

	// initialized browser
	Browser browser;

	// initialized context.
	BrowserContext context;

	Properties prop;

	/*
	 * Use thread local class to create the object of threadLocal with playwright,
	 * page,browser and browsercontext use getter and setter for initializations.
	 */
	private static ThreadLocal<Playwright> tlPlaywright = new ThreadLocal<Playwright>();
	private static ThreadLocal<Page> tlPage = new ThreadLocal<Page>();
	private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<Browser>();
	private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<BrowserContext>();

	// call all the getter method here.
	public static Playwright getPlaywright() {
		return tlPlaywright.get();
	}

	public static Page getPage() {
		return tlPage.get();
	}

	public static Browser getBrowser() {
		return tlBrowser.get();
	}

	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}

	public Page initializedBrowser(Properties prop) {

		String browserName = prop.getProperty("browser").trim();
		// start playwright server.
		// playwright = Playwright.create();
		// create set() method here to start playwright server.
		tlPlaywright.set(Playwright.create());

		// chromium(change all the browser with threadLocal browser to access copies of
		// browser one at a time.)
		if (browserName.equalsIgnoreCase("chrome")) {
			// browser = playwright.chromium().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
		}

		// firefox
		else if (browserName.equalsIgnoreCase("firefox")) {
			// browser = playwright.chromium().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));
		}

		// apple safari
		else if (browserName.equalsIgnoreCase("webkit")) {
			// browser = playwright.chromium().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
		}

		// chrome
		else if (browserName.equalsIgnoreCase("chrome")) {
			// browser = playwright.chromium().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(getPlaywright().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
		}

		System.out.println("Browser Name :" + browserName);

		// create context.
		tlBrowserContext.set(getBrowser().newContext());
		// create page.
		tlPage.set(getBrowserContext().newPage());

		// navigate page.
		getPage().navigate(prop.getProperty("url"));

		return getPage();
	}

	// Method to access the properties file and
	// using inside the classes.
	public Properties prop_Init() {

		// creating the object and give it scope.
		prop = new Properties();
		// Specify the filePath of .properties file.
		try {
			FileInputStream fis = new FileInputStream(
					System.getProperty("user.dir") + "/src/test/resources/config/config.properties");

			prop.load(fis);

		} catch (FileNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return prop;
	}

	// write the screenshot method here.
	public static String takeScreenshot(String methodName) {
		String path = System.getProperty("user.dir") + "\\reports\\Screenshot" + ".png";

		// use getPage() method:
		getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path))

				.setFullPage(true));

		return path;
	}

}