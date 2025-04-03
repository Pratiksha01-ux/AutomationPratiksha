package com.testscripts;



import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.baseclass.qa.Baseclass;
import com.homepage.qa.Myaccountpage;
import com.homepage.qa.homepage;
import com.homepage.qa.loginpage;

public class Testcases  extends Baseclass {
	
   
	homepage Homepage ;
	loginpage	Loginpage;
	Myaccountpage myaccountpage;
	
	@BeforeTest
	public void setup() {
		
		initialize();
		Homepage = new homepage(driver);
	}
	
	
	
	
   
	@Test(priority=1)
	public void Registercustomer() throws InterruptedException {
	
		Thread.sleep(5000);
		Homepage.clickonmyaccount();
		Homepage.clickonlogin();
	}
	
	
	@Test(priority=2)
	public void EnterEmaill() throws IOException {
		
		Loginpage = new loginpage(driver);
		Loginpage.Enteremail();
		Loginpage.Enterpassword();
		Loginpage.signin();
		String actualTitle = VerifyTitle();
		String expectedTitle = "My Account";
		if(actualTitle.equals(expectedTitle)) {
			System.out.println("Login successfull" + actualTitle);
		}
		
		else {
			System.out.println("Login is not successfull" + expectedTitle);
		}
		
	}
	
	@Test(priority=3)
	public void getmyaccountpagelinks() {
		myaccountpage = new Myaccountpage(driver);
		int totallinks = myaccountpage.linksofpage();
		if(totallinks>0) {
			
			System.out.println("No of links" + totallinks);
		}else {
			System.out.println("No links found");
		}
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
        Long jsCount = (Long) js.executeScript("return document.querySelectorAll('a').length;");
        System.out.println("Total Links Found (JavaScript): " + jsCount);
        
        if(totallinks==jsCount.intValue()) {
        	System.out.println("Value is proper");
        }
        else {
        	
        	System.out.println("Value is not proper");
        }
	}
	
	
	
}
