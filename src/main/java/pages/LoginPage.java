
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators (By-based to work with your WaitUtils)
    private final By emailBox = By.xpath("//input[@name='email']");
    private final By passwordBox = By.xpath("//input[@name='password']");
    private final By loginBtn = By.xpath("//input[@value='Login']");

    public LoginPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterEmail(String email) {
        WebElement input = wait.waitForVisibility(emailBox);
        input.clear();
        input.sendKeys(email);
    }

    public void enterPassword(String password) {
        WebElement input = wait.waitForVisibility(passwordBox);
        input.clear();
        input.sendKeys(password);
    }

    public void clickLogin() {
        WebElement button = wait.waitForClickable(loginBtn);
        button.click();
        // If this navigates to a specific page, consider returning it:
        // return new AccountHomePage(driver, wait);
    }
}
