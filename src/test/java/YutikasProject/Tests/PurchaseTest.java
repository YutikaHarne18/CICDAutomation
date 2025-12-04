package YutikasProject.Tests;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;


import YutikasProject.TestComponents.BaseTest;
import YutikasProject.TestComponents.Retry;
import YutikasProject.pageObject.CartPage;
import YutikasProject.pageObject.CheckOutPage;
import YutikasProject.pageObject.ConfirmationPage;
import YutikasProject.pageObject.LandingPage;
import YutikasProject.pageObject.OrdersPage;
import YutikasProject.pageObject.ProductCatelogue;
import io.github.bonigarcia.wdm.WebDriverManager;


public class PurchaseTest extends BaseTest{
		String productName = "ZARA COAT 3";
		String countryName = "India";
	
		@Test(dataProvider= "getData",groups={"Purchase"},retryAnalyzer = Retry.class)
//		public void submitOrder(String email, String password, String productName, String countryName) throws IOException, InterruptedException
//		Above arguments will get enter when first type of data provider we will use
		public void submitOrder(HashMap<String,String> data) throws IOException, InterruptedException
		{
	
		ProductCatelogue productCatelogue = landingPage.loginApplication(data.get("email") , data.get("password"));
	
		List<WebElement> products = productCatelogue.getProductsList();
		productCatelogue.addProductToCart(data.get("productName"));
		CartPage cartPage  = productCatelogue.goToCartPage();
	
		Boolean anyMatch = cartPage.VerifyProductDisplay(data.get("productName"));
		Assert.assertTrue(anyMatch);
		CheckOutPage checkOutPage = cartPage.checkoutPage();
		checkOutPage.selectCountry(data.get("countryName"));
		ConfirmationPage confirmationPage = checkOutPage.submitOrder();
		
		String confirmMessage = confirmationPage.getConfirmationMessage();
		Assert.assertTrue(confirmMessage.equalsIgnoreCase("Thankyou for the order."));
	
	
	}
		
		@Test(dependsOnMethods = {"submitOrder"})
		public void orderHistoryTest()
		{
			ProductCatelogue productCatelogue = landingPage.loginApplication("harneyutika@gmail.com", "Yutika@23");
			OrdersPage ordersTest = productCatelogue.goToOrdersPage();
			Assert.assertTrue(ordersTest.verifyOrderName(productName));
		}
		
//		@DataProvider
//		public Object[][] getData()
//		{
//			return new Object[][] {{"harneyutika@gmail.com","Yutika@23","ZARA COAT 3","India"},{"harneyutika@gmail.com","Yutika@23","ZARA COAT 3","USA"}};
//		}
		
		
//		@DataProvider
//		public Object[][] getData() throws IOException
//		{
//			HashMap<String,String> map = new HashMap<String,String>();
//			map.put("email", "harneyutika@gmail.com");
//			map.put("password", "Yutika@23");
//			map.put("productName", "ZARA COAT 3");
//			map.put("countryName", "India");
//			
//			HashMap<String,String> map1 = new HashMap<String,String>();
//			map1.put("email", "harneyutika@gmail.com");
//			map1.put("password", "Yutika@23");
//			map1.put("productName", "ZARA COAT 3");
//		return new Object[][] { {map} , {map1} };
//}
		
		@DataProvider
		public Object[][] getData() throws IOException
		{
			
			List<HashMap<String,String>> data = getJsonDataToMap(System.getProperty("user.dir")+"\\src\\test\\java\\YutikasProject\\data\\PurchaseOrder.json");
			return new Object[][] { {data.get(0)} , {data.get(1)} };
			
		}
		
}
