package com.Acorn;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Assignment4 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://the-internet.herokuapp.com/");
	driver.findElement(By.cssSelector("[href*='/windows']")).click();
	driver.findElement(By.cssSelector("[href*='/windows/new']")).click();
	Set<String> windows= driver.getWindowHandles();
	Iterator<String>it= windows.iterator();
	String parentId= it.next();
	String childId= it.next();
	driver.switchTo().window(childId);
	System.out.println(driver.findElement(By.xpath("/html/body/div/h3")).getText());
	driver.switchTo().window(parentId);
	System.out.println(driver.findElement(By.xpath("//*[@id=\"content\"]/div/h3")).getText());
}
}
