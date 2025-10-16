package com.learn.playwright;

import java.io.File;
import java.io.IOException;
import java.lang.invoke.StringConcatFactory;
import java.nio.file.Files;
import java.nio.file.Paths;

import org.testng.annotations.Test;

import com.microsoft.playwright.Browser;
import com.microsoft.playwright.BrowserType;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.Playwright;

public class Download {

	@Test
	public void downloadTest() throws IOException {
		Browser browser = Playwright.create().chromium()
				.launch(new BrowserType.LaunchOptions().setHeadless(false).setSlowMo(500));
		Page page = browser.newPage();
		page.navigate("http://the-internet.herokuapp.com/download");

		com.microsoft.playwright.Download download = page.waitForDownload(() -> {
			page.locator("//a[text()='drag_drop.txt']").click();
		});
		
		String file = download.suggestedFilename();
		System.out.println("Download:= " + file);
		download.saveAs(Paths.get("./DownloadFiles/" + file));

		if (file.endsWith(".txt")) {
			System.out.println("Downloaded file extension is correct..!");
		} else {
			System.out.println("Downloaded file extension is not correct...!");
			return;
		}
		
		if(Files.size(Paths.get("./DownloadFiles/" + file))>0) {
			System.out.println("File size is greather than Zero");
		}else {
			System.out.println("File size is not greather than Zero");
		}
		

		page.close();
		browser.close();
	}

}
