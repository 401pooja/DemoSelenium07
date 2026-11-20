package ObjectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
	public CartPage(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="react-burger-menu-btn")
	private WebElement BurgerIcon;
	
	@FindBy(linkText = "Logout")
	private WebElement logout;
	
	@FindBy(id="checkout")
	private WebElement checkout;
	
	@FindBy(id="continue-shopping")
	private WebElement continuebtn;
	
	@FindBy(className = "inventory_item_name")
	private WebElement inventItem;

	public WebElement getBurgerIcon() {
		return BurgerIcon;
	}

	public WebElement getLogout() {
		return logout;
	}

	public WebElement getCheckout() {
		return checkout;
	}

	public WebElement getContinuebtn() {
		return continuebtn;
	}

	public WebElement getInventItem() {
		return inventItem;
	}
	
	

}
