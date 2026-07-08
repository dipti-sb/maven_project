package test_Classes;

import org.testng.Assert;
import org.testng.annotations.Test;
import base_Classes.BaseClass;
import pom_Classes.Login_page;
import testData.ExcelDataProvider;

public class ExcelLoginTest  extends BaseClass   {
	
	// Note: The number of arguments MUST match the columns present in your spreadsheet!
    @Test(dataProvider = "excelData", dataProviderClass = ExcelDataProvider.class)
    public void testLoginFromExcel(String username, String password) {
        
    	Login_page login = new Login_page(driver);
        
        // 1. Perform Login Sequence
        login.enterUsername(username);
        login.enterPassword(password);
        login.clickLogin();

        // 2. Dashboard Landing Assertion
        boolean isDashboardLoaded = driver.getCurrentUrl().contains("dashboard");
        Assert.assertTrue(isDashboardLoaded, "❌ Login validation failed! Dashboard page did not load.");
        
        System.out.println("Successfully validated login access credentials for user: " + username);
    }
}
