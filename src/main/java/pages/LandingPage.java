package pages;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import utils.WaitUtils;

public class LandingPage {

    private final WebDriver driver;
    private final WaitUtils wait;

    private final By enterLink = By.linkText("ENTER");

    public LandingPage(WebDriver driver, WaitUtils wait) {
        this.driver = driver;
        this.wait = wait;
        PageFactory.initElements(driver, this);
    }

    public void clickEnter() {
        wait.waitForClickable(enterLink).click();
        // return new HomePage(driver, wait);
    }
}
