
package utils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

public class Driverfactory {
    public static WebDriver createDriver(String browser) {
        WebDriver driver;
        if (browser == null || browser.isEmpty()) {
            browser = "edge";
        }

        switch (browser.toLowerCase()) {
            case "edge":
                // Selenium Manager will handle the driver
                EdgeOptions edgeOptions = new EdgeOptions();
                driver = new EdgeDriver(edgeOptions);
                break;

            case "chrome":
                driver = new org.openqa.selenium.chrome.ChromeDriver();
                break;

            case "firefox":
                driver = new org.openqa.selenium.firefox.FirefoxDriver();
                break;

            default:
                throw new IllegalArgumentException("Unsupported browser: " + browser);
        }

        driver.manage().window().maximize();
        return driver;
    }
}
