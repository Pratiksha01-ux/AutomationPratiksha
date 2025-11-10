package airline.Airline;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Checkout {
	
	WebDriver driver;
	WebDriverWait wait;
	public Checkout(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	     wait = new WebDriverWait(driver,Duration.ofSeconds(20));
	}
	
	@FindBy(xpath="//input[@id=\"first-name\"]")
	WebElement Firstname;
	
	
	@FindBy(xpath="//input[@id=\"last-name\"]")
	WebElement Lastname;
	
	@FindBy(xpath="//input[@id=\"postal-code\"]")
	WebElement zipcode;
	
	@FindBy(xpath="//input[@id=\"continue\"]")
	WebElement continuee;
	
	@FindBy(xpath="//div[@class=\"summary_subtotal_label\"]")
	WebElement ItemTotal;
	
	@FindBy(xpath="//div[@class=\"summary_tax_label\"]")
	WebElement Tax;
	
	@FindBy(xpath="//div[@class=\"summary_total_label\"]")
	WebElement Total;
	
	public void Firstnamee(String name)
	{
		wait.until(ExpectedConditions.visibilityOf(Firstname));
		Firstname.sendKeys(name);
	}
	
	public void lastnamee(String lname)
	{
		wait.until(ExpectedConditions.visibilityOf(Lastname));
		Lastname.sendKeys(lname);
	}
	
	public void zipCode(String zip)
	{
		wait.until(ExpectedConditions.visibilityOf(zipcode));
		zipcode.sendKeys(zip);
	}
	
	public void continueClick()
	{
		continuee.click();
	}
	
	public double getItemtotal()
	{
	 String txt=ItemTotal.getText();
	  txt=       txt.replaceAll("[^0-9.]","");
	 return  Double.parseDouble(txt);
	 
	}
	
	public double getTax()
	{
	 	String tax=Tax.getText();
	 	  tax=       tax.replaceAll("[^0-9.]", "");
	 	return  Double.parseDouble(tax);
	}
	public double getTotal()
	{
	 String total=Total.getText();
	      total=       total.replaceAll("[^0-9.]", "");
	   return   Double.parseDouble(total);
	}

}
