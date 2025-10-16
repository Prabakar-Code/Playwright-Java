package com.learn.playwright;

import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class RecordVideo {

	@Test
	public void recordVideo() {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		BrowserContext context = browser.newContext(
				new Browser.NewContextOptions().setRecordVideoSize(600, 700).setRecordVideoDir(Paths.get("./Videos/")));
		Page page=context.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
		page.getByPlaceholder("Username").fill("Admin");
		page.getByPlaceholder("Password").fill("admin123");
		page.locator("//button[@type='submit']").click();
		page.locator("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']").click();
		page.waitForTimeout(2000);
		page.locator("//a[text()='Logout']").click();
		System.out.println("Path of the video:= "+page.video().path());
		page.close();
		context.close();
		browser.close();
	}

}
