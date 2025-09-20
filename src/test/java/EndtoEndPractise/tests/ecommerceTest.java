package EndtoEndPractise.tests;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import io.github.bonigarcia.wdm.WebDriverManager;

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
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.github.dockerjava.api.model.Driver;

import EndtoEndPractise.TestComponents.BaseTest;
import Practise1.pageobjects.CheckoutPage;
import Practise1.pageobjects.ConfirmationPage;
import Practise1.pageobjects.LandingPage;
import Practise1.pageobjects.OrderPage;
import Practise1.pageobjects.ProductCatalog;
import Practise1.pageobjects.cartPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ecommerceTest extends BaseTest {
	String ProductName="ADIDAS ORIGINAL";
	
	@Test(dataProvider="getData") //,groups={"Purchase"})//
	//public void submitOrder(String email, String password, String productName)
	public void submitOrder(HashMap<String, String>input) 
	{
	ProductCatalog productcatalogue=landingpage.loginApplication(input.get("email"),input.get("password"));
	//ProductCatalog productcatalogue=landingpage.loginApplication(email, password);
    List<WebElement> products= productcatalogue.getproductList();
     //System.out.println(products);
    //productcatalogue.addproductToCart(productName);
    productcatalogue.addproductToCart(input.get("product"));
   // System.out.println("sending product name as " + productName);
    cartPage cartPage =productcatalogue.goToCartPage();
	//Boolean match= cartPage.VerifyProductDisplay(productName);
	Boolean match= cartPage.VerifyProductDisplay(input.get("product"));
	Assert.assertTrue(match);
	CheckoutPage checkoutPage= cartPage.goToCheckout();
	checkoutPage.selectCountryforPayment("india");
	ConfirmationPage confirmationpge= checkoutPage.submitOrder();
	String ConfirmMessage= confirmationpge.getConfirmationMessage();
	Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	
}
	@Test(dependsOnMethods = {"submitOrder"})
	public void OrderHistoryTest() {
	ProductCatalog productcatalogue=landingpage.loginApplication("Test1212@gmail.com", "Test@1234");
	OrderPage ordersPage= productcatalogue.goToOrdersPage();
		Assert.assertTrue(ordersPage.VerifyOrderDisplay("ProductName"));
	}




	
	/*@DataProvider
	public Object[][] getData()
	{
		return new Object[][]{
							  {"agentproductmanager@gmail.com","Test@1234","ZARA COAT 3"},
							  {"Test1212@gmail.com","Test@1234","ADIDAS ORIGINAL"}};
	                         }*/
	//or
	/*public Object[][] getData()  {
		//HashMap<String,String> map= new HashMap<String,String>();
		//map.put("email", "agentproductmanager@gmail.com");
		//map.put("password", "Test@1234");
		//map.put("product", "ZARA COAT 3");
		
		//HashMap<String,String> map1= new HashMap<String,String>();
		//map1.put("email", "Test1212@gmail.com");
		//map1.put("password", "Test@1234");
		//map1.put("product", "ADIDAS ORIGINAL");
		 * return new object[] [] {{map,map1}}*/
	
	
	@DataProvider
	public Object[][] getData() throws IOException {
		//HashMap<String,String> map= new HashMap<String,String>();
		//map.put("email", "agentproductmanager@gmail.com");
		//map.put("password", "Test@1234");
		//map.put("product", "ZARA COAT 3");
		
		//HashMap<String,String> map1= new HashMap<String,String>();
		//map1.put("email", "Test1212@gmail.com");
		//map1.put("password", "Test@1234");
		//map1.put("product", "ADIDAS ORIGINAL");
		
		List<HashMap<String,String>> data= getJsonDataToMap(System.getProperty("user.dir")+"//src//test\\java//jsonpractise//data//order.json");
		return new Object[][]  { {data.get(0)},{data.get(1)} };
		
	}
	
	
}



