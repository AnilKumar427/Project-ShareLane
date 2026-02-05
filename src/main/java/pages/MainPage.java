package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class MainPage {

	private final WebDriver driver;
	private final WaitUtils wait;

	// Keep using By since WaitUtils works with By locators
	private final By signUpLink = By.linkText("Sign up");

	// Inject WaitUtils (no changes to its implementation)
	public MainPage(WebDriver driver, WaitUtils wait) {
		this.driver = driver;
		this.wait = wait;
		PageFactory.initElements(driver, this);
	}

	public void clickSignUp() {
		// Use centralized wait for stability
		wait.waitForClickable(signUpLink).click();
	}
}
