package com.learn.playwright;

import java.util.regex.Pattern;

import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class VerifyTextMessage {
	Browser browser;
	Page page;

	@BeforeMethod
	public void launchBrowser() {

		browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		page.locator(".submit-btn").click();
	}

	@Test(enabled = true)
	public void getTextUsingTextContent() {
		String expectedErrMsg = "Email and Password is required";
		String actualErrMsg = page.locator(".errorMessage").textContent();
		Assert.assertEquals(expectedErrMsg, actualErrMsg, "Error message is not matching...!");
	}

	@Test(enabled = true)
	public void getTextUsingJS() {
		String expectedErrMsg = "Email and Password is required";
		String actualErrMsg = (String) page.evaluate("document.getElementsByClassName('errorMessage')[0].textContent");
		Assert.assertEquals(expectedErrMsg, actualErrMsg, "Error message is not matching...!");
	}

	@Test(enabled = true)
	public void getTextUsingInnerText() {
		String expectedErrMsg = "Email and Password is required";
		String actualErrMsg = page.locator(".errorMessage").innerText();
		Assert.assertEquals(expectedErrMsg, actualErrMsg, "Error message is not matching...!");
	}
	
	@Test(enabled = true)
	public void usingPlaywrightAssertions() {
		//PlaywrightAssertions.assertThat(page.locator(".errorMessage")).containsText("Password is required");
		PlaywrightAssertions.assertThat(page.locator(".errorMessage")).containsText(Pattern.compile("required"));
	}

	@AfterMethod()
	public void tearDown() {
		page.close();
		browser.close();
	}

}
