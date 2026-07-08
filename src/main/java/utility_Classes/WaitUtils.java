package utility_Classes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WaitUtils {

	// Wait until element is visible
    public static void waitForVisible(WebDriver driver, WebElement element, int timeInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds))
                .until(ExpectedConditions.visibilityOf(element));
    }

    // Wait until element is clickable
    public static void waitForClickable(WebDriver driver, WebElement element, int timeInSeconds) {
        new WebDriverWait(driver, Duration.ofSeconds(timeInSeconds))
                .until(ExpectedConditions.elementToBeClickable(element));
    }
}
