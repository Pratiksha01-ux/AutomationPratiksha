package com.baseclass.qa;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Baseclass {
	
	public  WebDriver driver;
	
	public void initialize() {
		
		 driver = new ChromeDriver();
		driver.get("https://awesomeqa.com/ui/");
		driver.manage().window().maximize();
	}

	
	public String  VerifyTitle() {
		
		return driver.getTitle(); 
	}
	
	
	
	
	
}
	

