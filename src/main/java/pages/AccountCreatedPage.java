
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class AccountCreatedPage {

    private final  WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By tempEmail = By.xpath("//tbody/tr/td[2]/b");
    private final By tempPassword = By.xpath("//tbody/tr[2]/td[2]");
    private final By hereLink = By.linkText("here");

    public AccountCreatedPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    /**
     * Returns the temporary email text from the page.
     * Uses visibility wait to ensure the element is present and rendered.
     */
    public String getTempEmail() {
        WebElement emailEl = wait.waitForVisibility(tempEmail);
        return emailEl.getText().trim();
    }

    /**
     * Returns the temporary password text from the page.
     * Uses visibility wait for reliability.
     */
    public String getTempPassword() {
        WebElement pwdEl = wait.waitForVisibility(tempPassword);
        return pwdEl.getText().trim();
    }

    /**
     * Clicks the "here" link.
     * If this navigates to a Login page or Home page, consider returning that page object.
     */
    public void clickHere() {
        wait.waitForClickable(hereLink).click();
        // For fluent navigation:
        // return new LoginPage(driver, wait);
    }
}
