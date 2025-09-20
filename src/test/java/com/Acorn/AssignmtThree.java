package com.Acorn;



import java.time.Duration;
import java.util.Arrays;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssignmtThree {





public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	WebDriverWait w= new WebDriverWait(driver,Duration.ofSeconds(5));
	String[] itemsNeeded ={"Nokia Edge", "iphone X","Blackberry","Samsung Note 8"};
	driver.get("https://rahulshettyacademy.com/loginpagePractise/");
	driver.findElement(By.id("username")).sendKeys("rahulshettyacademy");
	driver.findElement(By.id("password")).sendKeys("learning");
	driver.findElement(By.xpath("//input[@value='user']/parent::label")).click();
	w.until(ExpectedConditions.visibilityOfAllElementsLocatedBy(By.className("modal-dialog")));
	System.out.println(driver.findElement(By.xpath(".//div[@class='modal-body']")).getText());
	driver.findElement(By.id("okayBtn")).click();
	WebElement a =driver.findElement(By.xpath("//*[@id=\"login-form\"]/div[5]/select"));
	Select b=new Select(a);
	b.selectByValue("consult");
	System.out.println(b.getFirstSelectedOption().getText());
	driver.findElement(By.id("terms")).click();
	driver.findElement(By.id("signInBtn")).click();
	w.until(ExpectedConditions.visibilityOfElementLocated(By.cssSelector("button.btn-info")));
	//driver.findElement(By.xpath("//button[text()='Add ']")).click();
	addItems(driver,itemsNeeded);
	driver.findElement(By.cssSelector("a.btn-primary")).click();
	}


public static void addItems(WebDriver driver, String[]itemsNeeded)
{
	int j=0;
	List<WebElement> products = driver.findElements(By.cssSelector("h4.card-title"));
	for (int i = 0; i<products.size();i++)
	{
		
	  String name=products.get(i).getText();
	  java.util.List<String> itemsNeededList = Arrays.asList(itemsNeeded);
	
		if (itemsNeededList.contains(name))
		{
		driver.findElements(By.xpath("//button[text()='Add ']")).get(i).click();
		System.out.println("One product Added");
		}
		if (j == itemsNeeded.length) 
		{
			j++;
			break;
		}
}
}
}



