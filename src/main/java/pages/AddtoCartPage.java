
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class AddtoCartPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // By locators (to work with your WaitUtils)
    private final By addToCartBtn = By.xpath("//tbody/tr[1]/td[2]/p/a/img");
    private final By cartLink = By.linkText("Shopping Cart");

    public AddtoCartPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void clickAddToCartBtn() {
        WebElement button = wait.waitForClickable(addToCartBtn);
        button.click();
    }

    public void clickOnCart() {
        WebElement link = wait.waitForClickable(cartLink);
        link.click();
        // Optionally: return new CartPage(driver, wait);
    }
}
