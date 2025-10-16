package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FirstTest {

	@Test
	public static void firstTest() {

		Playwright playwright = Playwright.create();
		Browser browser =playwright.chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setChannel("chrome"));
		Page page=browser.newPage();
		page.navigate("https://www.google.com/");
		String title = page.title();
		System.out.println("Page title is:= "+title);
		page.close();
		browser.close();
		playwright.close();
	}

}
