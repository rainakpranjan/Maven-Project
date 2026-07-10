package test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_package.BaseClass;

public class CheckoutTest extends BaseClass
{
	@Test(priority = 1)
	public void text_valid()
	{
		test = extent.createTest("Checkout Text Verification1");
		String pagesrc1 = cop_obj.pg_source1();
		Assert.assertTrue(pagesrc1.contains("Checkout: Your Information"));
	}
	
	@Test(priority = 2)
	public void setvalues() throws Exception
	{
		test = extent.createTest("Checkout setvalues");
		cop_obj.enterinput("Kiran", "Lal", "1234");	
		Thread.sleep(2000);
	}
	
	@Test(priority = 3)
	public void con_clk()
	{
		test = extent.createTest("Continue Click");
		cop_obj.con();
	}
	
	@Test(priority = 4)
	public void txt_valid() throws Exception
	{
		test = extent.createTest("Checkout Text Verification2");
		Thread.sleep(2000);
		String pagesrc2 = cop_obj.pg_source2();
		Assert.assertTrue(pagesrc2.contains("Checkout: Overview"));
	}
	
	@Test(priority = 5)
	public void fin_clk() throws Exception
	{
		test = extent.createTest("Finish Click");
		cop_obj.fin();
		Thread.sleep(3000);
	}
	
	@Test(priority = 6)
	public void screensht() throws Exception 
	{
		test = extent.createTest("Screenshot");
		cop_obj.scrnsht();
		System.out.println("Screenshot saved successfully");
	}
}
