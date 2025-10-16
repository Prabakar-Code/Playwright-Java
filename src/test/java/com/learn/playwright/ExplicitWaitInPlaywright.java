package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator.WaitForOptions;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Page.NavigateOptions;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.options.WaitForSelectorState;

public class ExplicitWaitInPlaywright {

	@Test
	public void explicitWait() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));

		Page page = browser.newPage();
		page.navigate("https://seleniumpractise.blogspot.com/2016/08/how-to-use-explicit-wait-in-selenium.html",
				new NavigateOptions().setTimeout(60000));

		page.setDefaultTimeout(5000);
		page.locator("//button[text()='Click me to start timer']").click();
		page.locator("//p[text()='WebDriver']")
				.waitFor(new WaitForOptions().setState(WaitForSelectorState.VISIBLE).setTimeout(30000));
		System.out.println("Is visible:= " + page.locator("//p[text()='WebDriver']").isVisible());
	}

}
