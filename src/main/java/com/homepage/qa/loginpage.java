package com.homepage.qa;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.google.common.io.Files;

public class loginpage {

	WebDriver driver;
	
	public loginpage(WebDriver driver) {
		
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(id="input-email")
	WebElement Email;
	
	@FindBy(id="input-password")
	WebElement password;
	
	@FindBy (xpath="//input[@value=\"Login\"]")
	WebElement Login;
	
	Properties p = new Properties();
	FileReader f;
	
	
	public void Enteremail() throws IOException {
	
	
	f = new FileReader("./TestData/Data.properties");
	p.load(f);	
		Email.sendKeys(p.getProperty("emmail"));
		File src = ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		Files.copy(src,new File("./screenshot/image.png"));
	}
	
	
	public void Enterpassword() throws IOException {
		
		f = new FileReader("./TestData/Data.properties");
		p.load(f);
		password.sendKeys(p.getProperty("password"));
	}
	
	
	public void signin() {
		
		Login.click();
	}
}
