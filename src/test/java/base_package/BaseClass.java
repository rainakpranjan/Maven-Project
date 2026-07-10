package base_package;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeTest;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import page_package.CartPage;
import page_package.CheckoutPage;
import page_package.HomePage;
import page_package.LoginPage;

public class BaseClass 
{
	public static WebDriver driver;
	
	//objects
	public static LoginPage lg_obj;
	public static HomePage hm_obj;
	public static CartPage cp_obj;
	public static CheckoutPage cop_obj;
	
	//reports object
	public static ExtentSparkReporter reporter;
	public static ExtentReports extent;
	public static ExtentTest test;
	
	
	
	@BeforeTest
	public void report_browseropen()
	{
	   //to generate report
	  //you need to add code in base class and test classes regarding report generation
		reporter = new ExtentSparkReporter("./Reports/SwagReport.html");
	    reporter.config().setDocumentTitle("SwagAutomationReport");
	    reporter.config().setReportName("Functional Test");
	    reporter.config().setTheme(Theme.STANDARD);
	    
	    extent = new ExtentReports();
	    extent.attachReporter(reporter);
	    
	    extent.setSystemInfo("Hostname", "LocalHost");
	    extent.setSystemInfo("OS", "Windows 11");
	    extent.setSystemInfo("Tester Name", "Raina Ranjan");
	    extent.setSystemInfo("Browser Name", "Chrome");
		
		//used to handle change password popup
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--incognito");
		
		driver = new ChromeDriver(options);
		
		//to open browser
		driver.get("https://www.saucedemo.com/");
		driver.manage().window().maximize();
	}
	
	@BeforeMethod
	public void object_mthd()
	{
		lg_obj = new LoginPage(driver);
		hm_obj = new HomePage(driver);
		cp_obj = new CartPage(driver);
		cop_obj = new CheckoutPage(driver);
	}
	
	
	@AfterMethod
	public void aftmthd(ITestResult result)
	{
		if(result.getStatus()  == ITestResult.FAILURE)
		{
			test.log(Status.FAIL, "Test Case Failed is " + result.getName());
			test.log(Status.FAIL, "Test Case Failed is " + result.getThrowable());
		}
		else if(result.getStatus() == ITestResult.SUCCESS)
		{
			test.pass("Test Passed: " + result.getName());
		}
		else if(result.getStatus() == ITestResult.SKIP)
		{
			test.skip("Test Skipped: " + result.getName());
		}
	}
	
	
	@AfterTest
	public void reportsave_closebrowser()
	{
		extent.flush();  //to save the report
		driver.quit();
	}
	
	
}
