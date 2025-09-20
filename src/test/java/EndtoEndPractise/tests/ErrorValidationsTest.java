package EndtoEndPractise.tests;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;
import org.testng.IRetryAnalyzer;
import org.testng.annotations.Test;

import com.sun.net.httpserver.Authenticator.Retry;

import EndtoEndPractise.TestComponents.BaseTest;
import Practise1.pageobjects.ProductCatalog;
import Practise1.pageobjects.cartPage;

public class ErrorValidationsTest extends BaseTest {
	@Test(groups={"ErrorHandling"},retryAnalyzer=EndtoEndPractise.TestComponents.Retry.class)
	public void loginErrorValidation() {
	
	landingpage.loginApplication("agentproductmanager@gmail.com", "Test@124");
	Assert.assertEquals("Incorrect email or password.", landingpage.getErrorMessage());
	
}
	@Test
	public void ProductErrorValidation() {
		String productName= "ZARA COAT 3";
		ProductCatalog productcatalogue = landingpage.loginApplication("agentproductmanager@gmail.com", "Test@1234");
		 List<WebElement> products= productcatalogue.getproductList();
	    productcatalogue.addproductToCart(productName);
	    cartPage cartPage =productcatalogue.goToCartPage();
	    Boolean match= cartPage.VerifyProductDisplay("ZARA COAT 33");
	    Assert.assertFalse(match);
	  
	}
}
