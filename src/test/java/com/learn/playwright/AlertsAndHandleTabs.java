package com.learn.playwright;

import java.util.regex.Pattern;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class AlertsAndHandleTabs {

	@Test
	public void alerts() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		BrowserContext context = browser.newContext();
		Page page = context.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		page.locator("#email1").fill("admin@email.com");
		page.locator("#password1").fill("admin@123");
		page.locator("//button[text()='Sign in']").click();
		page.locator("//div[@class='nav-menu-item-manage']").hover();

		Page newPage = context.waitForPage(() -> {
			page.locator("//a[contains(@href,'category')]").click();
		});
		PlaywrightAssertions.assertThat(newPage.locator("//h1[@class='title']"))
				.containsText(Pattern.compile("Categories"));

		newPage.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message from Alert:= " + msg);
			if (msg.contains("Enter"))
				dialog.accept("JS");
			else if (msg.contains("Update"))
				dialog.accept("JavaScript");
		});
		newPage.locator("//button[text()='Add New Category ']").click();
		newPage.locator(
				"//table[@class='category-table table table-borderless']//tr/td[text()='Thanigaivel']/..//td[3]/button[1]")
				.click();
		newPage.waitForTimeout(5000);

		page.bringToFront();
		page.waitForTimeout(5000);
		newPage.bringToFront();
	}

}
