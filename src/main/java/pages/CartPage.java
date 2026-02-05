
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class CartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By checkoutBtn = By.xpath("//input[@value='Proceed to Checkout']");
    private final By testPortalLink = By.linkText("Test Portal");

    public CartPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void clickOnCheckoutBtn() {
        WebElement button = wait.waitForClickable(checkoutBtn);
        button.click();
        // Optionally: return new CheckoutPage(driver, wait);
    }

    public void clickOnTestPortalLink() {
        WebElement link = wait.waitForClickable(testPortalLink);
        link.click();
        // Optionally: return new TestPortalPage(driver, wait);
    }
}
