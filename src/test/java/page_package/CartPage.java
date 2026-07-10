package page_package;


import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage 
{
	WebDriver driver;
	
	//object repository
//	@FindBy(xpath = "//*[@id=\"header_container\"]/div[2]/span")WebElement your_cart;
	@FindBy(xpath = "//*[@id=\"remove-sauce-labs-bike-light\"]")WebElement remove;
	@FindBy(xpath = "//*[@id=\"continue-shopping\"]")WebElement cont_shp;
	@FindBy(xpath = "//*[@id=\"checkout\"]")WebElement checkout;
	
	//constructor
	public CartPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//actions or methods
	public String txt()
	{
		return driver.getPageSource();
	}
	
	public boolean rem_enb()
	{
		return remove.isEnabled();
	}
	
	public boolean cs_enb()
	{
		return cont_shp.isEnabled();
	}
	
	public void chkt()
	{
		checkout.click();
	}
}
