package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandlingAutoSuggestion {

	@Test
	public void handlingAutoSuggestion() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.amazon.in/");
		page.locator("#twotabsearchtextbox").fill("macbook");
		Locator locators = page.locator("//div[@class='two-pane-results-container']//div[@role='gridcell']/div[1]");

		for (int i = 0; i < locators.count(); i++) {
			if(locators.nth(i).getAttribute("aria-label").contains("pro m4")) {
				locators.nth(i).click();
				break;
			}
		}
		page.waitForTimeout(5000);
		
	}

}
