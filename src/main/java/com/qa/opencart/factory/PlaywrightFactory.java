package com.qa.opencart.factory;

import java.awt.Dimension;
import java.awt.Toolkit;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Paths;
import java.util.Properties;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.BrowserType.LaunchOptions;
import com.microsoft.playwright.Page;

public class PlaywrightFactory {

	Playwright playwright;
	Browser browser;
	BrowserContext browserContext;
	Page page;
	Properties properties;

	private static ThreadLocal<Browser> tlBrowser = new ThreadLocal<>();
	private static ThreadLocal<BrowserContext> tlBrowserContext = new ThreadLocal<>();
	private static ThreadLocal<Page> tlBrowserPage = new ThreadLocal<>();
	private static ThreadLocal<Playwright> tlBrowserPlaywright = new ThreadLocal<>();

	public static Playwright getPlaywright() {
		return tlBrowserPlaywright.get();
	}

	public static Browser getBrowser() {
		return tlBrowser.get();
	}

	public static BrowserContext getBrowserContext() {
		return tlBrowserContext.get();
	}

	public static Page getPage() {
		return tlBrowserPage.get();
	}

	public Page initBrowser(Properties properties) {
		String browserName = properties.getProperty("browser").trim();
		System.out.println("Browser Name is -->" + browserName);
		Dimension screenSize = Toolkit.getDefaultToolkit().getScreenSize();
		int width = (int) screenSize.getWidth();
		int height = (int) screenSize.getHeight();

		// playwright = Playwright.create();
		tlBrowserPlaywright.set(Playwright.create());
		switch (browserName.toLowerCase()) {
		case "chromium":
			// browser = playwright.chromium().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
		case "firefox":
			// browser = playwright.firefox().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(playwright.firefox().launch(new BrowserType.LaunchOptions().setHeadless(false)));

			break;
		case "safari":
			// browser = playwright.webkit().launch(new
			// BrowserType.LaunchOptions().setHeadless(false));
			tlBrowser.set(playwright.webkit().launch(new BrowserType.LaunchOptions().setHeadless(false)));
			break;
		case "chrome":
			// browser = playwright.chromium().launch(new
			// LaunchOptions().setChannel("chrome").setHeadless(false));
			tlBrowser.set(playwright.chromium().launch(new LaunchOptions().setChannel("chrome").setHeadless(false)));
			break;
		default:
			System.out.println("Plese Pass the Correct Browser Name....");
			break;
		}
//		browserContext = browser.newContext(new Browser.NewContextOptions().setViewportSize(width, height));
//		page = browserContext.newPage();
//		page.navigate(properties.getProperty("url").trim());
//		return page;
		tlBrowserContext.set(getBrowser().newContext(new Browser.NewContextOptions().setViewportSize(width, height)));
		tlBrowserPage.set(getBrowserContext().newPage());
		getPage().navigate(properties.getProperty("url").trim());
		return getPage();
	}

	/**
	 * This Method is used to read the data from properties file
	 * 
	 * @return
	 * @throws IOException
	 */
	public Properties init_prop() throws IOException {
		FileInputStream fip = new FileInputStream("./src/test/resources/config/config.properties");
		properties = new Properties();
		properties.load(fip);
		return properties;
	}

	/*
	 * Screenshot method
	 */
	public static String takeScreenshot() {
		String path = System.getProperty("user.dir") + "/screenshot/" + System.currentTimeMillis() + ".png";
		getPage().screenshot(new Page.ScreenshotOptions().setPath(Paths.get(path)).setFullPage(true));
		return path;

	}
}
