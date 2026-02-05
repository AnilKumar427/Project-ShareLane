package utils;

import java.io.File;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
 
public class ScreenshotUtil {
	public static void captureScreenshot(WebDriver driver, String filePath) {
		try {
			File source = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
			File target = new File(filePath);
			source.renameTo(target);
			System.out.println("Screenshot saved: " + target.getAbsolutePath());
		}catch(Exception e) {
			System.out.println("Failed to capture screenshot: " + e.getMessage());
		}
	}
}