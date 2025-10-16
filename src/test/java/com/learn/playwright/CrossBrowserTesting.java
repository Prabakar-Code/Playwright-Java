package com.learn.playwright;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class CrossBrowserTesting {

	BrowserType browserType;
	Browser browser;
	Page page;

	@Parameters("broswerName")
	@BeforeMethod
	public void setup(@Optional("Chrome") String browserName) {

		if (browserName.equalsIgnoreCase("Chrome"))
			browserType = Playwright.create().chromium();
		else if (browserName.equalsIgnoreCase("Firefox"))
			browserType = Playwright.create().firefox();
		else if (browserName.equalsIgnoreCase("Safari"))
			browserType = Playwright.create().webkit();
		else
			System.out.println("Incorrect browser selected...!");

		browser = browserType.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();

	}

	@Test
	public void LoginLogoutTest() {
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		page.getByPlaceholder("Username").fill("Admin");
		page.getByPlaceholder("Password").fill("admin123");
		page.locator("//button[contains(@class,'orangehrm-login-button')]").click();
		PlaywrightAssertions.assertThat(page.locator("//h6[contains(@class,'oxd-topbar-header-breadcrumb-module')]"))
				.containsText("Dashboard");
		page.locator("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']").click();
		page.locator("//a[text()='Logout']").click();
		PlaywrightAssertions.assertThat(page.locator("[alt='company-branding']")).isVisible();
	}

	@AfterMethod
	public void tearDown() {
		page.close();
		browser.close();
	}
}
