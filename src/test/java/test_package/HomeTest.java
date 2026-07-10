package test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_package.BaseClass;


public class HomeTest extends BaseClass
{
	@Test(priority = 1)
	public void title()
	{
		test = extent.createTest("HomePage Title Verification");
//		HomePage hm_obj = new HomePage(driver);   this is common so declared in baseclass so we can access it anywhere required
		String actualtitle = hm_obj.tit_val();
//		System.out.println(actualtitle);
		String expectedtitle = "Swag Labs";
		Assert.assertEquals(actualtitle, expectedtitle);
	}
	
	@Test(priority = 2)
	public void text()
	{
		
		test = extent.createTest("Products Text Verification");
//		HomePage hm_obj = new HomePage(driver);
		String pg_src = hm_obj.txt_val();
		String expectedtext = "Products";
//		System.out.println("Check: " + pg_src.contains(expectedtext));
		Assert.assertTrue(pg_src.contains(expectedtext));
//		if(pg_src.contains(expectedtext))
//		{
//			System.out.println("Text is Present");
//		}
//		else
//		{
//			System.out.println("Text is not Present");
//		}
	}
	
	@Test(priority = 3)
	public void addtocart() throws Exception
	{
		test = extent.createTest("Product - Add to cart");
		hm_obj.filt_dpdw();
	}
}
