
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class PaymentPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators
    private final By cardNumberBox = By.xpath("(//input[@name='card_number'])[1]");
    private final By makePaymentBtn = By.xpath("//input[@value='Make Payment']");
    private final By orderIdLocator = By.xpath("//tbody/tr[4]/td/p/b");

    public PaymentPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterCardNumber(String cardNumber) {
        WebElement input = wait.waitForVisibility(cardNumberBox);
        input.clear();
        input.sendKeys(cardNumber);
    }

    public void clickMakePaymentBtn() {
        WebElement button = wait.waitForClickable(makePaymentBtn);
        button.click();
        // Optionally: return new ConfirmationPage(driver, wait);
    }

    /**
     * Returns the order ID text from the page.
     */
    public String getOrderId() {
        WebElement orderIdEl = wait.waitForVisibility(orderIdLocator);
        return orderIdEl.getText().trim();
    }
}
