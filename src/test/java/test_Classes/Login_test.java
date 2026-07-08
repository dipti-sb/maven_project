package test_Classes;

import java.time.Duration;

import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import base_Classes.BaseClass;
import pom_Classes.Login_page;

@Listeners(listeners.ExtentTestListener .class)
public class Login_test  extends BaseClass {

	@Test(priority = 1)
    public void verifyValidLogin() {
		Login_page loginPage = new Login_page(driver);

        // Individual atomic steps
        loginPage.enterUsername("Admin");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        // Wait for page transition
        new WebDriverWait(driver, Duration.ofSeconds(5))
                .until(ExpectedConditions.urlContains("dashboard"));

        // Verification
        String currentUrl = driver.getCurrentUrl();
        Assert.assertTrue(currentUrl.contains("dashboard"), "Login Failed: Expected Dashboard URL path missing.");
    }

    @Test(priority = 2)
    public void verifyInvalidLogin() {
    	Login_page loginPage = new Login_page(driver);

        // Individual atomic steps
        loginPage.enterUsername("Ad");
        loginPage.enterPassword("admin123");
        loginPage.clickLogin();

        // Verification
        String currentUrl = driver.getCurrentUrl();
        Assert.assertFalse(currentUrl.contains("dashboard"), "Security Threat: Handled illegal access paths incorrectly.");
    }
	
}
