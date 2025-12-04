package YutikasProject.Tests;

import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

import YutikasProject.TestComponents.BaseTest;
import YutikasProject.pageObject.ProductCatelogue;

public class ErrorValidationsTests extends BaseTest {
	WebDriver driver;
	@Test (groups= {"ErrorHandling"})
	public void loginErrorTest()
	{
		landingPage.loginApplication("harneyutika@gmail.com", "Yutika3");
		Assert.assertEquals("Incorrect email or password.", landingPage.getErrorMsg() );
		
	}

}
