package airline.Airline;

import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Testcase1 extends BaseClass{
	
	
	@Test(priority=1)
	public void Testcase1()
	{
		HomePage HP= new HomePage(driver);
		SoftAssert a= new SoftAssert();
		HP.usernamee("standard_user");
		HP.passwordd("secret_sauce");
		HP.submitt();
		int count = HP.images();
		
		a.assertEquals(count,6,"product count is wrong");
		a.assertAll();
		
		
		
	}
	
	
	
	@Test(priority=2)
	public void Testcase2()
	{
		HomePage HP= new HomePage (driver);
		SoftAssert a = new SoftAssert();
		
		List<String> actual = HP.getAllproducts();
		 List <String> expected = Arrays.asList("Sauce Labs Backpack","Sauce Labs Bike Light","Sauce Labs Bolt T-Shirt","Sauce Labs Fleece Jacket","Sauce Labs Onesie","Test.allTheThings() T-Shirt (Red)");
		
		a.assertEquals(actual, expected);
		a.assertAll();
		
	}
}
