package com.learn.playwright;

import java.nio.file.Paths;
import java.util.regex.Pattern;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.github.javafaker.Faker;
import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserContext;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;
import com.microsoft.playwright.assertions.PlaywrightAssertions;

public class Assignments {

	Browser browser;
	Page page;

	@BeforeMethod(enabled=false)
	public void launchAppln() {
		browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		page = browser.newPage();
		page.navigate("https://freelance-learn-automation.vercel.app/");
	}

	@AfterMethod(enabled=false)
	public void tearDown() {
		page.close();
		browser.close();
	}

	@Test
	public void verifyHeaderFooter() {
		// verify the header
		PlaywrightAssertions.assertThat(page.locator("//div[@class='navbar-menu-logo']//h1"))
				.containsText("Learn Automation Courses");
		// verify the footer
		PlaywrightAssertions.assertThat(page.locator("//div[@class='footer-inside-div']//h3"))
				.containsText("Learn Automation By Mukesh Otwani");
		// Get no of courses
		Locator locators = page.locator("//div[@class='course-card row']");
		page.waitForTimeout(5000);
		if (locators.count() > 0) {
			System.out.println("Course is present in the page:= " + locators.count());
		} else {
			System.out.println("Course is not present in the page");
		}
	}

	@Test
	public void verifyLoginLogout() {
		String titleName = page.title();
		System.out.println("Title is:= " + titleName);

		page.locator("//div[@class='navbar-menu-links']").click();
		page.waitForTimeout(2000);
		page.locator("//button[text()='Log in']").click();
		PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile(".*login*."));
		page.locator("#email1").fill("admin@email.com");
		page.locator("#password1").fill("admin@123");
		page.locator("//button[text()='Sign in']").click();
		PlaywrightAssertions.assertThat(page.locator("//h4[@class='welcomeMessage']")).containsText("Welcome");
		page.locator("//img[@alt='menu']").click();
		page.waitForTimeout(2000);
		page.locator("//button[text()='Sign out']").click();
		PlaywrightAssertions.assertThat(page.locator("//button[text()='Sign in']")).containsText("Sign in");
	}

	@Test
	public void createNewUser() {
		page.locator("//div[@class='navbar-menu-links']").click();
		page.waitForTimeout(2000);
		page.locator("//button[text()='Log in']").click();
		PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile(".*login*."));
		Locator newUser = page.locator("//a[text()='New user? Signup']");
		if (newUser.isVisible()) {
			System.out.println("Signup is visible");
			newUser.click();
		} else {
			System.out.println("Signup is not visible");
		}

		PlaywrightAssertions.assertThat(page.locator("//h2[@class='header']")).containsText("Sign Up");

		page.locator("#name").fill(new Faker().name().fullName());
		page.locator("#email").fill(new Faker().name().firstName() + "@gmail.com");
		page.locator("#password").fill(new Faker().name().firstName());

		Locator locators = page.locator("//div[@class='interests-div']//div//label");

		for (int i = 0; i < locators.count(); i++) {
			String title = locators.nth(i).innerText();
			if (title.equalsIgnoreCase("AWS") || title.equalsIgnoreCase("Cypress")) {
				locators.nth(i).click();
			}
		}
		page.locator("#gender2").click();

		page.selectOption("#state", "Tamil Nadu");
		page.selectOption("#hobbies", new String[] { "Playing", "Reading" });
		page.locator("//button[text()='Sign up']").click();
		page.waitForTimeout(2000);
		PlaywrightAssertions.assertThat(page.locator("//div[@class='Toastify__toast-body']//div[2]"))
				.containsText("Signup successfully, Please login!");

	}

	@Test
	public void createNewCourse() {
		String titleName = page.title();
		System.out.println("Title is:= " + titleName);

		page.locator("//div[@class='navbar-menu-links']").click();
		page.waitForTimeout(2000);
		page.locator("//button[text()='Log in']").click();
		PlaywrightAssertions.assertThat(page).hasURL(Pattern.compile(".*login*."));
		page.locator("#email1").fill("admin@email.com");
		page.locator("#password1").fill("admin@123");
		page.locator("//button[text()='Sign in']").click();
		PlaywrightAssertions.assertThat(page.locator("//h4[@class='welcomeMessage']")).containsText("Welcome");

		page.locator("//div[@class='nav-menu-item-manage']").hover();
		page.locator("//div[@class='nav-menu-item-hover-div']//img[contains(@alt,'manage course')]").click();
		PlaywrightAssertions.assertThat(page.locator("//h1[@class='title']")).containsText("Manage Courses");

		page.locator("//button[text()='Add New Course ']").click();
		PlaywrightAssertions.assertThat(page.locator("//div[@class='title modal-title h4']"))
				.containsText("Add New Course");

		page.onDialog(dialog -> {
			String msg = dialog.message();
			System.out.println("Upload error message is:= " + msg);
			dialog.accept();
		});

		page.locator("#thumbnail").setInputFiles(Paths.get("./testData/ice.webp"));
		page.waitForTimeout(2000);
		page.locator("#thumbnail").setInputFiles(Paths.get("./testData/image.jpg"));
		page.locator("#name").fill("Udemy Course");
		page.locator("#description").fill("Udemy Course");
		page.locator("#instructorNameId").fill("Prabakar");
		page.locator("#price").fill("9999");

		if (!page.locator("#isPermanent").isChecked()) {
			System.out.println("Permanent checkbox is unchecked...!");
		}

		page.getByAltText("select category").click();
		page.locator("//button[@class='menu-item' and text()='Cypress']").click();
		page.locator("//button[text()='Save']").click();

		Locator locators = page.locator("//table[@class='courses-table table table-borderless']//tr//td[2]");
		System.out.println("Count:= " + locators.count());

		page.waitForTimeout(3000);

		for (int i = 0; i < locators.count(); i++) {
			String title = locators.nth(i).innerText();
			System.out.println("Course Name:= " + title);

			if (title.equalsIgnoreCase("Udemy Course")) {
				System.out.println("Course successfully created...!");
				break;
			} else {
				System.out.println("Course is not created...!");
			}
		}

		Locator delete = page.locator("//table[@class='courses-table table table-borderless']//tr//td[12]");

		for (int i = 0; i < locators.count(); i++) {
			String title = locators.nth(i).innerText();
			System.out.println("Course Name:= " + title);

			if (title.equalsIgnoreCase("Udemy Course")) {
				page.waitForTimeout(2000);
				delete.nth(i).click();
				page.waitForTimeout(2000);
				System.out.println("Course deleted successfully...!");
				break;
			} else {
				System.out.println("Course is not deleted....!");
			}
		}
		page.locator("//img[@alt='menu']").click();
		page.waitForTimeout(2000);
		page.locator("//button[text()='Sign out']").click();
		PlaywrightAssertions.assertThat(page.locator("//button[text()='Sign in']")).containsText("Sign in");
	}
	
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
				"//table[@class='category-table table table-borderless']//tr/td[text()='JS']/..//td[3]/button[1]")
				.click();
		newPage.waitForTimeout(5000);

		page.bringToFront();
		page.waitForTimeout(5000);
		newPage.bringToFront();
	}
}
