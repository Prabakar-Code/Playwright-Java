package com.learn.playwright;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class KeyboardActions {

	Browser browser = null;
	Page page = null;
	
	@BeforeMethod
	public void launchApp() {
		browser =Playwright.create().chromium().launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page =browser.newPage();
		page.navigate("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	}
	
	@Test
	public void keyboardActions() {
		page.getByPlaceholder("Username").fill("Admin");
		
		page.keyboard().down("Control");
		page.keyboard().press("A");
		page.keyboard().up("Control");
		
		page.keyboard().down("Control");
		page.keyboard().press("C");
		page.keyboard().up("Control");
		
		page.keyboard().press("Tab");
		
		page.keyboard().down("Control");
		page.keyboard().press("V");
		page.keyboard().up("Control");
	}	
	
	@Test 
	public void keyboardActionWithShortcut() {
		page.getByPlaceholder("Username").fill("Admin");
		page.keyboard().press("Control+A");
		page.keyboard().press("Control+C");
		page.keyboard().press("Tab");
		page.keyboard().press("Control+V");
	}
	
	@AfterMethod
	public void tearDown() {
		page.close();
		browser.close();
	}
}
