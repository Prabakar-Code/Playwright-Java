package com.learn.playwright;

import java.nio.file.Paths;
import java.util.Base64;

import org.apache.commons.lang3.RandomStringUtils;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandlingScreenshot {

	Browser browser;
	Page page;
	@BeforeMethod
	public void launchBrowser() {
		browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	@Test
	public void handleScreenshot() {
		page.waitForTimeout(5000);
		byte[] byArr=getScreenshotforPage(page, "PageScreenshot"+RandomStringUtils.randomAlphabetic(5));
		System.out.println(Base64.getEncoder().encodeToString(byArr));
	}
	
	@Test
	public void takeScreenshotforElement() {
		page.getByAltText("company-branding").screenshot(new Locator.ScreenshotOptions().setPath(Paths.get("./Screenshots/orangeHRM1.jpg")));
	}
	
	public static byte[] getScreenshotforPage(Page page, String screenshotName) {
		
		return page.screenshot(new Page.ScreenshotOptions().setFullPage(true).setPath(Paths.get("./Screenshots/"+screenshotName+".jpg")));
	}
	
	@AfterMethod
	public void tearDown() {
		page.close();
		browser.close();
	}

}
