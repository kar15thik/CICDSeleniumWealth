package com.karatwealth.pages;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utils.LoggerUtils;

public class Loginpage {

	WebDriver driver;  // class-level variable


	//Constructor
	public Loginpage(WebDriver driver) {

		this.driver=driver;  // assigning local to global
		PageFactory.initElements(driver,this);
	}


//Locators

	@FindBy(xpath="//input[@placeholder='Enter Name']")
	private WebElement  enterName ;


	@FindBy(xpath="//span[text()='Get OTP']")
	private WebElement clickOtpButton;


	
	public void enterName() {
		
        LoggerUtils.info("sending input");

		enterName.click();
		enterName.sendKeys("karthik");

	}



	









}


