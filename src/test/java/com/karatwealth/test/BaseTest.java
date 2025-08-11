package com.karatwealth.test;



import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;

import utils.DriverManager;
import utils.LoggerUtils;

public class BaseTest {

	@BeforeMethod(alwaysRun=true)
	public void setUp() {
        LoggerUtils.info("==== Test Setup ====");

		DriverManager.initDriver();
		
		
	}
	
	@AfterMethod(alwaysRun=true)
	public void tearDown() {
		
        LoggerUtils.info("==== Test Teardown ====");

		DriverManager.quitDriver();

		
	}

	
	
	
	
	
	
}
