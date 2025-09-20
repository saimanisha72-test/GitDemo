package AcornPractise;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.Toolkit;
import java.awt.datatransfer.StringSelection;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Random;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class NewOrderNONPOS {
public static void main(String[] args) throws AWTException {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options); 
	WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(1000));
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
	driver.get("https://acorn-qa.nrsplus.com/#/distributor");
	driver.manage().window().maximize();
	driver.findElement(By.cssSelector("[name='uname']")).sendKeys("distributorl1.one@gmail.com");
	driver.findElement(By.cssSelector("[name='psw']")).sendKeys("Test@1234");
	driver.findElement(By.cssSelector("[class='loginBtn']")).click();
	//driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(1000));
	driver.findElement(By.xpath("//a[contains(text(),'Non-POS Order')]")).click();
	System.out.println(driver.findElement(By.xpath("//*[@id=\"confirmCreateNonPosOrderDialog\"]/div/div/div[2]")).getText());
	driver.findElement(By.xpath("//*[@id=\"confirmCreateNonPosOrderDialog\"]/div/div/div[3]/button[1]")).click();
	driver.findElement(By.id("inputsm")).sendKeys("87-6566753");
	w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[2]/div[1]/div/button")));
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[2]/div[1]/div/button")).click();
	driver.findElement(By.cssSelector("[formcontrolname=\"legalBusinessName\"]")).sendKeys("Test NON POS Order190424");
	driver.findElement(By.cssSelector("[formcontrolname=\"BRAccount\"]")).sendKeys("1112341232");
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[4]/div/p-checkbox/div/div[2]")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[5]/div[1]/ngx-select/div")).click();
    driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[5]/div[1]/ngx-select/div/ul/li[3]")).click();
    JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,500)");
    driver.findElement(By.cssSelector("[formcontrolname=\"storeState\"]")).click();
    driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/section[1]/section[1]/div[2]/div[2]/ngx-select/div")).sendKeys("New Jersey");
    driver.findElement(By.xpath("//strong[text()='New Jersey']")).click();
	driver.findElement(By.cssSelector("[formcontrolname=\"storeAddress1\"]")).sendKeys("520 Broad Street");
	driver.findElement(By.cssSelector("[formcontrolname=\"storeCity\"]")).sendKeys("Newark");
	driver.findElement(By.cssSelector("[formcontrolname=\"storeZip\"]")).sendKeys("07102");
	//driver.findElement(By.cssSelector("[formcontrolname=\"businessLicense\"]")).click();
	//WebElement uploadFile= driver.findElement(By.id("businessLicense"));
	//uploadFile.sendKeys("C:\\Users\\smanisha\\Desktop\\123.png");
	//uploadFile.click();
	driver.findElement(By.cssSelector("[formcontrolname=\"storePhone\"]")).sendKeys("9123432322");
	driver.findElement(By.cssSelector("[formcontrolname=\"cellPhone\"]")).sendKeys("1231231231");
	driver.findElement(By.cssSelector("[formcontrolname=\"email\"]")).sendKeys("saimanisha.jagillapuram@idt.net");
	driver.findElement(By.cssSelector("[formcontrolname=\"ownerFirstName\"]")).sendKeys("John");
	driver.findElement(By.cssSelector("[formcontrolname=\"ownerLastName\"]")).sendKeys("John");
	js.executeScript("window.scrollBy(500,850)");
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[13]/div/p-checkbox/div/div[2]")).click();
	driver.findElement(By.cssSelector("[formcontrolname=\"kindOfBusiness\"]")).click();
	driver.findElement(By.cssSelector("[value=\"Clothing or Footwear\"]")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[2]/div[1]/div/label[1]/input")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[3]/div[1]/div/label[1]/input")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[4]/div/div/label[2]/input")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[5]/div/div/label[1]/input")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[2]/div[2]/div/label[2]/input")).click();
	driver.findElement(By.xpath("/html/body/app-root/app-new-order/div[1]/form/div[17]/div[3]/div[2]/div/label[1]/input")).click();
	WebElement Next=driver.findElement(By.xpath("//button[text()='Next']"));
	Next.click();

    
	
   
   
	
	
	
}
}
     

