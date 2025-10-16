package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class ShadowDom {

	@Test
	public void handlingShadowDOM() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/shadowdom");
		Locator shadowDom = page.locator("#my-paragraph");
		String text = shadowDom.locator("span[slot='my-text']").innerText();
		System.out.println("Text:= " + text);

	}
}
