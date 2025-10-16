package com.learn.playwright;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class LoginLogoutTest {

	@Test
	public static void loginLogoutUsingPlaywrightAssertion() {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();

		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		page.getByPlaceholder("Username").fill("Admin");
		page.getByPlaceholder("Password").fill("admin123");
		page.locator("[type='submit']").click();
		PlaywrightAssertions.assertThat(page.locator("[class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']")).containsText("dashboard");
		page.locator("[class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']").click();
		page.getByText("Logout").click();
		
	}
	
	@Test
	public static void loginLogoutUsingTestNGAssertion() {

		Playwright playwright = Playwright.create();
		Browser browser = playwright.chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();

		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		
		page.getByPlaceholder("Username").fill("Admin");
		page.getByPlaceholder("Password").fill("admin123");
		page.locator("[type='submit']").click();
		Assert.assertTrue(page.locator("[class='oxd-text oxd-text--h6 oxd-topbar-header-breadcrumb-module']").isVisible());
		page.locator("[class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']").click();
		page.getByText("Logout").click();
		
	}
	

}
