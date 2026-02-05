
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement; // <-- make sure this import exists
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class ZipCodePage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // Keep By locators because WaitUtils expects By
    private final By zipcodeInput = By.xpath("//input[@name='zip_code']");
    private final By continueButton = By.xpath("//input[@type='submit' and @value='Continue']");

    public ZipCodePage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    /**
     * Enters the zipcode if it is non-empty and length is 6 (as per your current rule).
     * Clears any existing text before typing.
     */
    public void enterZipcode(String zipcode) {
        if (zipcode != null && !zipcode.isEmpty() && zipcode.length() == 6) {
            WebElement input = wait.waitForVisibility(zipcodeInput);
            input.clear();
            input.sendKeys(zipcode);
        }
        // else: you may log or throw an IllegalArgumentException if needed
    }

    public void clickContinue() {
        WebElement button = wait.waitForClickable(continueButton);
        button.click();
        // Optionally return next page: return new SignupPage(driver, wait);
    }
}
