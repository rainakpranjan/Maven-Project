package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage 
{
	WebDriver driver;
	Select slt;
	
	//object repository
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")WebElement sub_head;
	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/div/span/select") WebElement filter;
	@FindBy(id = "add-to-cart-sauce-labs-bike-light")WebElement prod;
	@FindBy(xpath = "//*[@id=\"shopping_cart_container\"]/a")WebElement cart_icon;
	
	//actions
	public String tit_val()
	{
		String act_tit = driver.getTitle();
		return act_tit;
	}
	
	public String txt_val()
	{
//		String act_txt = sub_head.getText();
//		return act_txt;
		return driver.getPageSource();
	}
	
	public void filt_dpdw() throws Exception
	{
		slt = new Select(filter);
		slt.selectByValue("lohi");
		Thread.sleep(2000);
		prod.click();
		cart_icon.click();
	}
	
	
	//constructor
	public HomePage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
}
