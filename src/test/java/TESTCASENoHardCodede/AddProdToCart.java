package TESTCASENoHardCodede;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;

import BaseTest.BaseClass;
import GenericUtility.ExcelUtility;
import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;
import ObjectRepository.CartPage;
import ObjectRepository.LoginPage;
import ObjectRepository.ProductPage;

@Listeners(ListenerUtility.ListenerImplemtation.class)
public class AddProdToCart{
	
	public static void main(String[] args) throws Throwable {
		
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		
		String BROWSER=putil.toReadDataFromPropFile("Browser");
		String URL=putil.toReadDataFromPropFile("Url");
		String USERNAME=putil.toReadDataFromPropFile("Username");
		String PASSWORD=putil.toReadDataFromPropFile("Password");
		
		WebDriver driver=null;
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
		
		driver.manage().window().maximize();
		wutil.waitForPageToLoad(driver);
		driver.get(URL);
		
		//login
		LoginPage lp=new LoginPage(driver);
		lp.getUsername().sendKeys(USERNAME);
		lp.getPassword().sendKeys(PASSWORD);
		lp.getLoginButton().click();
		
		String prodname =eutil.toReadDataFronExcel("Book1",1,2);
		
		//Add prod
		ProductPage pp=new ProductPage(driver);
		CartPage cp=new CartPage(driver);
		pp.getProdname().click();
		pp.getAddTocartbtn().click();
		pp.getCartIcon().click();
		
		//validation
		String cartItem=cp.getInventItem().getText();
		System.out.println(cartItem);
		
		if(cartItem.equals(prodname))
		{
			System.out.println("pass");
		}
		else
		{
			System.out.println("fail");
		}
		
		//logout
		cp.getBurgerIcon().click();
		cp.getLogout().click();
		
		driver.quit();
		
		
		
	}
	
	
}
