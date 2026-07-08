package test_Classes;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.aventstack.extentreports.Status;

import base_Classes.BaseClassExtent;
import pom_Classes.Login_page;
import utility_Classes.ScreenshotUtils;

public class TestClassExtent extends BaseClassExtent{
	@Test
	public void LoginTest()
	{
		test=extent.createTest("Login Test -OrangeHrm");
		
		try {
			Login_page login=new Login_page(driver);
			test.log(Status.INFO,"Entering username");
			login.enterUsername("Admin");
			
			test.log(Status.INFO,"Entering password");
			login.enterPassword("admin123");
			
			test.log(Status.INFO,"clicking Login button");
			login.clickLogin();
			
			
			Assert.assertTrue(driver.getCurrentUrl().contains("dashboard"));
			test.log(Status.PASS, "Login Test Passed");
		}
		
		catch(AssertionError e)
		{
			String path=ScreenshotUtils.captureScreenshot(driver,"LoginFail");
			
			test.addScreenCaptureFromPath(path);
			test.log(Status.FAIL, "Login Test Failed"+ e.getMessage());
			
			throw e;
		}
		
		
		
		
	}
}
