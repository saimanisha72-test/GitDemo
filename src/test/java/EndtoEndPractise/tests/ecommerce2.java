package EndtoEndPractise.tests;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import Practise1.pageobjects.LandingPage;
import io.github.bonigarcia.wdm.WebDriverManager;

public class ecommerce2 {
	public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	String Productname="ADIDAS ORIGINAL";
	driver.get("https://rahulshettyacademy.com/client");
	LandingPage landingpage= new LandingPage(driver);
	driver.manage().window().maximize();
	driver.findElement(By.id("userEmail")).sendKeys("agentproductmanager@gmail.com");
	driver.findElement(By.id("userPassword")).sendKeys("Test@1234");
	driver.findElement(By.id("login")).click();
	WebDriverWait wait= new WebDriverWait(driver, Duration.ofSeconds(5));
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".mb-3")));
	List <WebElement> Products= driver.findElements(By.cssSelector(".mb-3"));
	WebElement prod= Products.stream().filter(product->
	product.findElement(By.tagName("b")).getText().equals(Productname)).findFirst().orElse(null);
	prod.findElement(By.cssSelector(".card-body button:last-of-type")).click();
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.id("toast-container")));
	wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner")));
	//wait.until(ExpectedConditions.invisibilityOfElementLocated(By.cssSelector(".ngx-spinner")));
	driver.findElement(By.cssSelector("[routerlink*='cart']")).click();
	List<WebElement> cartProducts= driver.findElements((By.cssSelector(".cartSection h3")));
	Boolean match= cartProducts.stream().anyMatch(cartProduct->cartProduct.getText().equalsIgnoreCase(Productname));
	Assert.assertTrue(match);
	driver.findElement(By.cssSelector(".totalRow button")).click();
	Actions a = new Actions(driver);
	a.sendKeys(driver.findElement(By.cssSelector("[placeholder=\"Select Country\"]")), "india").build().perform();
	//driver.findElement(By.cssSelector("[placeholder=\"Select Country\"]")).sendKeys("Ind");
	wait.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector(".ta-results")));
	driver.findElement(By.xpath("//button[contains(@class,'ta-item')][2]")).click();
	driver.findElement(By.cssSelector(".action__submit")).click();
	String ConfirmMessage= driver.findElement(By.cssSelector(".hero-primary")).getText();
	Assert.assertTrue(ConfirmMessage.equalsIgnoreCase("THANKYOU FOR THE ORDER."));
	
}
}
