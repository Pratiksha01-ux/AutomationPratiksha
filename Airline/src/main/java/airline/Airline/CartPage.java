package airline.Airline;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	
	WebDriver driver;
	public CartPage(WebDriver driver)
	{
		
		PageFactory.initElements(driver,this);
	}

	
	@FindBy(xpath="//a[@class=\"shopping_cart_link\"]")
	WebElement cartclick;
	
	@FindBy(xpath="//div[@class=\"inventory_item_name\"]")
	WebElement ItemText;
	
	@FindBy(xpath="//button[@id=\"checkout\"]")
	WebElement checkout;
	
	
	public void clickcart()
	{
		cartclick.click();
	}
	
	public String Text()
	{
		return ItemText.getText();
	}
	
	public void clickCheckout()
	{
		checkout.click();
	}
	
}
