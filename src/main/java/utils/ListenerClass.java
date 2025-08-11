package utils;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;

public class ListenerClass implements ITestListener{

	
	ExtentReports extent = ExtentReportClass.getReportObject();
	
	ThreadLocal<ExtentTest>    extentThread = new ThreadLocal<>();
	
	@Override
    public void onTestStart(ITestResult result) {
        System.out.println("Test Started: " + result.getName());
        
        ExtentTest test= extent.createTest(result.getName());
        
        extentThread.set(test);
        System.out.println("ExtentTest object: " + extentThread.get());

        

    }

    @Override
    public void onTestSuccess(ITestResult result) {
        System.out.println("Test Passed: " + result.getName());
        
        extentThread.get().pass("Test passed");
        System.out.println("ExtentTest object onTestSuccess: " + extentThread.get());

    }

    @Override
    public void onTestFailure(ITestResult result) {
        System.out.println("Test Failed: " + result.getName());
        
        
        extentThread.get().fail(result.getThrowable());
        
        //capturescreenshot
        
        Object testInstance = result.getInstance();
        
        //  Directly get driver from DriverManager

        WebDriver driver = DriverManager.getDriver();
        
        String screenshotPath = ScreenshotUtils.getScreenshot(driver, result.getName());
        if (screenshotPath != null) {
        	extentThread.get().fail("Test Failed",
                MediaEntityBuilder.createScreenCaptureFromPath(screenshotPath).build());
        }
        
        System.out.println("ExtentTest object onTestFailure: " + extentThread.get());

        
        
        
    }

    @Override
    public void onTestSkipped(ITestResult result) {
        System.out.println("Test Skipped: " + result.getName());
        
        extentThread.get().skip("Test Skipped");
        System.out.println("ExtentTest object onTestSkipped: " + extentThread.get());


    }

    @Override
    public void onStart(ITestContext context) {
        System.out.println("Test Suite Started: " + context.getName());
        System.out.println("ExtentTest object onStart: " + extentThread.get());

    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Suite Finished: " + context.getName());
		System.out.println("onfinish is called");

        extent.flush(); // IMPORTANT to write everything to the report
        System.out.println("ExtentTest object onFinish: " + extentThread.get());


    }
	
	
	
}
