package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.NavigateOptions;
import com.microsoft.playwright.Playwright;

public class UsingJavascript {

	@Test
	public void clickUsingJavaScript() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));

		Page page = browser.newPage();

		page.navigate("https://login.yahoo.com/", new NavigateOptions().setTimeout(60000));

		Locator locator = page.locator("#persistent");
		System.out.println("Width of the locator:= " + locator.boundingBox().width);
		System.out.println("Height of the locator:= " + locator.boundingBox().height);

		locator.evaluate("locator => locator.click()");
		page.waitForTimeout(2000);
		
		System.out.println("Is checked:= "+locator.evaluate("locator => locator.checked"));
	}

}
