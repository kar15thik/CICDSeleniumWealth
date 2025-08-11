package utils;


import org.openqa.selenium.Dimension;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.firefox.FirefoxDriver;

import io.github.bonigarcia.wdm.WebDriverManager;


public class DriverManager {

	
	private static final ThreadLocal<WebDriver>  threadDriver = new ThreadLocal<>();
	
	
	
	
	private DriverManager() {
        // private constructor to prevent instantiation

		
	}
	
	/**
     * Returns current WebDriver instance.
     * @return WebDriver
     */
	
	public static WebDriver getDriver() {
		return threadDriver.get();
		
		
	}
	
	public static void setDriver(WebDriver driverinstance) {
		
		threadDriver.set(driverinstance);
	}
	
	
	
	 /**
     * Quits WebDriver.
     */
	public static void quitDriver() {
		
		WebDriver driver = threadDriver.get();
		
		if(driver!=null) {
			try {
				
				driver.quit();
				System.out.println("Webdriver instance quit for thread"+Thread.currentThread().getName());
				
			} finally {
				
				threadDriver.remove();
				

				
			}
			
			
		}
		
	}
	
  
	  /**
     * Initializes WebDriver.
     */
	
public static void initDriver() {
	


	String url = ConfigReader.get("url");
		
	WebDriver driver = threadDriver.get();
	
	
	String browser = System.getProperty("browser")!=null?System.getProperty("browser"): ConfigReader.get("browser");
		
		try {
			
			switch (browser.toLowerCase()) {
			
	
			case "chrome":WebDriverManager.chromedriver().setup();
			              
			               driver = new ChromeDriver();
			               break;
			               
			               
			case "chromeheadless":WebDriverManager.chromedriver().setup();
                                  ChromeOptions options = new ChromeOptions();
                                   options.addArguments("headless");
                                   driver = new ChromeDriver(options);
                                   driver.manage().window().setSize(new Dimension(1440,900));//fullscreen in headless mode
                                    break;
			
			               
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				break;
				
				

			default:throw new IllegalArgumentException("unsupported browser type:"+browser);
			
			}
			
			DriverManager.setDriver(driver);
			driver.manage().window().maximize();
			driver.get(url);
			
		} catch (Exception e) {
			
			e.printStackTrace();
			throw new RuntimeException("Failed to initialize webdriver for browser"+browser , e);
		}

		
	}
	
	

}



