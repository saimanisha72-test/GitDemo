package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.support.ui.Select;

import io.github.bonigarcia.wdm.WebDriverManager;

public class AssignmentPractise2 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
	options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options);
	driver.get("https://rahulshettyacademy.com/angularpractice/");
	driver.findElement(By.name("name")).sendKeys("test");
	driver.findElement(By.name("email")).sendKeys("test@123@gmail.com");
	
	//driver.findElement(By.xpath("/html/body/app-root/form-comp/div/form/div[1]/input")).sendKeys("Test Name");
	//driver.findElement(By.xpath("/html/body/app-root/form-comp/div/form/div[2]/input")).sendKeys("test@gmail.com");
	driver.findElement(By.id("exampleInputPassword1")).sendKeys("Test@1234");
	driver.findElement(By.cssSelector("input[id='exampleCheck1']")).click();
	WebElement dropdown =driver.findElement(By.id("exampleFormControlSelect1"));
	Select abc = new Select(dropdown);
	abc.selectByVisibleText("Female");
	//driver.findElement(By.xpath("//*[@id=\"exampleFormControlSelect1\"]/option[2]")).click();
	driver.findElement(By.xpath("//*[@id=\"inlineRadio1\"]")).click();
	driver.findElement(By.xpath("/html/body/app-root/form-comp/div/form/div[7]/input")).sendKeys("27/07-1999");
	//driver.findElement(By.xpath("/html/body/app-root/form-comp/div/form/input")).click();
	//System.out.println(driver.findElement(By.xpath("/html/body/app-root/form-comp/div/div[2]/div")).getText());
}
}
