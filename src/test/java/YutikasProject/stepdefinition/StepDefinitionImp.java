package YutikasProject.stepdefinition;

import java.io.IOException;
import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import YutikasProject.TestComponents.BaseTest;
import YutikasProject.pageObject.CartPage;
import YutikasProject.pageObject.CheckOutPage;
import YutikasProject.pageObject.ConfirmationPage;
import YutikasProject.pageObject.LandingPage;
import YutikasProject.pageObject.ProductCatelogue;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImp extends BaseTest{
	
	public LandingPage landingPage;
	public ProductCatelogue productCatelogue;
	public ConfirmationPage confirmationPage ;
	
//	Use tidy Gherkin tool to get Step definition file ready just put the feature file data in first box and it will give the ready code
	
	@Given ("I landed on Ecommerce Page")
	public void i_Landed_On_ecommerce_Page() throws IOException
	{
		landingPage = launchApplication();
		//code
	}



	@Given ("^Logged in with username (.+) and password (.+)$")
	public void loggedin_username_and_password(String username, String password)
	{
		productCatelogue = landingPage.loginApplication(username,password);
	}
	
	@When ("^I add product (.+) to Cart$")
	public void i_add_product_to_cart(String productName) throws InterruptedException
	{
		List<WebElement> products = productCatelogue.getProductsList();
		productCatelogue.addProductToCart(productName);
	}
	
	@And ("^Checkout (.+) and submit the order$")
	public void checkout_submit_order(String productName)
	{
		CartPage cartPage  = productCatelogue.goToCartPage();
		
		Boolean anyMatch = cartPage.VerifyProductDisplay(productName);
		Assert.assertTrue(anyMatch);
		CheckOutPage checkOutPage = cartPage.checkoutPage();
		checkOutPage.selectCountry("india");
		confirmationPage = checkOutPage.submitOrder();
	}
	
	@Then ("{string} message is displayed on ConfirmationPage")
	public void message_displayed_confirmationPage(String string)
	{
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase(string));
		driver.close();
	}
	
	@Then ("^\"([^\"]*)\" message is displayed$")
	public void something_message_is_displayed(String strArg1) throws Throwable{
		Assert.assertEquals(strArg1, landingPage.getErrorMsg() );
	}
	
	
	
	
}