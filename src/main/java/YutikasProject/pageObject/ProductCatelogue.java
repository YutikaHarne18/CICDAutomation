package YutikasProject.pageObject;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YutikasProject.AbstractComponents.AbstractComponents;

public class ProductCatelogue extends AbstractComponents {

	WebDriver driver;

	public ProductCatelogue(WebDriver driver)
	{
//		initialization
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
//	List<WebElement> products = driver.findElements(By.cssSelector(".ng-star-inserted"));
	@FindBy(css=".mb-3")
	List<WebElement> products;
	
//	driver.findElement(By.cssSelector(".ng-animating"))));
	@FindBy(css=".ng-animating")
	WebElement spinner;
	
	@FindBy(xpath="//button[@routerlink='/dashboard/myorders']")
	WebElement ordersButton;
	
	By productBy = By.cssSelector(".mb-3");
	By addtoCart = By.cssSelector(".btn.w-10.rounded");
	By toastContainer = By.id("toast-container");
	
	public List<WebElement> getProductsList()
	{
		waitForElementToAppear(productBy);
		return products;
	}
	
	public WebElement getProductByName(String productName)
	{
		WebElement prod = getProductsList().stream().filter(product->product.findElement(By.cssSelector("h5")).getText()
							.equals(productName)).findFirst().orElse(null);
		return prod;
		
	}
	public void addProductToCart(String productName) throws InterruptedException
	{
		WebElement prod = getProductByName(productName);
				prod.findElement(addtoCart).click();
		waitForElementToAppear(toastContainer);
		waitElementToDisappear(spinner);
	}
	
	

	
	
	


	
	
	
}
