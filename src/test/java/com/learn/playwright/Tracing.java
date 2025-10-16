package com.learn.playwright;

import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Tracing {

	Browser browser = null;
	BrowserContext context = null;
	Page page = null;
	
	@Test
	public void recordVideo() {
		
		try {
			browser = Playwright.create().chromium()
					.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
			  context = browser.newContext();
			 
			context.tracing().start(new com.microsoft.playwright.Tracing.StartOptions().setScreenshots(true).setSnapshots(true).setSources(true));
			
			page=context.newPage();
			page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
			page.getByPlaceholder("Username").fill("Admin");
			page.getByPlaceholder("Password").fill("admin123");
			page.locator("//button[@type='submit']").click();
			page.locator("//i[@class='oxd-icon bi-caret-down-fill oxd-userdropdown-icon']").click();
			page.waitForTimeout(2000);
			page.locator("//a[text()='LogouT']").click();
		}finally {
			context.tracing().stop(new com.microsoft.playwright.Tracing.StopOptions().setPath(Paths.get("./TraceLogs/OrangeHRM1.zip")));
			page.close();
			context.close();
			browser.close();
		}
	}

}
