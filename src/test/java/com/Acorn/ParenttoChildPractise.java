package com.Acorn;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ParenttoChildPractise {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/loginpagePractise/");
	driver.findElement(By.cssSelector(".blinkingText")).click();
	Set<String> windows= driver.getWindowHandles();
	Iterator<String>it= windows.iterator();
	String parentId= it.next();
	String childId= it.next();
	driver.switchTo().window(childId);
	System.out.println(driver.findElement(By.cssSelector("[class='im-para red']")).getText());
	driver.findElement(By.cssSelector("[class='im-para red']")).getText();
	String emailId= driver.findElement(By.cssSelector("[class='im-para red']")).getText().split("at")[1].trim().split(" ")[0];
	driver.switchTo().window(parentId);
	driver.findElement(By.id("username")).sendKeys(emailId);
	
}
}
