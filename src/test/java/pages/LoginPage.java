package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;

public class LoginPage {

	private Locator username;
	private Locator password;
	private Locator loginBtn;

	public LoginPage(Page page) {
		username = page.getByPlaceholder("Username");
		password = page.getByPlaceholder("Password");
		loginBtn = page.locator("//button[contains(@class,'orangehrm-login-button')]");
	}

	public void loginIntoApplication(String usr, String pass) {
		username.fill(usr);
		password.fill(pass);
		loginBtn.click();

	}
	
	public LoginPage setUsername(String user) {
		username.fill(user);
		return this;
	}
	
	public LoginPage setPassword(String pass) {
		password.fill(pass);
		return this;
	}
	
	public LoginPage clickOnLoginButton() {
		loginBtn.click();
		return this;
	}
}
