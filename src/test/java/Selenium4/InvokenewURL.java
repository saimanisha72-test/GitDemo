package Selenium4;

import java.io.File;
import java.io.IOException;
import java.util.Iterator;
import java.util.Set;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.WindowType;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class InvokenewURL {
public static void main(String[] args) throws IOException {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options); 
	driver.get("https://rahulshettyacademy.com/angularpractice/");
	//driver.switchTo().newWindow(WindowType.TAB);
	driver.switchTo().newWindow(WindowType.WINDOW);
	Set <String> handles=driver.getWindowHandles();
	Iterator <String> it =handles.iterator();
	String parentWindowID= it.next();
	String childWindow= it.next();
	driver.switchTo().window(childWindow);
	driver.get("https://rahulshettyacademy.com/");
	String CourseName= driver.findElements(By.cssSelector("a[href*=\"https://courses.rahulshettyacademy.com/p\"]")).get(1).getText();
    driver.switchTo().window(parentWindowID);
    WebElement name=driver.findElement(By.cssSelector("[name='name']"));
    name.sendKeys(CourseName);
    //screenshot for particular webelement
    File file = name.getScreenshotAs(OutputType.FILE);
    FileUtils.copyFile(file, new File("logo.png"));
//Get height and width dimensions 
    System.out.println(name.getRect().getDimension().getHeight());
    System.out.println(name.getRect().getDimension().getWidth());
    
}
}
