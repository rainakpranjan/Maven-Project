package page_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage 
{
	WebDriver driver;
	
	//object repository
	@FindBy(xpath = "//*[@id=\"user-name\"]") WebElement username;
	@FindBy(xpath = "//*[@id=\"password\"]") WebElement password;
	@FindBy(xpath = "//*[@id=\"login-button\"]") WebElement loginbtn;
	
	//method1 or actions
	public void login(String user, String pass)
	{
		username.sendKeys(user);
		password.sendKeys(pass);
		loginbtn.click();
	}
	
	//method2
	public String login_val()
	{
		String act_url = driver.getCurrentUrl();
		return act_url;
	}
	
	//constructor
	public LoginPage(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
}
