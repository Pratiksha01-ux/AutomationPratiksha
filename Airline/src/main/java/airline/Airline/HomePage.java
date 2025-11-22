package airline.Airline;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class HomePage {

	WebDriver driver;
	public HomePage(WebDriver driver)
	{
		this.driver=driver;
		PageFactory.initElements(driver,this);
	}
	
	
	@FindBy(xpath="//input[@id=\"user-name\"]")
	WebElement username;
	
	@FindBy(xpath="//input[@id=\"password\"]")
	WebElement password;
	
	@FindBy(xpath="//input[@id=\"login-button\"]")
	WebElement submit;
	
	By products= By.xpath("//img[@class=\"inventory_item_img\"]");
	
	By productname=By.xpath("//div[@class=\"inventory_item_name \"]");
	
	@FindBy(xpath="//button[@id=\"add-to-cart-sauce-labs-backpack\"]")
	WebElement cart;
	
	@FindBy(xpath="//a[@class=\"shopping_cart_link\"]")
	WebElement cartcount;
	
	public void usernamee(String usernames)
	{
		username.sendKeys(usernames);
		
	}
	
	
	public void passwordd(String passwords)
	{
		password.sendKeys(passwords);
		
	}
	
	public void submitt()
	{
		submit.click();
		
	}
	
	public void alert()
	{
		driver.switchTo().alert().accept();
	}
	
	public int images()
	{
		List<WebElement> list = driver.findElements(products);
	return	list.size();
	}
	
	public List<String> getAllproducts()
	{
		 List<WebElement>  elements=     driver.findElements(productname);
		 
		 List<String> names = new ArrayList<>();
		 
		 for(  WebElement e:        elements)
		 {
			 names.add(e.getText());
		 }
		
		return names;
		
	}
	
	public void addtoCart()
	{
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(20));
		wait.until(ExpectedConditions.visibilityOf(cart));
		cart.click();
	}
	
	public String countt()
	{
		return cartcount.getText();
	}
	
}
