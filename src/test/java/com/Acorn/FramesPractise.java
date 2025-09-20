package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class FramesPractise {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://jqueryui.com/droppable/");
	//to get size of frame , it should be find elemenets 
	System.out.println(driver.findElements(By.tagName("iframe")).size());
	driver.switchTo().frame(driver.findElement(By.cssSelector("iframe[class='demo-frame']")));
	driver.findElement(By.id("draggable")).click();
	Actions a = new Actions (driver);
	WebElement source= driver.findElement(By.id("draggable"));
	WebElement target= driver.findElement(By.id("droppable"));
	a.dragAndDrop(source, target).build().perform();
	driver.switchTo().defaultContent();
}
}
