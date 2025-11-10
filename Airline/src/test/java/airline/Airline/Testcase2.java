package airline.Airline;

import java.lang.reflect.Array;
import java.util.Arrays;
import java.util.List;

import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class Testcase2 extends BaseClass {
	
	@Test(priority=1)
	public void Testcase1()
	{
		HomePage HP= new HomePage(driver);
		SoftAssert a= new SoftAssert();
		HP.usernamee("standard_user");
		HP.passwordd("secret_sauce");
		HP.submitt();
		HP.addtoCart();
		String count=HP.countt();
		
		a.assertEquals(count,"1");
		a.assertAll();
		
	}
	
	
}