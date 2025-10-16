package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Slider {

	@Test
	public void handlingSlider() {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/horizontal_slider");
		Locator locator = page.locator("//input[@type='range']");
		locator.focus();	

		for (int i = 0; i < 5; i++) {
			page.keyboard().press("ArrowRight");
		}

		page.waitForTimeout(5000);
	}
}
