package base_Classes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;

import io.github.bonigarcia.wdm.WebDriverManager;
import utility_Classes.Extent_manager;

public class BaseClassExtent {
	protected WebDriver driver;  //protected so subclass can access
	protected static ExtentReports extent;
	protected static ExtentTest test;
	
	@BeforeSuite
	public void startReport()
	{
		//Initialize Extent Report once per suite
		 extent=Extent_manager.getInstance();
	}
	
	
	  @BeforeClass
		//setUp method to initialize browser
		public void setUp()
		{
			WebDriverManager.chromedriver().setup();  
		  driver=new ChromeDriver();
		  driver.manage().window().maximize();
	        driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	        
	        // Launch OrangeHRM application
	        driver.get("https://opensource-demo.orangehrmlive.com/web/index.php/auth/login");
	        
		 
	      
		}

	  @AfterClass
		//Teardown method to close browser
		public void tearDown()
		{
			if(driver!=null)
			{
				driver.quit();
		      }
		}


	  @AfterSuite
	  
	  public void endReport()
	  {
		  if(extent!=null)
		  {
			  extent.flush();
		  }
	  }
}
