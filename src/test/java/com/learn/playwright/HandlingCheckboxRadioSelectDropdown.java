package com.learn.playwright;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class HandlingCheckboxRadioSelectDropdown {

	@Test
	public static void handlingCheckbox() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(1000));

		Page page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/login");
		page.getByText("New user? Signup").click();
		Assert.assertTrue(page.locator(".header").textContent().equalsIgnoreCase("Sign Up"));
		PlaywrightAssertions.assertThat(page.getByText("Sign up").last()).isDisabled();
		page.locator("#name").fill(new Faker().name().fullName());
		page.getByPlaceholder("Email").fill(new Faker().name().firstName()+"_"+new Faker().name().lastName()+"@gmail.com");
		page.getByPlaceholder("Password").fill("Test@1234");
		page.pause();
		page.getByText("Cypress").check();
		page.getByText("AWS").check();
		page.locator("#gender2").click();
		page.selectOption("select#state", "Tamil Nadu");
		page.selectOption("select#hobbies", new String[] {"Playing","Reading"});
		PlaywrightAssertions.assertThat(page.getByText("Sign up").last()).isEnabled();
		page.locator(".submit-btn").click();
		PlaywrightAssertions.assertThat(page.locator("//div[@class='Toastify__toast-body']//div").last()).containsText("Signup successfully, Please login!");
		page.setDefaultTimeout(3000);
		
	}

}
