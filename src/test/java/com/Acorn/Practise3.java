package com.Acorn;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import io.github.bonigarcia.wdm.WebDriverManager;



public class Practise3 {
public static void main(String[] args) {
	WebDriverManager.chromedriver().setup();
	ChromeOptions options=new ChromeOptions();
options.addArguments("--remote-allow-origins=*");
	WebDriver driver=new ChromeDriver(options);
	//driver.get("https://acorn-qa.nrsplus.com/#/login");
	driver.get("https://acorn-qa.nrsplus.com/#/distributor");
	driver.findElement(By.xpath("/html/body/app-root/app-distributor-login/div[2]/form/input[1]")).sendKeys("distributorl1.one@gmail.com");
	driver.findElement(By.xpath("/html/body/app-root/app-distributor-login/div[2]/form/input[2]")).sendKeys("Test@123");
	driver.findElement(By.xpath("/html/body/app-root/app-distributor-login/div[2]/form/button")).click();
	//driver.findElement(By.cssSelector("forgotPassword")).click();
	//driver.findElement(By.xpath("/html/body/app-root/app-distributor-login/div[2]/form/input")).sendKeys("distributorl1.one@gmail.com");
	//driver.findElement(By.xpath("//html/body/app-root/app-distributor-login/div[2]/form/button")).click();
}
}
