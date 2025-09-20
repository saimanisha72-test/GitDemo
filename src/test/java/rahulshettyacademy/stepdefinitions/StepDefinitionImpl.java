package rahulshettyacademy.stepdefinitions;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.testng.Assert;

import EndtoEndPractise.TestComponents.BaseTest;
import Practise1.pageobjects.CheckoutPage;
import Practise1.pageobjects.ConfirmationPage;
import Practise1.pageobjects.LandingPage;
import Practise1.pageobjects.ProductCatalog;
import Practise1.pageobjects.cartPage;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class StepDefinitionImpl extends BaseTest {

	public LandingPage landingPage;
	public ProductCatalog productcatalogue;
	public ConfirmationPage confirmationpge;
	@Given("I landed on Ecommerce page")
	public void I_landed_on_Ecommerce_page() {
		landingPage =launchapplication();
		
	}
	@Given("^logged in with username (.+) and password (.+)$")
	public void logged_in_username_and_password(String username, String password)
	{
		 productcatalogue=landingpage.loginApplication(username, password);
	}
	@When("^add product (.+) from the cart$")
	public void add_product_from_the_cart(String productName) {
		List<WebElement> products= productcatalogue.getproductList();
	    productcatalogue.addproductToCart(productName);
	}
	@When("^checkout (.+) and submit the order$")
	public void checkout_and_submit_the_order(String productName) {
		 cartPage cartPage =productcatalogue.goToCartPage();
			Boolean match= cartPage.VerifyProductDisplay(productName);
			Assert.assertTrue(match);
			CheckoutPage checkoutPage= cartPage.goToCheckout();
			checkoutPage.selectCountryforPayment("india");
			 confirmationpge= checkoutPage.submitOrder();
	}
	@Then("{string} message is displayed on confirmationPage")
	public void message_is_displayed_on_confirmation_page(String string) {
		String ConfirmMessage= confirmationpge.getConfirmationMessage();
		Assert.assertTrue(ConfirmMessage.equalsIgnoreCase(string));
	}
	@Then ("{string} message is displayed")
	public void something_message_is_displayed(String string1) {
		Assert.assertEquals(string1, landingpage.getErrorMessage());
		driver.close();
		}
}
