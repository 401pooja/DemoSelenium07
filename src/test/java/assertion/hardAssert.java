package assertion;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class hardAssert {
	@Test
	public void test() {
		
	
		
	String expectedTitle="Facebook";
	
	WebDriver driver=new ChromeDriver();
	driver.get("https://www.facebook.com/");
	String actualTitle=driver.getTitle();
	
	Assert.assertEquals(actualTitle,expectedTitle);
	System.out.println("Hi");
	//System.out.println("step2");

}
}