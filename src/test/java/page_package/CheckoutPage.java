package page_package;

import java.io.File;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage 
{
	WebDriver driver;
	
	//objectrepository
	@FindBy(xpath = "//*[@id=\"first-name\"]")WebElement firstname;
	@FindBy(xpath = "//*[@id=\"last-name\"]")WebElement lastname;
	@FindBy(xpath = "//*[@id=\"postal-code\"]")WebElement zipcode;
	@FindBy(xpath = "//*[@id=\"continue\"]")WebElement contin;
	@FindBy(xpath = "//*[@id=\"finish\"]")WebElement finish;
	
	//constructor
	public CheckoutPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	//methods
	public String pg_source1()
	{
		return driver.getPageSource();
	}
	
	public void enterinput(String fst, String lst, String post) 
	{
		firstname.sendKeys(fst);
		lastname.sendKeys(lst);
		zipcode.sendKeys(post);
	}
	
	public void con()
	{
		contin.click();
	}
	
	public String pg_source2()
	{
		return driver.getPageSource();
	}
	
	public void fin()
	{
		finish.click();
	}
	
	public void scrnsht() throws Exception 
	{
		File srn = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);
		FileHandler.copy(srn, new File("C:\\Users\\RAINA\\Desktop\\Selenium Config\\Screenshots\\SwagOrderPlaced.png"));
		FileHandler.copy(srn, new File("./Screenshot/Checkout.png"));
	}
}
