package airline.Airline;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Testcase3 extends BaseClass{

	
	@Test(priority=1)
	public void Testcase33()
	{
		HomePage HP= new HomePage(driver);
		SoftAssert a= new SoftAssert();
		HP.usernamee("standard_user");
		HP.passwordd("secret_sauce");
		HP.submitt();
		HP.addtoCart();
		CartPage CP = new CartPage(driver);
		CP.clickcart();
		String text=CP.Text();
		a.assertEquals(text,"Sauce Labs Backpack");
		a.assertAll();
		
		CP.clickCheckout();
		Checkout CO= new Checkout (driver);
		CO.Firstnamee("Manoj");
		CO.lastnamee("Naik");
		CO.zipCode("343434");
		CO.continueClick();
	double ItemTotal=	CO.getItemtotal();
	double Tax=CO.getTax();
	double Total=CO.getTotal();
	
	
	a.assertEquals(ItemTotal+Tax,Total);
	a.assertAll();
		
}
}