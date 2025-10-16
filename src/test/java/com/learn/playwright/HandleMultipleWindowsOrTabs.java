package com.learn.playwright;

import java.util.List;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandleMultipleWindowsOrTabs {

	@Test
	public void handleMultipleWindows() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

		BrowserContext context = browser.newContext();
		Page page = context.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");

		Locator locators = page.locator(".social>div>a");
		System.out.println("Count:= "+locators.count());
		for (int i = 0; i < locators.count(); i++) {
			locators.nth(i).click();
		}

		List<Page> pages = context.pages();

		for (Page p : pages) {
			String title = p.title();
			System.out.println("Title is:= " + title);

			if (title.contains("Webdriver")) {
				p.bringToFront();
				p.locator("//input[@name='email']").last().fill("cspraba15@gmail.com");
				break;
			}
		}
		page.waitForTimeout(5000);
		page.bringToFront();

		page.locator("#email1").fill("admin@gmail.com");

		page.waitForTimeout(5000);

	}

}
