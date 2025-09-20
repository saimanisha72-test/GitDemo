package com.Acorn;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;

public class ScrollPractise {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options = new ChromeOptions();
	//to accept certifications , options.setAcceptInsecureCerts(true);
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver = new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	JavascriptExecutor js=(JavascriptExecutor)driver;
	js.executeScript("window.scrollBy(0,500)");
	js.executeScript("document.querySelector('.tableFixHead').scrollTop=5000"); // Vertocal scroll
	js.executeScript("document.querySelector('.tableFixHead').scrollLeft=5000");// Horizontal scroll
	List <WebElement> values= driver.findElements(By.cssSelector(".tableFixHead td:nth-child(4)"));
	int sum=0;
	for (int i=0;i<values.size(); i++)
	{
		System.out.println(values.get(i).getText());
		sum= sum+ Integer.parseInt(values.get(i).getText());
		
	}
	System.out.println(sum);
	int total= Integer.parseInt(driver.findElement(By.cssSelector(".totalAmount")).getText().split(":")[1].trim());
	System.out.println(total);
}

}
