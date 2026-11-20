package BaseTest;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;
import ObjectRepository.CartPage;
import ObjectRepository.LoginPage;

public class BaseClass {
	
	public WebDriver driver=null;
	public static WebDriver sdriver=null;
	public PropertiesFileUtility putil=new PropertiesFileUtility();
	public 	WebDriverUtility wutil=new WebDriverUtility();
	
	@BeforeSuite
	
	
	//@parameters("BROWSER")
	 // @BeforeClass(groups = {"smoke","regression"})
	  public void beforeClass() throws Throwable {
		  //String BROWSER = putil.toReadDataFromPropFile("Browser");
		  String BROWSER =System.getProperty("Browser");
			//System.out.println(BROWSER);
		  if(BROWSER.equals("Edge"))
			{
				driver=new EdgeDriver();
			}
			else if(BROWSER.equals("Chrome"))
			{
				driver=new ChromeDriver();
			}
			else if(BROWSER.equals("Firefox"))
			{
				driver=new FirefoxDriver();
			}
		  
		  sdriver=driver;
		  Reporter.log("launch browser",true);
	  }

	  @BeforeMethod
	  public void beforeMethod() throws Throwable {
		 
		 WebDriverUtility wutil=new WebDriverUtility();
		  
		  String URL = putil.toReadDataFromPropFile("Url");
			//System.out.println(URL);
			String USERNAME = putil.toReadDataFromPropFile("Username");
			//System.out.println(USERNAME);
			String PASSWORD = putil.toReadDataFromPropFile("Password");
			//System.out.println(PASSWORD);
			
			driver.manage().window().maximize();
			wutil.waitForPageToLoad(driver);
			driver.get(URL);
			
			//login
			LoginPage lp=new LoginPage(driver);
			lp.getUsername().sendKeys(USERNAME);
			lp.getPassword().sendKeys(PASSWORD);
			lp.getLoginButton().click();
		  Reporter.log("login",true);
	  }
	  
	  @AfterMethod
	  public void afterMethod() {
		  CartPage cp=new CartPage(driver);
		  cp.getBurgerIcon().click();
		  cp.getLogout().click();
		  Reporter.log("logout",true);
	  }
	  
	  @AfterClass
	  public void afterClass() throws Throwable {
		  
		  driver.quit();
		  Reporter.log("close browser",true);
		  
	  }


}
