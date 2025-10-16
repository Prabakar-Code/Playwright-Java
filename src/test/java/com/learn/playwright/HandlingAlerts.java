package com.learn.playwright;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandlingAlerts {

	Browser browser;
	Page page;

	@BeforeMethod
	public void launchBrowser() {

		browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/javascript_alerts");
	}

	@Test(priority = 1)
	public void handlingJSAlert() {

		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message from Alert:= " + msg);
			dialog.accept();
		});
		page.locator("//button[text()='Click for JS Alert']").click();
		page.waitForTimeout(2000);
		String actualResults = page.locator("#result").innerText();
		Assert.assertTrue(actualResults.equalsIgnoreCase("You successfully clicked an alert"));
	}

	@Test(priority = 2)
	public void handlingConfirmAlert() {
		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message is:= " + msg);
			dialog.accept();
		});
		page.locator("//button[text()='Click for JS Confirm']").click();
		page.waitForTimeout(2000);
		String actualResults = page.locator("#result").innerText();
		Assert.assertTrue(actualResults.equalsIgnoreCase("You clicked: Ok"));

	}

	@Test(priority = 3)
	public void handlingConfirmAlertDismiss() {
		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message is:= " + msg);
			dialog.dismiss();
		});
		page.locator("//button[text()='Click for JS Confirm']").click();
		page.waitForTimeout(2000);
		String actualResults = page.locator("#result").innerText();
		Assert.assertTrue(actualResults.equalsIgnoreCase("You clicked: Cancel"));

	}

	@Test(priority = 4)
	public void handlingPromptAlert() {
		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message is:= " + msg);
			dialog.accept("Thanigaivel");
		});
		page.locator("//button[text()='Click for JS Prompt']").click();
		page.waitForTimeout(2000);
		String actualResults = page.locator("#result").innerText();
		Assert.assertTrue(actualResults.equalsIgnoreCase("You entered: Thanigaivel"));
	}

	@Test(priority = 5)
	public void handlingPromptAlertDimiss() {
		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Message is:= " + msg);
			dialog.dismiss();
		});
		page.locator("//button[text()='Click for JS Prompt']").click();
		page.waitForTimeout(2000);
		String actualResults = page.locator("#result").innerText();
		Assert.assertTrue(actualResults.equalsIgnoreCase("You entered: null"));
	}

	@AfterMethod
	public void tearDown() {
		page.close();
		browser.close();
	}

}
