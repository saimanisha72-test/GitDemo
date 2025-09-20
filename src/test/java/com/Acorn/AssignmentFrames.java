package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
//import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
//import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssignmentFrames {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://the-internet.herokuapp.com/");
	driver.findElement(By.linkText("Nested Frames")).click();
	//System.out.println(driver.findElements(By.tagName("iframe")).size());
	driver.switchTo().frame(driver.findElement(By.name("frame-top")));
	driver.switchTo().frame(driver.findElement(By.name("frame-middle")));
	System.out.println(driver.findElement(By.id("content")).getText());
	
	
}
	
}

