
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class SignupForm {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By firstNameBox = By.xpath("//input[@name='first_name']");
    private final By lastNameBox = By.xpath("//input[@name='last_name']");
    private final By emailBox = By.xpath("//input[@name='email']");
    private final By password1Box = By.xpath("//input[@name='password1']");
    private final By password2Box = By.xpath("//input[@name='password2']");
    private final By registerBtn = By.xpath("//input[@value='Register']");

    public SignupForm(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterFirstName(String firstName) {
        WebElement input = wait.waitForVisibility(firstNameBox);
        input.clear();
        input.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        WebElement input = wait.waitForVisibility(lastNameBox);
        input.clear();
        input.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        WebElement input = wait.waitForVisibility(emailBox);
        input.clear();
        input.sendKeys(email);
    }

    public void enterPassword1(String password1) {
        WebElement input = wait.waitForVisibility(password1Box);
        input.clear();
        input.sendKeys(password1);
    }

    public void enterPassword2(String password2) {
        WebElement input = wait.waitForVisibility(password2Box);
        input.clear();
        input.sendKeys(password2);
    }

    public void clickRegisterBtn() {
        wait.waitForClickable(registerBtn).click();
        // Optionally return next page: return new ConfirmationPage(driver, wait);
    }
}
