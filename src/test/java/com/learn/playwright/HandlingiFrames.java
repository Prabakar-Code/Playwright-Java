package com.learn.playwright;

import java.util.List;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Frame;
import com.microsoft.playwright.FrameLocator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class HandlingiFrames {

	@Test
	public void getTotalFrames() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.redbus.com/");
		List<Frame> frames = page.frames();
		System.out.println("Total frames in the page:= " + frames.size());
	}

	@Test
	public void handlingFrames() {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));
		Page page = browser.newPage();
		page.navigate("https://www.redbus.com/");
		page.locator(".rdc-login").click();
		page.waitForTimeout(5000);
		page.locator("#signInLink").click();
		page.waitForTimeout(5000);
		FrameLocator frame = page.frameLocator(".modalIframe");
		frame.locator("//span[text()='Sign in with Google']").click();
	}

}
