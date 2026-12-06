import org.apache.commons.collections4.map.StaticBucketMap;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

import GenericUtility.ExcelUtility;
import GenericUtility.PropertiesFileUtility;
import GenericUtility.WebDriverUtility;

public class AddProdToCart {
	public static void main(String[] args) throws Throwable {
		PropertiesFileUtility putil=new PropertiesFileUtility();
		ExcelUtility eutil=new ExcelUtility();
		WebDriverUtility wutil=new WebDriverUtility();
		StaticBucketMap var;
		String BROWSER = putil.toReadDataFromPropFile("Browser");
		//System.out.println(BROWSER);
		String URL = putil.toReadDataFromPropFile("Url");
		//System.out.println(URL);
		String USERNAME = putil.toReadDataFromPropFile("Username");
		//System.out.println(USERNAME);
		String PASSWORD = putil.toReadDataFromPropFile("Password");
		//System.out.println(PASSWORD);
		
		WebDriver driver=null;
		if(BROWSER.equals("Edge"))
		{
			driver=new EdgeDriver();
		}
		else if(BROWSER.equals("Chrome"))
		{
			driver=new ChromeDriver();
		}
		if(BROWSER.equals("Firefox"))
		{
			driver=new FirefoxDriver();
		}
		
		//login
		driver.findElement(By.id("user-name")).sendKeys(USERNAME);
		driver.findElement(By.id("password")).sendKeys(PASSWORD);
		driver.findElement(By.id("login-button")).click();
		
		String prodname=eutil.toReadDataFromExcelFile("Book1",2,3);
		
		//Add prod
		driver.findElement(By.xpath("//div[text()='Sauce Labs Fleece Jacket']")).click();
		driver.findElement(By.id("add-to-cart")).click();
		
		driver.findElement(By.className("shopping_cart_link")).click();
		
		//validation
		//validation
				String cartitem = driver.findElement(By.className("inventory_item_name")).getText();
				System.out.println(cartitem);
				if(cartitem.equals("Sauce Labs Fleece Jacket"))
				{
					System.out.println("pass");
				}
				else
				{
					System.out.println("fail");
				}
				driver.findElement(By.id("react-burger-menu-btn")).click();
				driver.findElement(By.id("logout_sidebar_link")).click();
				
		
	}

}
