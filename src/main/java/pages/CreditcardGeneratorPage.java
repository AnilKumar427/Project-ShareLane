
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class CreditcardGeneratorPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Locators (By-based to work with your WaitUtils)
    private final By cardGeneratorLink = By.linkText("Credit Card Generator");
    private final By generateCardBtn = By.xpath("//input[@value='Generate Credit Card']");
    private final By cardNumber = By.xpath("//tbody/tr[2]/td[2]/span/b");
    // Use the actual visible text in linkText, not the HTML entity
    private final By goBackBtn = By.linkText("<---Back");

    public CreditcardGeneratorPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void clickOnGeneratorLink() {
        WebElement link = wait.waitForClickable(cardGeneratorLink);
        link.click();
    }

    public void clickOnGenerateBtn() {
        WebElement button = wait.waitForClickable(generateCardBtn);
        button.click();
    }

    /**
     * Returns the generated card details text.
     */
    public String getCardDetails() {
        WebElement numberEl = wait.waitForVisibility(cardNumber);
        return numberEl.getText().trim();
    }

    /**
     * Clicks the "<---Back" link three times to return to the payment page.
     * Uses centralized waits for each click.
     */
    public void goBackToPayment() {
        for (int i = 0; i < 3; i++) {
            WebElement backLink = wait.waitForClickable(goBackBtn);
            backLink.click();
        }
        // Optionally: return new PaymentPage(driver, wait);
    }
}
