package com.homepage.qa;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.WebElement;

public class homepage {
	
	WebDriver driver;
	
	public homepage (WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy (xpath="//a[@title='My Account']")
	WebElement myaccount;
	
	@FindBy(linkText="Login")
	WebElement login;
	
	public void clickonmyaccount() {
	
	myaccount.click();
	
	}

   public void clickonlogin() {
	   login.click();
   }
	
}
