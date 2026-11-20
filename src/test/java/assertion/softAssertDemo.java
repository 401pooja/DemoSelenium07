package assertion;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class softAssertDemo {
	@Test
	public void test1()
	{
		String expectedTitle="Facebook";
		
		WebDriver driver=new ChromeDriver();
		driver.get("https://www.facebook.com/");
		String actualTitle=driver.getTitle();
		
		//Assert.assertEquals(actualTitle,expectedTitle);
		 SoftAssert sof = new SoftAssert();
		sof.assertEquals(actualTitle,expectedTitle);
		
		System.out.println("Hi");
		sof.assertAll();
	}

	
	}


