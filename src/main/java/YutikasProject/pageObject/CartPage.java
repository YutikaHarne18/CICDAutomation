package YutikasProject.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YutikasProject.AbstractComponents.AbstractComponents;

public class CartPage  extends AbstractComponents{
		
	WebDriver driver;
	
//	driver.findElement(By.xpath("//div/ul/li/button")).click();
	@FindBy(xpath= "//div/ul/li/button")
	WebElement checkoutEle;
	
//	List<WebElement> cartProduts = driver.findElements(By.cssSelector(".cartSection h3"));
	@FindBy(css = ".cartSection h3")
	List<WebElement> cartProducts;
	
	
	
	
	public CartPage(WebDriver driver)
	{
		super(driver);
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public Boolean VerifyProductDisplay(String productName)
	{
		Boolean anyMatch = cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(productName));
		return anyMatch;
	}
	
	public CheckOutPage checkoutPage()
	{
		checkoutEle.click();
		CheckOutPage checkOutPage = new CheckOutPage(driver);
		return checkOutPage;
	}
	
	
	
	
	
}
