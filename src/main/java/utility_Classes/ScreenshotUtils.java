package utility_Classes;



import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {

	public static String captureScreenshot(WebDriver driver, String screenshotName) {
        // Changed "hh" to "HH" for 24-hour format to prevent identical file names in AM/PM
        String dateName = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
        TakesScreenshot ts = (TakesScreenshot) driver;
        File source = ts.getScreenshotAs(OutputType.FILE);
        
        // Using File.separator ensures it works seamlessly on both Windows and Mac/Linux
        String destination = System.getProperty("user.dir") + File.separator + "screenshots" 
                + File.separator + screenshotName + "_" + dateName + ".png";
        
        try {
            FileUtils.copyFile(source, new File(destination));
        } catch (IOException e) {
            System.err.println("Failed to capture screenshot: " + e.getMessage());
        }
        
        return destination;
    }
}
