package test_package;

import org.testng.Assert;
import org.testng.annotations.Test;

import base_package.BaseClass;

public class CartTest extends BaseClass
{
	@Test(priority = 1)
	public void txt_val()
	{
		test = extent.createTest("Your Cart Text Verification");
		String pgsrc = cp_obj.txt();
		Assert.assertTrue(pgsrc.contains("Your Cart"));
//or		
//		boolean a = pgsrc.contains("Your Cart");
//		Assert.assertTrue(a);	
	}
	
	@Test(priority = 2)
	public void enb_rem()
	{
		test = extent.createTest("Remove Enable");
		Assert.assertTrue(cp_obj.rem_enb());
//or	boolean value = cp_obj.rem_enb();
//		Assert.assertTrue(value);	
	}
	
	@Test(priority = 3)
	public void enb_cs() throws Exception 
	{
		test = extent.createTest("Continue Shopping Enable");
		Assert.assertTrue(cp_obj.cs_enb());
		Thread.sleep(2000);
	}
	
	@Test(priority = 4)
	public void check()
	{
		test = extent.createTest("Checkout Click");
		cp_obj.chkt();
	}
	
}
