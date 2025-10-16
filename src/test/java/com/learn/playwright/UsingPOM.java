package com.learn.playwright;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

import pages.LoginPage;

public class UsingPOM {

	@Test
	public void usingPOM() {
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		new LoginPage(page).loginIntoApplication("Admin", "admin123");
		page.waitForTimeout(2000);
	}

	@Test
	public void usingPOMBuilderPattern() {
		Browser browser = Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false));
		Page page = browser.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		new LoginPage(page).setUsername("Admin").setPassword("admin123").clickOnLoginButton();
		page.waitForTimeout(2000);
	}

}
