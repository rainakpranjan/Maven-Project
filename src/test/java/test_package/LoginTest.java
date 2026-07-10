package test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_package.BaseClass;


public class LoginTest extends BaseClass
{
	@Test(priority = 1)
	public void login_method() throws Exception
	{
		test = extent.createTest("Login");         //add this line in every test method in test class; inside "" give the name to represent the corresponding test method to display on report
//		LoginPage lg_obj = new LoginPage(driver);        this is common so declared in baseclass so we can access it anywhere required
		lg_obj.login("standard_user", "secret_sauce");
		Thread.sleep(2000);
	}
	
	@Test(priority = 2)
	public void login_validation() throws Exception
	{
		test = extent.createTest("URL Validation");
//		LoginPage lg_obj = new LoginPage(driver);
		String actualurl = lg_obj.login_val();
		String expectedurl = "https://www.saucedemo.com/inventory.html";
		Assert.assertEquals(actualurl, expectedurl);
//		Thread.sleep(3000);
	}
}
