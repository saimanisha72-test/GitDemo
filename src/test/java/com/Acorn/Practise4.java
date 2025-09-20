package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class Practise4 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/AutomationPractice/");
	System.out.println(driver.getTitle());
	WebElement Practise4=driver.findElement(By.id("dropdown-class-example"));
	//select tag is a static dropdown
	Select dropdown=new Select(Practise4);
	dropdown.selectByIndex(2);
	System.out.println(dropdown.getFirstSelectedOption().getText());
	dropdown.selectByVisibleText("Option1");
	System.out.println(dropdown.getFirstSelectedOption().getText());
	dropdown.selectByValue("option3");
	System.out.println(dropdown.getFirstSelectedOption().getText());
	}
}
