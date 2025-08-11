package com.karatwealth.pages;
import java.time.Duration;
import java.util.List;

import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.LogManager;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class CommonFunctions {


	private WebDriver driver;


	private WebDriverWait wait;

	private static final Logger logger = LogManager.getLogger(CommonFunctions.class);



	public CommonFunctions(WebDriver driver) {

		this.driver = driver;
		this.wait=new WebDriverWait(driver,Duration.ofSeconds(15));



	}



	//clickElement

	public void clickElement(WebElement element) {

		try {

			wait.until(ExpectedConditions.elementToBeClickable(element)).click();
			logger.info("clicked element");

		} catch (Exception e) {

			logger.error("failed to click element",e);
			throw new RuntimeException("clicked failed"+e.getMessage());

		}

	}


	//sendkeys

	public void sendKeys(WebElement element,String value ) {


		try {
			wait.until(ExpectedConditions.visibilityOf(element));
			element.clear();
			element.sendKeys(value);
			logger.info("sent keys successful");



		} catch (Exception e) {

			logger.error("failed to send keys"+e);
			throw new RuntimeException("sendkeys failed"+e.getMessage());
		}
	}


	public String getText(WebElement element) {


		try {

			String text = wait.until(ExpectedConditions.visibilityOf(element)).getText();
			logger.info("gettext is successful");


			return text;


		} catch (Exception e) {

			logger.error("failed to get text"+e);

			throw new RuntimeException("get text failed"+e.getMessage());
		}
	}

//is displayed
	
	
	public boolean isElementDisplayed(WebElement element) {
		
		
		
		try {
			
			boolean displayed = element.isDisplayed();
			
			logger.info("element is displayed");
			
		return displayed;
			
		} catch (Exception e) {
			
			logger.error("element is not displyed"+e);
			throw new RuntimeException("element is not displayed"+e.getMessage());
		}
	}


//select dropdown
	
	
	public void selectDropDownByVisibleText(WebElement element,String visibleText)
	{
		
		
		try {
			Select select = new Select(element);
			
			select.selectByVisibleText(visibleText);
			
			logger.info("selected from dropdown"+visibleText);
			
		} catch (Exception e) {
			
			logger.error("element is not selected"+e);
			
			throw new RuntimeException("element is not selected from dropdown"+e.getMessage());
		}
		
		
	}
	
	//scroll to element
	
	public void scrollToElement(WebElement element) {
		
		
		
		try {
			((JavascriptExecutor)driver).executeScript("arguments[0].scrollIntoView(true)",element);
			
			logger.info("sroll to element is successful");

			
		} catch (Exception e) {
			
			logger.error("scroll to element is not successful"+e.getMessage());
			
			throw new RuntimeException("scroll to element failed"+e.getMessage());
		}
	}
	
	//javascript click
	
	public void jsClick(WebElement element) {
		
		
		try {
			
			((JavascriptExecutor)driver).executeScript("arguments[0].click()",element);
			
			logger.info("element has been successsfully clicked");
			
		} catch (Exception e) {
			
			logger.error(""+e.getMessage());
			throw new RuntimeException("click via js failed"+e.getMessage());
		}
	}
	
	
	//wait for element list
	
	public List<WebElement> getElements(List<WebElement> elements){
		
		
		try {
			
			wait.until(ExpectedConditions.visibilityOfAllElements(elements));
			
			logger.info("retrieved list of elements"+elements.size());
			return elements;
			
		} catch (Exception e) {
			
			logger.error("failed ot retrieve elements"+e);
			throw new RuntimeException("failed to retrieve elements"+e.getMessage());
			
		}
	}
	
	  // Wait for Element to Disappear
    public void waitForElementToDisappear(WebElement element) {
        try {
            wait.until(ExpectedConditions.invisibilityOf(element));
            logger.info("Element disappeared: ");
        } catch (Exception e) {
            logger.warn("Element did not disappear:");
        }
    }
	
    
    public void waitForTitle(String expectedTitle) {
    	
    	try {
			wait.until(ExpectedConditions.titleContains(expectedTitle));
			logger.info("page title contains",expectedTitle);
    		
		} catch (Exception e) {
			 logger.error("Expected title  not found");
            throw new RuntimeException("Title wait failed: " + expectedTitle);

		}
    	
    	
 
    }
    
    // Hover over Element
    public void hoverOverElement(WebElement element) {
        try {
            new Actions(driver).moveToElement(element).perform();
            
            logger.info("Hovered over element: ");
        } catch (Exception e) {
            logger.error("Hover failed on element: ");
            throw new RuntimeException("Hover failed: " + e.getMessage());
        }
    }
	

}
