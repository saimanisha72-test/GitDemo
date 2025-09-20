package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignmnt5 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
    driver.findElement(By.id("checkBoxOption2")).click();
    String label=  driver.findElement(By.xpath("//*[@id=\"dropdown-class-example\"]/option[3]")).getText();
    System.out.println(label);
    WebElement dropdown= driver.findElement(By.id("dropdown-class-example"));
	Select a =new Select(dropdown);
	a.selectByVisibleText(label);
	//driver.findElement(By.xpath("//*[@id=\"name\"]")).click();
	driver.findElement(By.xpath("//*[@id=\"name\"]")).sendKeys(label);
	driver.findElement(By.id("alertbtn")).click();
	System.out.println(driver.switchTo().alert().getText());
}
}
	//String text= driver.switchTo().alert().getText();
	//if(text.contains(label))
	//{
	///	System.out.println("Alert is present");
	//}
	//	else 
			//System.out.println("No Alert");
	//}
	
	

