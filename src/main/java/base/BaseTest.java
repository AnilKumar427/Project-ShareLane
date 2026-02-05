
package base;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.AfterSuite;

import utils.ConfigReader;
import utils.Driverfactory;

import java.time.Duration;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BaseTest {
    protected WebDriver driver;
    protected WebDriverWait wait;
    protected ConfigReader config;

    @BeforeSuite(alwaysRun = true)
    public void setUpSuite() {
        // Load config
        config = new ConfigReader("src/main/resources/Config.properties");

        // Create WebDriver
        driver = Driverfactory.createDriver(config.get("browser"));

        // Explicit wait
        int explicitWaitTime = config.getInt("explicitWait");
        wait = new WebDriverWait(driver, Duration.ofSeconds(explicitWaitTime));

        // (Optional) maximize window for consistency
        try {
            driver.manage().window().maximize();
        } catch (Exception ignored) {}

        // Navigate to base URL
        driver.get(config.get("baseUrl"));
    }

    @AfterSuite(alwaysRun = true)
    public void tearDownSuite() {
        if (driver != null) {
            driver.quit();
        }
    }
}
