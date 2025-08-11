package com.karatwealth.testpage;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.karatwealth.pages.Loginpage;
import com.karatwealth.test.BaseTest;

import utils.DriverManager;
import utils.LoggerUtils;

public class LoginTest extends BaseTest {
	
	
	

@Test(description="verify with valid creds")
	public void testLoginWithValidCreds() {
	
    LoggerUtils.info("==== Test Started: testLoginWithValidCreds ====");

		Loginpage loginPage = new Loginpage(DriverManager.getDriver());
		
		loginPage.enterName();
		
		
        LoggerUtils.info("==== Test Completed: testLoginWithValidCreds ====");

		
		
	}

}