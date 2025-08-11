package utils;

import java.io.File;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

public class ScreenshotUtils {
	
	
	public static String getScreenshot(WebDriver driver , String testName) {
		
		 TakesScreenshot ts = (TakesScreenshot)driver;
		 try {
			 File source = ts.getScreenshotAs(OutputType.FILE);
			 String timeStamp = new SimpleDateFormat("dd-MM-yyyy_HH-mm-ss").format(new Date());

			 String despath = System.getProperty("user.dir")+"\\screenshots\\"+testName+"_"+timeStamp+".png";
			 
			// Path used in report
			 

			 File dest = new File(despath);
			FileUtils.copyFile(source, dest);
			
			return despath;
			 

		} catch (Exception e) {
			
			LoggerUtils.error("Observed exception while copying files",e);
			return null;
		}
		 
		
		
	}

}
