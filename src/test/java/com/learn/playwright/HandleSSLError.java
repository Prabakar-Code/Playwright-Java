package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.Browser.NewContextOptions;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class HandleSSLError {

	@Test
	public void handleSSLError() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));

		BrowserContext browserContext = browser.newContext(new NewContextOptions().setIgnoreHTTPSErrors(true));

		Page page = browserContext.newPage();

		page.navigate("https://expired.badssl.com/");
		PlaywrightAssertions.assertThat(page.locator("//div/h1")).containsText("expired");
	}

}
