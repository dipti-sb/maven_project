package base_Classes;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import io.github.bonigarcia.wdm.WebDriverManager;

public class BaseClass {

	public WebDriver driver;  //protected so subclass can access
	  
	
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
}
