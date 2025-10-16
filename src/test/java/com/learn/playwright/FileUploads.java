package com.learn.playwright;

import java.nio.file.Path;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.FileChooser;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class FileUploads {

	@Test
	public void fileUploadWithInputTag() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/upload");

		page.locator("#file-upload").setInputFiles(Paths.get("./testData/Log4j2.pdf"));

		// page.locator("#file-upload").setInputFiles(new Path[]
		// {Paths.get("./testData/Log4j2.pdf"),Paths.get("./testData/Log4j2.pdf")});

		page.waitForTimeout(2000);

		page.locator("#file-upload").setInputFiles(new Path[0]);

		page.waitForTimeout(3000);
	}

	@Test
	public void fileUploadWithoutInputTag() {

		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/upload");

		FileChooser fileChooser = page.waitForFileChooser(() -> page.locator("#drag-drop-upload").click());

		fileChooser
				.setFiles(new Path[] { Paths.get("./testData/Log4j2.pdf"), Paths.get("./testData/LoggingDemo.java") });

	}

}
