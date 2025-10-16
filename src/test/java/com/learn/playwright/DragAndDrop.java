package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class DragAndDrop {

	@Test
	public void dragAndDrop() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));

		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/drag_and_drop");

		page.locator("#column-a").dragTo(page.locator("#column-b"));

		page.waitForTimeout(3000);
	}
	
	@Test
	public void dragAndDropMethod2() {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/drag_and_drop");
		
		page.locator("#column-a").hover();
		page.mouse().down();
		page.locator("#column-b").hover();
		page.mouse().up();
		
		
	}
}
