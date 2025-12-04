package YutikasProject.pageObject;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import YutikasProject.AbstractComponents.AbstractComponents;

public class LandingPage extends AbstractComponents {

	WebDriver driver;

	public LandingPage(WebDriver driver)
	{
//		initialization
		super(driver);
		this.driver= driver;
		PageFactory.initElements(driver, this);
	}
	
//	driver.findElement(By.id("userEmail")).sendKeys("harneyutika@gmail.com");
//	driver.findElement(By.id("userPassword")).sendKeys("Yutika@23");
//	driver.findElement(By.id("login")).click();
	
	@FindBy(id = "userEmail")
	WebElement userEmail;

	@FindBy(id = "userPassword")
	WebElement userPassword;
	
	@FindBy(id = "login")
	WebElement submit;
	
//	class="ng-tns-c4-9 ng-star-inserted ng-trigger ng-trigger-flyInOut ngx-toastr toast-error"
	@FindBy(css=".ng-trigger-flyInOut")
	WebElement errorMessage;
	
	public ProductCatelogue loginApplication(String email, String pass)
	{
		userEmail.sendKeys(email);
		userPassword.sendKeys(pass);
		submit.click();
		ProductCatelogue productCatelogue = new ProductCatelogue(driver);
		return productCatelogue;
	}
	
	public String getErrorMsg() 
	{
		waitForWebElementToAppear(errorMessage);
		return errorMessage.getText();
	}
	
	public void goTo()
	{
		driver.get("https://rahulshettyacademy.com/client/#/dashboard/dash");
	}
	
	
}
