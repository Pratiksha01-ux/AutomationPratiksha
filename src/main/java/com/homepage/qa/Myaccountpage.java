package com.homepage.qa;

import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.qa.Baseclass;

public class Myaccountpage extends Baseclass{
	
	WebDriver driver;
	
	public Myaccountpage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}

	
	@FindBy (tagName="a")
	 private List<WebElement> links;
	
	
	public int linksofpage() {
		
	 return links.size();
	}
		
	}
	
	

