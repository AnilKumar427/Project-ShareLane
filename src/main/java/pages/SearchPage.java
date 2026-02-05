
package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class SearchPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    // By locators (to work with your WaitUtils)
    private final By searchBox = By.xpath("//input[@name='keyword']");
    private final By searchBtn = By.xpath("//input[@value='Search']");

    public SearchPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void enterBookName(String book) {
        WebElement input = wait.waitForVisibility(searchBox);
        input.clear();
        input.sendKeys(book);
    }

    public void clickSearchBtn() {
        WebElement button = wait.waitForClickable(searchBtn);
        button.click();
        // If this navigates to a results page, consider:
        // return new SearchResultsPage(driver, wait);
    }
}
